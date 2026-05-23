package domij.foda;

import static org.junit.jupiter.api.Assertions.fail;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilderFactory;

import org.junit.jupiter.api.Test;
import org.sat4j.core.VecInt;
import org.sat4j.minisat.SolverFactory;
import org.sat4j.specs.ContradictionException;
import org.sat4j.specs.ISolver;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * Minimal headless check for {@code spec/FODA/FeatureModel.yafm}.
 *
 * Checks:
 * - referenced features exist
 * - boolean part of constraints is satisfiable
 * - no dead features (for constraint-referenced features) in that boolean subset
 *
 * Notes:
 * - Attribute/string constraints (e.g. {@code feature.attr != ""}) are skipped entirely.
 */
public class FodaFeatureModelTest {

  private static final Path YAFM_PATH = Path.of("spec/FODA/FeatureModel.yafm");

  @Test
  void fodaConstraintsAreSatisfiableAndNoDeadFeaturesInBooleanSubset() throws Exception {
    Path repoRoot = Path.of("").toAbsolutePath().getParent();
    if (repoRoot == null) {
      fail("Could not resolve repository root from current working directory.");
      return;
    }

    Path yafm = repoRoot.resolve(YAFM_PATH);
    if (!Files.exists(yafm)) {
      fail("Missing FODA model file: " + YAFM_PATH);
      return;
    }

    ParsedModel model = parseYafm(yafm);

    // Lint: all constraint identifiers refer to existing features (ignoring keywords).
    List<String> lintErrors = lintConstraints(model);
    if (!lintErrors.isEmpty()) {
      fail("FODA lint failed:\n- " + String.join("\n- ", lintErrors));
      return;
    }

    // Solve: only boolean constraints we can parse.
    SatEncoding encoding = new SatEncoding(model.featureNames);
    List<String> skipped = new ArrayList<>();
    for (String raw : model.constraints) {
      if (!isBooleanConstraintSupported(raw)) {
        skipped.add(raw);
        continue;
      }
      Expr cnfExpr = parseConstraintAsExpr(raw, model);
      encoding.addConstraint(cnfExpr);
    }

    ISolver solver = encoding.buildSolver();
    if (!solver.isSatisfiable()) {
      fail("FODA constraints are UNSAT (in boolean subset).\n"
          + "If this is unexpected, check constraints in " + YAFM_PATH);
      return;
    }

    // Dead-feature check (for features that appear in supported boolean constraints)
    Set<String> referenced = referencedFeaturesInSupportedConstraints(model);
    List<String> dead = new ArrayList<>();
    for (String f : referenced) {
      ISolver s = encoding.buildSolver();
      int v = encoding.var(f);
      s.addClause(new VecInt(new int[] { v })); // force feature on
      if (!s.isSatisfiable()) {
        dead.add(f);
      }
    }
    if (!dead.isEmpty()) {
      fail("Dead features (cannot be selected) in boolean subset:\n- " + String.join("\n- ", dead));
    }

    // Not failing on skipped constraints, but surfacing them helps you know what's checked.
    // (JUnit output is only visible if test fails; so we keep this silent on success.)
  }

  // ---------------- parsing + lint ----------------

  private static ParsedModel parseYafm(Path yafm) throws Exception {
    DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
    dbf.setNamespaceAware(true);
    Document doc;
    try (InputStream in = Files.newInputStream(yafm)) {
      doc = dbf.newDocumentBuilder().parse(in);
    }
    doc.getDocumentElement().normalize();

    Set<String> features = new HashSet<>();
    NodeList featureNodes = doc.getElementsByTagNameNS("*", "feature");
    for (int i = 0; i < featureNodes.getLength(); i++) {
      Node n = featureNodes.item(i);
      if (n.getNodeType() != Node.ELEMENT_NODE) continue;
      Element e = (Element) n;
      String name = e.getAttribute("name");
      if (name != null && !name.isBlank()) {
        features.add(name.trim());
      }
    }

    List<String> constraints = new ArrayList<>();
    NodeList constraintNodes = doc.getElementsByTagNameNS("*", "constraint");
    for (int i = 0; i < constraintNodes.getLength(); i++) {
      Node n = constraintNodes.item(i);
      if (n.getNodeType() != Node.ELEMENT_NODE) continue;
      Element e = (Element) n;
      String value = e.getAttribute("value");
      if (value != null && !value.isBlank()) {
        constraints.add(value.trim());
      }
    }

    if (features.isEmpty()) {
      throw new IllegalStateException("No <feature name=\"...\"> entries found in " + YAFM_PATH);
    }
    if (constraints.isEmpty()) {
      throw new IllegalStateException("No <constraint value=\"...\"> entries found in " + YAFM_PATH);
    }

    Map<String, String> normalizedToCanonical = new HashMap<>();
    for (String f : features) {
      String norm = normalizeFeatureName(f);
      String prev = normalizedToCanonical.putIfAbsent(norm, f);
      if (prev != null && !prev.equals(f)) {
        throw new IllegalStateException(
            "Ambiguous feature names after normalization: '" + prev + "' and '" + f + "'");
      }
    }

    return new ParsedModel(features, constraints, normalizedToCanonical);
  }

