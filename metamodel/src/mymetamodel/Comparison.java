/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Comparison</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.Comparison#getLhs <em>Lhs</em>}</li>
 *   <li>{@link mymetamodel.Comparison#getRhs <em>Rhs</em>}</li>
 *   <li>{@link mymetamodel.Comparison#getOperation <em>Operation</em>}</li>
 *   <li>{@link mymetamodel.Comparison#getConstraintBlock <em>Constraint Block</em>}</li>
 * </ul>
 *
 * @see mymetamodel.MymetamodelPackage#getComparison()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='SameTypeComparison'"
 * @generated
 */
public interface Comparison extends EObject {
	/**
	 * Returns the value of the '<em><b>Lhs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lhs</em>' attribute.
	 * @see #setLhs(String)
	 * @see mymetamodel.MymetamodelPackage#getComparison_Lhs()
	 * @model
	 * @generated
	 */
	String getLhs();

	/**
	 * Sets the value of the '{@link mymetamodel.Comparison#getLhs <em>Lhs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Lhs</em>' attribute.
	 * @see #getLhs()
	 * @generated
	 */
	void setLhs(String value);

	/**
	 * Returns the value of the '<em><b>Rhs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rhs</em>' attribute.
	 * @see #setRhs(String)
	 * @see mymetamodel.MymetamodelPackage#getComparison_Rhs()
	 * @model
	 * @generated
	 */
	String getRhs();

	/**
	 * Sets the value of the '{@link mymetamodel.Comparison#getRhs <em>Rhs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Rhs</em>' attribute.
	 * @see #getRhs()
	 * @generated
	 */
	void setRhs(String value);

	/**
	 * Returns the value of the '<em><b>Operation</b></em>' attribute.
	 * The literals are from the enumeration {@link mymetamodel.EComparisonOperation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operation</em>' attribute.
	 * @see mymetamodel.EComparisonOperation
	 * @see #setOperation(EComparisonOperation)
	 * @see mymetamodel.MymetamodelPackage#getComparison_Operation()
	 * @model
	 * @generated
	 */
	EComparisonOperation getOperation();

	/**
	 * Sets the value of the '{@link mymetamodel.Comparison#getOperation <em>Operation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Operation</em>' attribute.
	 * @see mymetamodel.EComparisonOperation
	 * @see #getOperation()
	 * @generated
	 */
	void setOperation(EComparisonOperation value);

	/**
	 * Returns the value of the '<em><b>Constraint Block</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link mymetamodel.ConstraintBlock#getComparisons <em>Comparisons</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Constraint Block</em>' container reference.
	 * @see #setConstraintBlock(ConstraintBlock)
	 * @see mymetamodel.MymetamodelPackage#getComparison_ConstraintBlock()
	 * @see mymetamodel.ConstraintBlock#getComparisons
	 * @model opposite="comparisons" required="true" transient="false"
	 * @generated
	 */
	ConstraintBlock getConstraintBlock();

	/**
	 * Sets the value of the '{@link mymetamodel.Comparison#getConstraintBlock <em>Constraint Block</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Constraint Block</em>' container reference.
	 * @see #getConstraintBlock()
	 * @generated
	 */
	void setConstraintBlock(ConstraintBlock value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'The Right-Hand Side does not match any declared signal.\',\n\tstatus : Boolean = \n\t\t    self.constraintBlock.circuit.signals-&gt;exists(s | s.Name = self.Rhs) or\n\t\t    self.Rhs.matches(\'[0-9]+\')\n}.status'"
	 * @generated
	 */
	boolean RhsMustBeValidSignalOrLiteral(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Comparison must have a left-hand side.\',\n\tstatus : Boolean = \n\t\t    not self.Lhs.oclIsUndefined() and self.Lhs.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean LhsMustBeSet(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'The Left-Hand Side name does not match any declared signal.\',\n\tstatus : Boolean = \n\t\t    self.constraintBlock.circuit.signals-&gt;exists(s | s.Name = self.Lhs) or\n\t\t    self.Lhs.matches(\'[0-9]+\')\n}.status'"
	 * @generated
	 */
	boolean LhsMustBeValidSignal(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Ordering comparisons require non-Field type.\',\n\tstatus : Boolean = \n\t\t     (not self.Operation.oclIsUndefined() and \n\t\t     self.Operation &lt;&gt; EComparisonOperation::eq) implies\n\t\t     (let leftSig = self.constraintBlock.circuit.signals-&gt;any(s | s.Name = self.Lhs) in\n\t\t     let rightSig = self.constraintBlock.circuit.signals-&gt;any(s | s.Name = self.Rhs) in\n\t\t     (not leftSig.oclIsUndefined() implies leftSig.Type &lt;&gt; ESignalType::Field) and\n\t\t     (not rightSig.oclIsUndefined() implies rightSig.Type &lt;&gt; ESignalType::Field))\n}.status'"
	 * @generated
	 */
	boolean NonEqualityRequiresTypedSignal(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Comparison must have a right-hand side.\',\n\tstatus : Boolean = \n\t\t    not self.Rhs.oclIsUndefined() and self.Rhs.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean RhsMustBeSet(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Comparison must have an operation specified.\',\n\tstatus : Boolean = not self.Operation.oclIsUndefined()\n}.status'"
	 * @generated
	 */
	boolean OperationMustBeSet(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Incompatible types: cannot compare signals of different bit-widths or types.\',\n\tstatus : Boolean = \n\t\t    let leftSig = self.constraintBlock.circuit.signals-&gt;any(s | s.Name = self.Lhs) in\n\t\t    let rightSig = self.constraintBlock.circuit.signals-&gt;any(s | s.Name = self.Rhs) in\n\t\t    (not leftSig.oclIsUndefined() and not rightSig.oclIsUndefined()) implies leftSig.Type = rightSig.Type\n}.status'"
	 * @generated
	 */
	boolean SameTypeComparison(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Comparison
