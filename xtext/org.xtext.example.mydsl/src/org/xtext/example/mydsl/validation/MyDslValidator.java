package org.xtext.example.mydsl.validation;

import org.eclipse.xtext.validation.Check;
import mymetamodel.MymetamodelPackage;
import mymetamodel.Circuit;
import mymetamodel.SubCircuit;
import mymetamodel.Signal;

public class MyDslValidator extends AbstractMyDslValidator {

    public static final String INVALID_CIRCUIT_CASE = "org.xtext.example.mydsl.InvalidCircuitCase";
    public static final String INVALID_SUBCIRCUIT_CASE = "org.xtext.example.mydsl.InvalidSubCircuitCase";
    public static final String INVALID_SIGNAL_CASE = "org.xtext.example.mydsl.InvalidSignalCase";

    @Check
    public void checkCircuitNamingConvention(Circuit circuit) {
        if (circuit instanceof SubCircuit) {
            return;
        }

        String name = circuit.getName();
        if (name != null && !name.isEmpty()) {
            if (!name.matches("^[A-Z][a-zA-Z0-9]*$")) {
                warning(
                    "Circuit name '" + name + "' must use PascalCase (e.g., 'ExampleCircuit'). No underscores allowed.",
                    MymetamodelPackage.Literals.CIRCUIT__NAME,
                    INVALID_CIRCUIT_CASE
                );
            }
        }
    }

    @Check
    public void checkSubCircuitNamingConvention(SubCircuit subCircuit) {
        String name = subCircuit.getName();
        if (name != null && !name.isEmpty()) {
            if (!name.matches("^[A-Z][a-zA-Z0-9]*$")) {
                warning(
                    "SubCircuit name '" + name + "' must use PascalCase (e.g., 'VerifySignature'). No underscores allowed.",
                    MymetamodelPackage.Literals.CIRCUIT__NAME,
                    INVALID_SUBCIRCUIT_CASE
                );
            }
        }
    }

    @Check
    public void checkSignalNamingConvention(Signal signal) {
        String name = signal.getName();
        if (name != null && !name.isEmpty()) {
            if (!name.matches("^[a-z][a-z0-9_]*$")) {
                warning(
                    "Signal name '" + name + "' must use lower snake_case (e.g., 'alice_balance'). No uppercase characters allowed.",
                    MymetamodelPackage.Literals.SIGNAL__NAME,
                    INVALID_SIGNAL_CASE
                );
            }
        }
    }
}