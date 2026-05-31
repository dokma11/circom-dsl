/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Constraint Block</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.ConstraintBlock#getCircuit <em>Circuit</em>}</li>
 *   <li>{@link mymetamodel.ConstraintBlock#isOrdered <em>Ordered</em>}</li>
 *   <li>{@link mymetamodel.ConstraintBlock#getComparisons <em>Comparisons</em>}</li>
 *   <li>{@link mymetamodel.ConstraintBlock#getMuxExpressions <em>Mux Expressions</em>}</li>
 *   <li>{@link mymetamodel.ConstraintBlock#getLetBindings <em>Let Bindings</em>}</li>
 *   <li>{@link mymetamodel.ConstraintBlock#getUnsafeBlocks <em>Unsafe Blocks</em>}</li>
 *   <li>{@link mymetamodel.ConstraintBlock#getSubCircuitCalls <em>Sub Circuit Calls</em>}</li>
 * </ul>
 *
 * @see mymetamodel.MymetamodelPackage#getConstraintBlock()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='MaxOneUnsafeBlock'"
 * @generated
 */
public interface ConstraintBlock extends EObject {
	/**
	 * Returns the value of the '<em><b>Circuit</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link mymetamodel.Circuit#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Circuit</em>' container reference.
	 * @see #setCircuit(Circuit)
	 * @see mymetamodel.MymetamodelPackage#getConstraintBlock_Circuit()
	 * @see mymetamodel.Circuit#getConstraintBlock
	 * @model opposite="constraintBlock" required="true" transient="false"
	 * @generated
	 */
	Circuit getCircuit();

	/**
	 * Sets the value of the '{@link mymetamodel.ConstraintBlock#getCircuit <em>Circuit</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Circuit</em>' container reference.
	 * @see #getCircuit()
	 * @generated
	 */
	void setCircuit(Circuit value);

	/**
	 * Returns the value of the '<em><b>Ordered</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ordered</em>' attribute.
	 * @see #setOrdered(boolean)
	 * @see mymetamodel.MymetamodelPackage#getConstraintBlock_Ordered()
	 * @model required="true"
	 * @generated
	 */
	boolean isOrdered();

	/**
	 * Sets the value of the '{@link mymetamodel.ConstraintBlock#isOrdered <em>Ordered</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ordered</em>' attribute.
	 * @see #isOrdered()
	 * @generated
	 */
	void setOrdered(boolean value);

	/**
	 * Returns the value of the '<em><b>Comparisons</b></em>' containment reference list.
	 * The list contents are of type {@link mymetamodel.Comparison}.
	 * It is bidirectional and its opposite is '{@link mymetamodel.Comparison#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Comparisons</em>' containment reference list.
	 * @see mymetamodel.MymetamodelPackage#getConstraintBlock_Comparisons()
	 * @see mymetamodel.Comparison#getConstraintBlock
	 * @model opposite="constraintBlock" containment="true"
	 * @generated
	 */
	EList<Comparison> getComparisons();

	/**
	 * Returns the value of the '<em><b>Mux Expressions</b></em>' containment reference list.
	 * The list contents are of type {@link mymetamodel.MuxExpression}.
	 * It is bidirectional and its opposite is '{@link mymetamodel.MuxExpression#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mux Expressions</em>' containment reference list.
	 * @see mymetamodel.MymetamodelPackage#getConstraintBlock_MuxExpressions()
	 * @see mymetamodel.MuxExpression#getConstraintBlock
	 * @model opposite="constraintBlock" containment="true"
	 * @generated
	 */
	EList<MuxExpression> getMuxExpressions();

	/**
	 * Returns the value of the '<em><b>Let Bindings</b></em>' containment reference list.
	 * The list contents are of type {@link mymetamodel.LetBinding}.
	 * It is bidirectional and its opposite is '{@link mymetamodel.LetBinding#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Let Bindings</em>' containment reference list.
	 * @see mymetamodel.MymetamodelPackage#getConstraintBlock_LetBindings()
	 * @see mymetamodel.LetBinding#getConstraintBlock
	 * @model opposite="constraintBlock" containment="true"
	 * @generated
	 */
	EList<LetBinding> getLetBindings();

	/**
	 * Returns the value of the '<em><b>Unsafe Blocks</b></em>' containment reference list.
	 * The list contents are of type {@link mymetamodel.UnsafeBlock}.
	 * It is bidirectional and its opposite is '{@link mymetamodel.UnsafeBlock#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Unsafe Blocks</em>' containment reference list.
	 * @see mymetamodel.MymetamodelPackage#getConstraintBlock_UnsafeBlocks()
	 * @see mymetamodel.UnsafeBlock#getConstraintBlock
	 * @model opposite="constraintBlock" containment="true"
	 * @generated
	 */
	EList<UnsafeBlock> getUnsafeBlocks();

	/**
	 * Returns the value of the '<em><b>Sub Circuit Calls</b></em>' containment reference list.
	 * The list contents are of type {@link mymetamodel.SubCircuitCall}.
	 * It is bidirectional and its opposite is '{@link mymetamodel.SubCircuitCall#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sub Circuit Calls</em>' containment reference list.
	 * @see mymetamodel.MymetamodelPackage#getConstraintBlock_SubCircuitCalls()
	 * @see mymetamodel.SubCircuitCall#getConstraintBlock
	 * @model opposite="constraintBlock" containment="true"
	 * @generated
	 */
	EList<SubCircuitCall> getSubCircuitCalls();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'ConstraintBlock must contain at least one statement.\',\n\tstatus : Boolean = \n\t\t    self.comparisons-&gt;notEmpty() or \n\t\t    self.muxExpressions-&gt;notEmpty() or \n\t\t    self.letBindings-&gt;notEmpty() or\n\t\t    self.subCircuitCalls-&gt;notEmpty()\n}.status'"
	 * @generated
	 */
	boolean MustHaveLogic(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Two LetBindings cannot share the same name in the same block.\',\n\tstatus : Boolean = \n    \t\tself.letBindings-&gt;isUnique(Name)\n}.status'"
	 * @generated
	 */
	boolean UniqueLetBindingNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Only one UnsafeBlock is permitted per ConstraintBlock to enforce auditability.\',\n\tstatus : Boolean = \n    \t\tself.unsafeBlocks-&gt;size() &lt;= 1\n}.status'"
	 * @generated
	 */
	boolean MaxOneUnsafeBlock(DiagnosticChain diagnostics, Map<Object, Object> context);

} // ConstraintBlock
