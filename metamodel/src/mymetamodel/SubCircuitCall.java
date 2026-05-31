/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Sub Circuit Call</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.SubCircuitCall#getTargetName <em>Target Name</em>}</li>
 *   <li>{@link mymetamodel.SubCircuitCall#getConstraintBlock <em>Constraint Block</em>}</li>
 * </ul>
 *
 * @see mymetamodel.MymetamodelPackage#getSubCircuitCall()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='TargetMustExist'"
 * @generated
 */
public interface SubCircuitCall extends EObject {
	/**
	 * Returns the value of the '<em><b>Target Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Name</em>' attribute.
	 * @see #setTargetName(String)
	 * @see mymetamodel.MymetamodelPackage#getSubCircuitCall_TargetName()
	 * @model
	 * @generated
	 */
	String getTargetName();

	/**
	 * Sets the value of the '{@link mymetamodel.SubCircuitCall#getTargetName <em>Target Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Name</em>' attribute.
	 * @see #getTargetName()
	 * @generated
	 */
	void setTargetName(String value);

	/**
	 * Returns the value of the '<em><b>Constraint Block</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link mymetamodel.ConstraintBlock#getSubCircuitCalls <em>Sub Circuit Calls</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Constraint Block</em>' container reference.
	 * @see #setConstraintBlock(ConstraintBlock)
	 * @see mymetamodel.MymetamodelPackage#getSubCircuitCall_ConstraintBlock()
	 * @see mymetamodel.ConstraintBlock#getSubCircuitCalls
	 * @model opposite="subCircuitCalls" required="true" transient="false"
	 * @generated
	 */
	ConstraintBlock getConstraintBlock();

	/**
	 * Sets the value of the '{@link mymetamodel.SubCircuitCall#getConstraintBlock <em>Constraint Block</em>}' container reference.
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
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'SubCircuitCall must specify a target name.\',\n\tstatus : Boolean = \n    \t\tnot self.TargetName.oclIsUndefined() and self.TargetName.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean TargetNameMustBeSet(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Called sub-circuit does not exist in this circuit.\',\n\tstatus : Boolean = \n\t\t    not self.TargetName.oclIsUndefined() implies\n\t\t    Circuit.allInstances()-&gt;select(c | not c.oclIsKindOf(SubCircuit))\n\t\t        -&gt;exists(root | root.subCircuits-&gt;exists(s | s.Name = self.TargetName))\n}.status'"
	 * @generated
	 */
	boolean TargetMustExist(DiagnosticChain diagnostics, Map<Object, Object> context);

} // SubCircuitCall