  private static List<String> lintConstraints(ParsedModel model) {
    Set<String> errs = new HashSet<>();

    for (String c : model.constraints) {
      if (!isBooleanConstraintSupported(c)) continue;
      for (String ident : extractIdentifiers(c)) {
        if (isKeyword(ident)) continue;
        String featureLike = ident.contains(".") ? ident.substring(0, ident.indexOf('.')) : ident;
        if (!model.featureNames.contains(featureLike)
            && !model.normalizedToCanonical.containsKey(normalizeFeatureName(featureLike))) {
          errs.add("Unknown feature referenced in constraint: '" + featureLike + "' (from: " + c + ")");
        }
      }
    }
    return errs.stream().sorted().toList();
  }

  private static String normalizeFeatureName(String s) {
    // Make matching robust to different naming conventions:
    // "SubCircuit" vs "Sub-circuit" vs "sub circuit"
    return s.toLowerCase().replaceAll("[^a-z0-9]+", "");
  }

  private static final Pattern IDENT_PATTERN =
      Pattern.compile("[A-Za-z_][A-Za-z0-9_\\-]*(?:\\.[A-Za-z0-9_\\-]+)?");

  private static List<String> extractIdentifiers(String text) {
    List<String> out = new ArrayList<>();
    Matcher m = IDENT_PATTERN.matcher(text);
    while (m.find()) out.add(m.group());
    return out;
  }

  private static boolean isKeyword(String s) {
    return switch (s) {
      case "REQUIRES", "IMPLIES", "AND", "OR", "NOT" -> true;
      default -> false;
    };
  }

  private static boolean isBooleanConstraintSupported(String raw) {
    // Skip constraints that mention quoted strings, !=, =, or attribute checks.
    // Example: LetBinding IMPLIES (LetBinding.Name != "")
    if (raw.contains("\"") || raw.contains("'")) return false;
    if (raw.contains("!=") || raw.contains("=")) return false;
    if (raw.contains(".")) return false;
    return true;
  }

  private static Set<String> referencedFeaturesInSupportedConstraints(ParsedModel model) {
    Set<String> out = new HashSet<>();
    for (String c : model.constraints) {
      if (!isBooleanConstraintSupported(c)) continue;
      for (String ident : extractIdentifiers(c)) {
        if (!isKeyword(ident)) out.add(model.resolveFeatureIdent(ident));
      }
    }
    return out;
  }

  // ---------------- boolean expression parsing ----------------

  // Tokenizer for the small boolean language subset
  private static final Pattern TOKENS =
      Pattern.compile("\\(|\\)|REQUIRES|IMPLIES|AND|OR|NOT|[A-Za-z_][A-Za-z0-9_\\-]*");

  private static Expr parseConstraintAsExpr(String raw, ParsedModel model) {
    // Convert "A REQUIRES B" into "A IMPLIES B"
    String normalized = raw.replace(" REQUIRES ", " IMPLIES ");
    List<String> tokens = tokenize(normalized);

    // Parse with IMPLIES as lowest precedence right-associative operator
    Parser p = new Parser(tokens, model);
    Expr expr = p.parseImplies();
    if (p.hasMore()) {
      throw new IllegalArgumentException("Unexpected tokens at end of constraint: " + raw);
    }
    return expr;
  }

  private static List<String> tokenize(String s) {
    List<String> out = new ArrayList<>();
    Matcher m = TOKENS.matcher(s);
    while (m.find()) out.add(m.group());
    return out;
  }

  private static final class Parser {
    private final List<String> t;
    private final ParsedModel model;
    private int i = 0;

    Parser(List<String> tokens, ParsedModel model) {
      this.t = tokens;
      this.model = model;
    }

    boolean hasMore() {
      return i < t.size();
    }

    String peek() {
      return hasMore() ? t.get(i) : null;
    }

    String next() {
      return hasMore() ? t.get(i++) : null;
    }

    boolean accept(String tok) {
      if (tok.equals(peek())) {
        i++;
        return true;
      }
      return false;
    }

