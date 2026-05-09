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
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.ocl.pivot.internal.delegate.OCLDelegateDomain;
import org.eclipse.ocl.pivot.model.OCLstdlib;
import org.eclipse.ocl.xtext.oclinecore.OCLinEcoreStandaloneSetup;
import org.eclipse.ocl.xtext.oclstdlib.OCLstdlibStandaloneSetup;
import org.eclipse.ocl.xtext.oclinecore.validation.OCLinEcoreEObjectValidator;
import org.eclipse.ocl.xtext.base.utilities.ValidationRegistryAdapter;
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

    // Ensure *.ecore / OCL Pivot delegates / stdlib are available in standalone.
    OCLinEcoreStandaloneSetup.doSetup();
    OCLstdlibStandaloneSetup.doSetup();
    OCLstdlib.install();
    OCLDelegateDomain.initialize(rs);

    // Ensure we can load plain XMI (*.xmi).
    rs.getResourceFactoryRegistry()
        .getExtensionToFactoryMap()
        .putIfAbsent("xmi", new XMIResourceFactoryImpl());

    // Use local validation registry so OCL validators are respected in standalone.
    var validationRegistry = ValidationRegistryAdapter.getAdapter(rs);
    validationRegistry.put(null, new OCLinEcoreEObjectValidator());

    // Load metamodel
    Resource ecoreRes = rs.getResource(URI.createFileURI(ecorePath.toString()), true);
    if (ecoreRes.getContents().isEmpty() || !(ecoreRes.getContents().get(0) instanceof EPackage)) {
      fail("Expected first root element of My.ecore to be an EPackage.");
      return;
    }
    EPackage pkg = (EPackage) ecoreRes.getContents().get(0);
    rs.getPackageRegistry().put(pkg.getNsURI(), pkg);

    Diagnostician diagnostician = new Diagnostician(validationRegistry);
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
      Resource xmiRes = rs.getResource(URI.createFileURI(xmiPath.toString()), true);
      if (xmiRes.getContents().isEmpty()) {
        failures.append("\n== ").append(repoRoot.relativize(xmiPath)).append(" ==\n");
        failures.append("- [ERROR] No root element\n");
        continue;
      }
      EObject root = xmiRes.getContents().get(0);

      BasicDiagnostic diags = diagnostician.createDefaultDiagnostic(root);
      diagnostician.validate(root, diags, context);
      if (diags.getSeverity() != Diagnostic.OK) {
        failures.append("\n== ").append(repoRoot.relativize(xmiPath)).append(" ==\n");
        failures.append(render(diags));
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

