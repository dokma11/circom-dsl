/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Circuit</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.Circuit#getSignals <em>Signals</em>}</li>
 *   <li>{@link mymetamodel.Circuit#getConstraintBlock <em>Constraint Block</em>}</li>
 *   <li>{@link mymetamodel.Circuit#getAnnotations <em>Annotations</em>}</li>
 *   <li>{@link mymetamodel.Circuit#getSubCircuits <em>Sub Circuits</em>}</li>
 *   <li>{@link mymetamodel.Circuit#getName <em>Name</em>}</li>
 * </ul>
 *
 * @see mymetamodel.MymetamodelPackage#getCircuit()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='TargetSubCircuitMustExist'"
 * @generated
 */
public interface Circuit extends EObject {
	/**
	 * Returns the value of the '<em><b>Signals</b></em>' containment reference list.
	 * The list contents are of type {@link mymetamodel.Signal}.
	 * It is bidirectional and its opposite is '{@link mymetamodel.Signal#getCircuit <em>Circuit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Signals</em>' containment reference list.
	 * @see mymetamodel.MymetamodelPackage#getCircuit_Signals()
	 * @see mymetamodel.Signal#getCircuit
	 * @model opposite="circuit" containment="true"
	 * @generated
	 */
	EList<Signal> getSignals();

	/**
	 * Returns the value of the '<em><b>Constraint Block</b></em>' containment reference.
	 * It is bidirectional and its opposite is '{@link mymetamodel.ConstraintBlock#getCircuit <em>Circuit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Constraint Block</em>' containment reference.
	 * @see #setConstraintBlock(ConstraintBlock)
	 * @see mymetamodel.MymetamodelPackage#getCircuit_ConstraintBlock()
	 * @see mymetamodel.ConstraintBlock#getCircuit
	 * @model opposite="circuit" containment="true" required="true"
	 * @generated
	 */
	ConstraintBlock getConstraintBlock();

	/**
	 * Sets the value of the '{@link mymetamodel.Circuit#getConstraintBlock <em>Constraint Block</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Constraint Block</em>' containment reference.
	 * @see #getConstraintBlock()
	 * @generated
	 */
	void setConstraintBlock(ConstraintBlock value);

	/**
	 * Returns the value of the '<em><b>Annotations</b></em>' containment reference list.
	 * The list contents are of type {@link mymetamodel.Annotation}.
	 * It is bidirectional and its opposite is '{@link mymetamodel.Annotation#getCircuit <em>Circuit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Annotations</em>' containment reference list.
	 * @see mymetamodel.MymetamodelPackage#getCircuit_Annotations()
	 * @see mymetamodel.Annotation#getCircuit
	 * @model opposite="circuit" containment="true"
	 * @generated
	 */
	EList<Annotation> getAnnotations();

	/**
	 * Returns the value of the '<em><b>Sub Circuits</b></em>' containment reference list.
	 * The list contents are of type {@link mymetamodel.SubCircuit}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sub Circuits</em>' containment reference list.
	 * @see mymetamodel.MymetamodelPackage#getCircuit_SubCircuits()
	 * @model containment="true"
	 * @generated
	 */
	EList<SubCircuit> getSubCircuits();

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see mymetamodel.MymetamodelPackage#getCircuit_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link mymetamodel.Circuit#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Every circuit must have a ConstraintBlock.\',\n\tstatus : Boolean = \n        \tnot self.constraintBlock.oclIsUndefined()\n}.status'"
	 * @generated
	 */
	boolean HasConstraintBlock(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'SHA256 is not compatible with bls12_381 curve due to circuit size constraints.\',\n\tstatus : Boolean = \n\t\t    (self.annotations.Curve = ECurve::bls12_381) implies (self.annotations.HashFunction &lt;&gt; EHashFunction::SHA256)\n}.status'"
	 * @generated
	 */
	boolean Bls12381IncompatibleWithSHA256(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'This name has already been used by another signal in this circuit.\',\n\tstatus : Boolean = \n\t\t\tself.signals-&gt;isUnique(Name)\n}.status'"
	 * @generated
	 */
	boolean UniqueSignalNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'A circuit/template cannot instantiate itself (recursion is forbidden).\',\n\tstatus : Boolean = \n\t\t\tself.subCircuits-&gt;forAll(s | s &lt;&gt; self)\n}.status'"
	 * @generated
	 */
	boolean NoSelfInclusion(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Circuit must have a non-empty name.\',\n\tstatus : Boolean = \n    \t\tnot self.Name.oclIsUndefined() and self.Name.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean CircuitNameIsSet(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'The model must contain at least one root circuit definition.\',\n\tstatus : Boolean = \n    \t\tCircuit.allInstances()-&gt;select(c | not c.oclIsKindOf(SubCircuit))-&gt;notEmpty()\n}.status'"
	 * @generated
	 */
	boolean AtLeastOneCircuit(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Two circuits cannot share the same name in the same model.\',\n\tstatus : Boolean = \n    \t\tCircuit.allInstances()-&gt;isUnique(Name)\n}.status'"
	 * @generated
	 */
	boolean UniqueCircuitNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Called sub-circuit does not exist.\',\n\tstatus : Boolean = \n\t\t    self.constraintBlock.subCircuitCalls-&gt;forAll(call |\n\t\t        not call.TargetName.oclIsUndefined() implies\n\t\t        self.subCircuits-&gt;exists(s | s.Name = call.TargetName)\n\t\t    )\n}.status'"
	 * @generated
	 */
	boolean TargetSubCircuitMustExist(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'The circuit name is a reserved Circom keyword.\',\n\tstatus : Boolean = \n\t        let reserved : Set(String) = Set{\'signal\', \'input\', \'output\', \'public\', \'template\', \'component\', \n\t            \'parallel\', \'var\', \'if\', \'else\', \'for\', \'while\', \'return\', \n\t            \'include\', \'main\', \'assert\', \'log\'} in\n\t        reserved-&gt;excludes(self.Name)\n}.status'"
	 * @generated
	 */
	boolean ValidCircuitName(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Circuit
