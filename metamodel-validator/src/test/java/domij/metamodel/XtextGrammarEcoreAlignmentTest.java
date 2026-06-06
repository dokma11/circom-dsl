package domij.metamodel;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilderFactory;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * Headless check that {@code MyDsl.xtext} stays aligned with {@code My.ecore}.
 *
 * <p>Does not compile or run the Xtext runtime; catches renamed/removed metamodel types that would
 * break grammar generation or parsing after an ecore refactor.
 */
public class XtextGrammarEcoreAlignmentTest {

  private static final Path ECORE_PATH = Path.of("metamodel/model/My.ecore");
  private static final Path GRAMMAR_PATH =
      Path.of("xtext/org.xtext.example.mydsl/src/org/xtext/example/mydsl/MyDsl.xtext");
  private static final Path XTEXT_GEN_ROOT =
      Path.of("xtext/org.xtext.example.mydsl/src-gen/org/xtext/example/mydsl");

  private static final Pattern RULE_RETURNS =
      Pattern.compile(
          "(?m)^([A-Za-z_][A-Za-z0-9_]*)\\s+returns\\s+([A-Za-z_][A-Za-z0-9_:]*)\\s*:");
  private static final Pattern ENUM_RETURNS =
      Pattern.compile("enum\\s+[A-Za-z_][A-Za-z0-9_]*\\s+returns\\s+([A-Za-z_][A-Za-z0-9_]*)\\s*:");
  private static final Pattern ASSIGNMENT_TYPE =
      Pattern.compile("(?:\\+=|=)([A-Z][A-Za-z0-9_]*)\\b");

  private static final Set<String> REQUIRED_SRC_GEN =
      Set.of(
          "parser/antlr/internal/InternalMyDslParser.java",
          "parser/antlr/internal/InternalMyDslLexer.java",
          "serializer/MyDslSemanticSequencer.java");

  @Test
  void grammarReferencesEcoreClassifiersAndGeneratedArtifacts() throws Exception {
    Path repoRoot = Path.of("").toAbsolutePath().getParent();
    if (repoRoot == null) {
      fail("Could not resolve repository root from current working directory.");
      return;
    }

    Path ecore = repoRoot.resolve(ECORE_PATH);
    Path grammar = repoRoot.resolve(GRAMMAR_PATH);
    Path srcGenRoot = repoRoot.resolve(XTEXT_GEN_ROOT);

    if (!Files.exists(ecore)) {
      fail("Missing metamodel file: " + ECORE_PATH);
      return;
    }
    if (!Files.exists(grammar)) {
      fail("Missing Xtext grammar: " + GRAMMAR_PATH);
      return;
    }

    String grammarSource = Files.readString(grammar);
    if (!grammarSource.contains("metamodel/model/My.ecore")) {
      fail(GRAMMAR_PATH + " must import metamodel/model/My.ecore.");
      return;
    }

    Set<String> ecoreClassifiers = readClassifierNames(ecore);
    Set<String> referencedTypes = extractReferencedMetamodelTypes(grammarSource);

    List<String> unknown = new ArrayList<>();
    for (String type : referencedTypes) {
      if (!ecoreClassifiers.contains(type)) {
        unknown.add(type);
      }
    }

    List<String> missingSrcGen = new ArrayList<>();
    for (String rel : REQUIRED_SRC_GEN) {
      if (!Files.exists(srcGenRoot.resolve(rel))) {
        missingSrcGen.add(XTEXT_GEN_ROOT.resolve(rel).toString());
      }
    }

    if (!unknown.isEmpty() || !missingSrcGen.isEmpty()) {
      StringBuilder msg = new StringBuilder("Xtext grammar is out of sync with " + ECORE_PATH);
      if (!unknown.isEmpty()) {
        msg.append(":\nUnknown metamodel types referenced in ")
            .append(GRAMMAR_PATH)
            .append(":\n- ")
            .append(String.join("\n- ", unknown));
      }
      if (!missingSrcGen.isEmpty()) {
        msg.append("\nMissing committed Xtext src-gen artifacts:\n- ")
            .append(String.join("\n- ", missingSrcGen));
      }
      fail(msg.toString());
      return;
    }

    assertTrue(
        referencedTypes.size() >= 10,
        "Expected a non-trivial number of metamodel type references in grammar.");
  }

  private static Set<String> extractReferencedMetamodelTypes(String grammarSource) {
    Map<String, String> ruleReturnTypes = parseRuleReturnTypes(grammarSource);
    Set<String> out = new LinkedHashSet<>();

    for (String returnType : ruleReturnTypes.values()) {
      addMetamodelType(out, returnType);
    }

    Matcher enumMatcher = ENUM_RETURNS.matcher(grammarSource);
    while (enumMatcher.find()) {
      addMetamodelType(out, enumMatcher.group(1));
    }

    Matcher assignmentMatcher = ASSIGNMENT_TYPE.matcher(grammarSource);
    while (assignmentMatcher.find()) {
      String assigned = assignmentMatcher.group(1);
      String resolved = ruleReturnTypes.getOrDefault(assigned, assigned);
      addMetamodelType(out, resolved);
    }

    return out;
  }

  private static Map<String, String> parseRuleReturnTypes(String grammarSource) {
    Map<String, String> out = new HashMap<>();
    Matcher ruleMatcher = RULE_RETURNS.matcher(grammarSource);
    while (ruleMatcher.find()) {
      out.put(ruleMatcher.group(1), ruleMatcher.group(2));
    }
    return out;
  }

  private static void addMetamodelType(Set<String> out, String raw) {
    if (raw == null || raw.isBlank()) return;
    if (raw.startsWith("ecore::")) return;
    // Xtext / EMF infrastructure types, not metamodel classifiers.
    if (Set.of("ID", "INT", "STRING").contains(raw)) return;
    out.add(raw.trim());
  }

  private static Set<String> readClassifierNames(Path ecore) throws Exception {
    DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
    dbf.setNamespaceAware(true);
    Document doc;
    try (InputStream in = Files.newInputStream(ecore)) {
      doc = dbf.newDocumentBuilder().parse(in);
    }
    doc.getDocumentElement().normalize();

    Set<String> names = new TreeSet<>();
    NodeList nodes = doc.getElementsByTagNameNS("*", "eClassifiers");
    for (int i = 0; i < nodes.getLength(); i++) {
      Node n = nodes.item(i);
      if (n.getNodeType() != Node.ELEMENT_NODE) continue;
      Element e = (Element) n;
      String xsiType = e.getAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "type");
      if (xsiType == null || xsiType.isBlank()) {
        xsiType = e.getAttribute("xsi:type");
      }
      if (xsiType == null) continue;
      if (!xsiType.endsWith("EClass") && !xsiType.endsWith("EEnum")) continue;
      String name = e.getAttribute("name");
      if (name != null && !name.isBlank()) {
        names.add(name.trim());
      }
    }
    if (names.isEmpty()) {
      throw new IllegalStateException("No eClassifiers found in " + ECORE_PATH);
    }
    return names;
  }
}