    Expr parseImplies() {
      Expr left = parseOr();
      if (accept("IMPLIES")) {
        Expr right = parseImplies(); // right-associative
        return new Implies(left, right);
      }
      return left;
    }

    Expr parseOr() {
      Expr left = parseAnd();
      while (accept("OR")) {
        Expr right = parseAnd();
        left = new Or(left, right);
      }
      return left;
    }

    Expr parseAnd() {
      Expr left = parseNot();
      while (accept("AND")) {
        Expr right = parseNot();
        left = new And(left, right);
      }
      return left;
    }

    Expr parseNot() {
      if (accept("NOT")) {
        return new Not(parseNot());
      }
      return parseAtom();
    }

    Expr parseAtom() {
      if (accept("(")) {
        Expr inner = parseImplies();
        if (!accept(")")) throw new IllegalArgumentException("Missing ')'");
        return inner;
      }
      String ident = next();
      if (ident == null) throw new IllegalArgumentException("Unexpected end of input");
      if (isKeyword(ident)) throw new IllegalArgumentException("Unexpected keyword: " + ident);
      return new Var(model.resolveFeatureIdent(ident));
    }
  }

  // ---------------- SAT encoding (Tseitin) ----------------

  private static final class SatEncoding {
    private final Map<String, Integer> vars = new HashMap<>();
    private int nextVar = 1;
    private final List<int[]> clauses = new ArrayList<>();

    SatEncoding(Set<String> featureNames) {
      for (String f : featureNames) {
        vars.put(f, nextVar++);
      }
    }

    int var(String feature) {
      Integer v = vars.get(feature);
      if (v == null) throw new IllegalArgumentException("Unknown feature: " + feature);
      return v;
    }

    void addConstraint(Expr expr) {
      int top = encode(expr);
      // require constraint expression to be true
      clauses.add(new int[] { top });
    }

    ISolver buildSolver() throws ContradictionException {
      ISolver solver = SolverFactory.newDefault();
      solver.newVar(nextVar);
      solver.setExpectedNumberOfClauses(clauses.size());
      for (int[] c : clauses) {
        solver.addClause(new VecInt(c));
      }
      return solver;
    }

    private int fresh() {
      return nextVar++;
    }

    private int encode(Expr e) {
      if (e instanceof Var v) return var(v.name);
      if (e instanceof Not n) {
        int a = encode(n.inner);
        int x = fresh();
        // x <-> ¬a  ===  (¬x ∨ ¬a) ∧ (x ∨ a)
        clauses.add(new int[] { -x, -a });
        clauses.add(new int[] { x, a });
        return x;
      }
      if (e instanceof And a) {
        int l = encode(a.left);
        int r = encode(a.right);
        int x = fresh();
        // x <-> (l ∧ r)  === (¬x ∨ l) ∧ (¬x ∨ r) ∧ (x ∨ ¬l ∨ ¬r)
        clauses.add(new int[] { -x, l });
        clauses.add(new int[] { -x, r });
        clauses.add(new int[] { x, -l, -r });
        return x;
      }
      if (e instanceof Or o) {
        int l = encode(o.left);
        int r = encode(o.right);
        int x = fresh();
        // x <-> (l ∨ r) === (¬l ∨ x) ∧ (¬r ∨ x) ∧ (¬x ∨ l ∨ r)
        clauses.add(new int[] { -l, x });
        clauses.add(new int[] { -r, x });
        clauses.add(new int[] { -x, l, r });
        return x;
      }
      if (e instanceof Implies imp) {
        // (a -> b) is (!a OR b)
        return encode(new Or(new Not(imp.left), imp.right));
      }
      throw new IllegalArgumentException("Unknown Expr: " + e.getClass().getName());
    }
  }

  // ---------------- AST ----------------

  private sealed interface Expr permits Var, Not, And, Or, Implies {}

  private record Var(String name) implements Expr {}

  private record Not(Expr inner) implements Expr {}

  private record And(Expr left, Expr right) implements Expr {}

  private record Or(Expr left, Expr right) implements Expr {}

  private record Implies(Expr left, Expr right) implements Expr {}

  // ---------------- model ----------------

  private record ParsedModel(
      Set<String> featureNames,
      List<String> constraints,
      Map<String, String> normalizedToCanonical) {

    String resolveFeatureIdent(String ident) {
      if (featureNames.contains(ident)) {
        return ident;
      }
      String canonical = normalizedToCanonical.get(normalizeFeatureName(ident));
      if (canonical != null) {
        return canonical;
      }
      throw new IllegalArgumentException("Unknown feature: " + ident);
    }
  }
}

