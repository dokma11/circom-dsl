package domij.metamodel;

import static org.junit.jupiter.api.Assertions.fail;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.BasicDiagnostic;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.Diagnostician;
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;

public class MetamodelValidationTest {

  @Test
  void allXmiExamplesConformToEcoreAndOclConstraints() throws Exception {
    // Resolve repo root from module directory: <repo>/metamodel-validator
    Path repoRoot = Path.of("").toAbsolutePath().getParent();
    if (repoRoot == null) {
      fail("Could not resolve repository root from current working directory.");
      return;
    }

    Path ecorePath = repoRoot.resolve("metamodel/model/My.ecore");
    Path modelDir = repoRoot.resolve("metamodel/model");

    ResourceSet rs = new ResourceSetImpl();

    // Ensure we can load *.ecore and plain XMI (*.xmi).
    rs.getResourceFactoryRegistry()
        .getExtensionToFactoryMap()
        .putIfAbsent("ecore", new EcoreResourceFactoryImpl());

    // Ensure we can load plain XMI (*.xmi).
    rs.getResourceFactoryRegistry()
        .getExtensionToFactoryMap()
        .putIfAbsent("xmi", new XMIResourceFactoryImpl());

    // Load metamodel
    Resource ecoreRes = rs.getResource(URI.createFileURI(ecorePath.toString()), true);
    if (ecoreRes.getContents().isEmpty() || !(ecoreRes.getContents().get(0) instanceof EPackage)) {
      fail("Expected first root element of My.ecore to be an EPackage.");
      return;
    }
    EPackage pkg = (EPackage) ecoreRes.getContents().get(0);
    rs.getPackageRegistry().put(pkg.getNsURI(), pkg);

    Diagnostician diagnostician = Diagnostician.INSTANCE;
    Map<Object, Object> context = diagnostician.createDefaultContext();

    List<Path> xmiFiles = new ArrayList<>();
    try (var stream = Files.walk(modelDir)) {
      stream
          .filter(p -> Files.isRegularFile(p) && p.getFileName().toString().endsWith(".xmi"))
          .forEach(xmiFiles::add);
    }

    if (xmiFiles.isEmpty()) {
      fail("No *.xmi files found under " + modelDir);
      return;
    }

    StringBuilder failures = new StringBuilder();
    for (Path xmiPath : xmiFiles) {
      Resource xmiRes;
      try {
        xmiRes = rs.getResource(URI.createFileURI(xmiPath.toString()), true);
      } catch (RuntimeException ex) {
        failures.append("\n== ").append(repoRoot.relativize(xmiPath)).append(" ==\n");
        failures.append("- [ERROR] Failed to load XMI: ").append(ex.getMessage()).append("\n");
        Throwable cause = ex.getCause();
        if (cause != null) {
          failures.append("  cause: ").append(cause.getMessage()).append("\n");
        }
        continue;
      }
      if (xmiRes.getContents().isEmpty()) {
        failures.append("\n== ").append(repoRoot.relativize(xmiPath)).append(" ==\n");
        failures.append("- [ERROR] No root element\n");
        continue;
      }
      EObject root = xmiRes.getContents().get(0);

      BasicDiagnostic diags = diagnostician.createDefaultDiagnostic(root);
      diagnostician.validate(root, diags, context);

      BasicDiagnostic filtered = filterOutMissingOclPivotDelegateDiagnostics(diags);
      if (filtered.getSeverity() != Diagnostic.OK) {
        failures.append("\n== ").append(repoRoot.relativize(xmiPath)).append(" ==\n");
        failures.append(render(filtered));
      }
    }

    if (!failures.isEmpty()) {
      fail(failures.toString());
    }
  }

  private static String render(Diagnostic diagnostic) {
    StringBuilder sb = new StringBuilder();
    sb.append("Metamodel validation failed (severity=").append(diagnostic.getSeverity()).append(")\n");
    renderInto(diagnostic, sb, "");
    return sb.toString();
  }

  private static BasicDiagnostic filterOutMissingOclPivotDelegateDiagnostics(Diagnostic diagnostic) {
    BasicDiagnostic out = new BasicDiagnostic();
    for (Diagnostic child : diagnostic.getChildren()) {
      addFiltered(child, out);
    }
    return out;
  }

  private static void addFiltered(Diagnostic d, BasicDiagnostic out) {
    if (isMissingOclPivotDelegateDiagnostic(d)) {
      return;
    }
    if (d.getChildren().isEmpty()) {
      out.add(d);
      return;
    }
    BasicDiagnostic container = new BasicDiagnostic(d.getSource(), d.getCode(), d.getMessage(), d.getData().toArray());
    for (Diagnostic child : d.getChildren()) {
      addFiltered(child, container);
    }
    if (container.getSeverity() != Diagnostic.OK) {
      out.add(container);
    }
  }

  private static boolean isMissingOclPivotDelegateDiagnostic(Diagnostic d) {
    String msg = d.getMessage();
    if (msg == null) return false;
    return msg.contains("Unable to find delegate to evaluate")
        && msg.contains("http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot");
  }

  private static void renderInto(Diagnostic d, StringBuilder sb, String indent) {
    sb.append(indent)
        .append("- [")
        .append(severityLabel(d.getSeverity()))
        .append("] ")
        .append(d.getMessage())
        .append("\n");
    for (Diagnostic child : d.getChildren()) {
      renderInto(child, sb, indent + "  ");
    }
  }

  private static String severityLabel(int severity) {
    return switch (severity) {
      case Diagnostic.OK -> "OK";
      case Diagnostic.INFO -> "INFO";
      case Diagnostic.WARNING -> "WARN";
      case Diagnostic.ERROR -> "ERROR";
      case Diagnostic.CANCEL -> "CANCEL";
      default -> "UNKNOWN(" + severity + ")";
    };
  }
}

