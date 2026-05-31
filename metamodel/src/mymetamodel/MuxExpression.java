/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Mux Expression</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.MuxExpression#getCondition <em>Condition</em>}</li>
 *   <li>{@link mymetamodel.MuxExpression#getTrueBranch <em>True Branch</em>}</li>
 *   <li>{@link mymetamodel.MuxExpression#getFalseBranch <em>False Branch</em>}</li>
 *   <li>{@link mymetamodel.MuxExpression#getConstraintBlock <em>Constraint Block</em>}</li>
 * </ul>
 *
 * @see mymetamodel.MymetamodelPackage#getMuxExpression()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='MuxBranchesMustBeSet'"
 * @generated
 */
public interface MuxExpression extends EObject {
	/**
	 * Returns the value of the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Condition</em>' attribute.
	 * @see #setCondition(String)
	 * @see mymetamodel.MymetamodelPackage#getMuxExpression_Condition()
	 * @model
	 * @generated
	 */
	String getCondition();

	/**
	 * Sets the value of the '{@link mymetamodel.MuxExpression#getCondition <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Condition</em>' attribute.
	 * @see #getCondition()
	 * @generated
	 */
	void setCondition(String value);

	/**
	 * Returns the value of the '<em><b>True Branch</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>True Branch</em>' attribute.
	 * @see #setTrueBranch(String)
	 * @see mymetamodel.MymetamodelPackage#getMuxExpression_TrueBranch()
	 * @model
	 * @generated
	 */
	String getTrueBranch();

	/**
	 * Sets the value of the '{@link mymetamodel.MuxExpression#getTrueBranch <em>True Branch</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>True Branch</em>' attribute.
	 * @see #getTrueBranch()
	 * @generated
	 */
	void setTrueBranch(String value);

	/**
	 * Returns the value of the '<em><b>False Branch</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>False Branch</em>' attribute.
	 * @see #setFalseBranch(String)
	 * @see mymetamodel.MymetamodelPackage#getMuxExpression_FalseBranch()
	 * @model
	 * @generated
	 */
	String getFalseBranch();

	/**
	 * Sets the value of the '{@link mymetamodel.MuxExpression#getFalseBranch <em>False Branch</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>False Branch</em>' attribute.
	 * @see #getFalseBranch()
	 * @generated
	 */
	void setFalseBranch(String value);

	/**
	 * Returns the value of the '<em><b>Constraint Block</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link mymetamodel.ConstraintBlock#getMuxExpressions <em>Mux Expressions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Constraint Block</em>' container reference.
	 * @see #setConstraintBlock(ConstraintBlock)
	 * @see mymetamodel.MymetamodelPackage#getMuxExpression_ConstraintBlock()
	 * @see mymetamodel.ConstraintBlock#getMuxExpressions
	 * @model opposite="muxExpressions" required="true" transient="false"
	 * @generated
	 */
	ConstraintBlock getConstraintBlock();

	/**
	 * Sets the value of the '{@link mymetamodel.MuxExpression#getConstraintBlock <em>Constraint Block</em>}' container reference.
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
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'One or both Mux branches refer to non-existent signals.\',\n\tstatus : Boolean = \n\t\t    (not self.TrueBranch.oclIsUndefined() implies self.constraintBlock.circuit.signals-&gt;exists(s | s.Name = self.TrueBranch)) and\n\t\t    (not self.FalseBranch.oclIsUndefined() implies self.constraintBlock.circuit.signals-&gt;exists(s | s.Name = self.FalseBranch))\n}.status'"
	 * @generated
	 */
	boolean MuxBranchesAreValid(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Mux condition must reference a boolean-typed signal.\',\n\tstatus : Boolean = \n\t\t    let condSig = self.constraintBlock.circuit.signals-&gt;any(s | s.Name = self.Condition) in\n\t\t    not condSig.oclIsUndefined() and condSig.Type = ESignalType::_\'Boolean\'\n}.status'"
	 * @generated
	 */
	boolean MuxConditionMustBeBool(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Mux condition must be specified.\',\n\tstatus : Boolean = \n    \t\tnot self.Condition.oclIsUndefined() and self.Condition.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean MuxConditionMustBeSet(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Mux branches are identical, making the logic redundant.\',\n\tstatus : Boolean = \n    \t\tself.TrueBranch &lt;&gt; self.FalseBranch\n}.status'"
	 * @generated
	 */
	boolean UsefulMux(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Mux branches must be specified.\',\n\tstatus : Boolean = \n\t\t    not self.TrueBranch.oclIsUndefined() and self.TrueBranch.size() &gt; 0 and\n\t\t    not self.FalseBranch.oclIsUndefined() and self.FalseBranch.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean MuxBranchesMustBeSet(DiagnosticChain diagnostics, Map<Object, Object> context);

} // MuxExpression
