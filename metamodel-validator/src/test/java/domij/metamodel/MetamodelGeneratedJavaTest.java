package domij.metamodel;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import javax.xml.parsers.DocumentBuilderFactory;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * Headless check that EMF-generated Java sources under {@code metamodel/src} match {@code My.ecore}.
 *
 * <p>This does not compile the generated code (OCL Pivot jars are Eclipse-plugin only), but it
 * catches stale or missing generated classes after an ecore refactor.
 */
public class MetamodelGeneratedJavaTest {

  private static final Path ECORE_PATH = Path.of("metamodel/model/My.ecore");
  private static final Path JAVA_ROOT = Path.of("metamodel/src/mymetamodel");

  private static final Set<String> REQUIRED_INFRA =
      Set.of(
          "MymetamodelPackage",
          "MymetamodelFactory",
          "MymetamodelTables",
          "MymetamodelPackageImpl",
          "MymetamodelFactoryImpl");

  @Test
  void generatedJavaMatchesEcoreClassifiers() throws Exception {
    Path repoRoot = Path.of("").toAbsolutePath().getParent();
    if (repoRoot == null) {
      fail("Could not resolve repository root from current working directory.");
      return;
    }

    Path ecore = repoRoot.resolve(ECORE_PATH);
    Path javaRoot = repoRoot.resolve(JAVA_ROOT);
    if (!Files.exists(ecore)) {
      fail("Missing metamodel file: " + ECORE_PATH);
      return;
    }
    if (!Files.isDirectory(javaRoot)) {
      fail("Missing generated Java root: " + JAVA_ROOT);
      return;
    }

    ClassifierNames classifiers = readClassifierNames(ecore);
    List<String> missing = new ArrayList<>();

    for (String name : classifiers.all()) {
      if (!Files.exists(javaRoot.resolve(name + ".java"))) {
        missing.add(name + ".java");
      }
    }
    for (String eClass : classifiers.eClasses()) {
      if (!Files.exists(javaRoot.resolve("impl").resolve(eClass + "Impl.java"))) {
        missing.add("impl/" + eClass + "Impl.java");
      }
    }

    for (String infra : REQUIRED_INFRA) {
      Path path =
          infra.endsWith("Impl")
              ? javaRoot.resolve("impl").resolve(infra + ".java")
              : javaRoot.resolve(infra + ".java");
      if (!Files.exists(path)) {
        missing.add(javaRoot.relativize(path).toString());
      }
    }

    Path packageFile = javaRoot.resolve("MymetamodelPackage.java");
    String packageSource = Files.readString(packageFile);
    if (!packageSource.contains("mymetamodel1")) {
      fail("MymetamodelPackage.java does not declare nsURI 'mymetamodel1'.");
      return;
    }

    if (!missing.isEmpty()) {
      fail(
          "Generated Java is out of sync with "
              + ECORE_PATH
              + ":\n- "
              + String.join("\n- ", missing));
      return;
    }

    assertTrue(
        classifiers.all().size() >= 10, "Expected a non-trivial number of classifiers in ecore.");
  }

  private record ClassifierNames(Set<String> eClasses, Set<String> eEnums) {
    Set<String> all() {
      Set<String> out = new TreeSet<>(eClasses);
      out.addAll(eEnums);
      return out;
    }
  }

  private static ClassifierNames readClassifierNames(Path ecore) throws Exception {
    DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
    dbf.setNamespaceAware(true);
    Document doc;
    try (InputStream in = Files.newInputStream(ecore)) {
      doc = dbf.newDocumentBuilder().parse(in);
    }
    doc.getDocumentElement().normalize();

    Set<String> eClasses = new TreeSet<>();
    Set<String> eEnums = new TreeSet<>();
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
      String name = e.getAttribute("name");
      if (name == null || name.isBlank()) continue;
      name = name.trim();
      if (xsiType.endsWith("EClass")) {
        eClasses.add(name);
      } else if (xsiType.endsWith("EEnum")) {
        eEnums.add(name);
      }
    }
    if (eClasses.isEmpty() && eEnums.isEmpty()) {
      throw new IllegalStateException("No eClassifiers found in " + ECORE_PATH);
    }
    return new ClassifierNames(eClasses, eEnums);
  }
}
