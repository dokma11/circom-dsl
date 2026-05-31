/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Unsafe Block</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.UnsafeBlock#getReason <em>Reason</em>}</li>
 *   <li>{@link mymetamodel.UnsafeBlock#getConstraintBlock <em>Constraint Block</em>}</li>
 * </ul>
 *
 * @see mymetamodel.MymetamodelPackage#getUnsafeBlock()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='MustExplainUnsafe'"
 * @generated
 */
public interface UnsafeBlock extends EObject {
	/**
	 * Returns the value of the '<em><b>Reason</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Reason</em>' attribute.
	 * @see #setReason(String)
	 * @see mymetamodel.MymetamodelPackage#getUnsafeBlock_Reason()
	 * @model
	 * @generated
	 */
	String getReason();

	/**
	 * Sets the value of the '{@link mymetamodel.UnsafeBlock#getReason <em>Reason</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Reason</em>' attribute.
	 * @see #getReason()
	 * @generated
	 */
	void setReason(String value);

	/**
	 * Returns the value of the '<em><b>Constraint Block</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link mymetamodel.ConstraintBlock#getUnsafeBlocks <em>Unsafe Blocks</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Constraint Block</em>' container reference.
	 * @see #setConstraintBlock(ConstraintBlock)
	 * @see mymetamodel.MymetamodelPackage#getUnsafeBlock_ConstraintBlock()
	 * @see mymetamodel.ConstraintBlock#getUnsafeBlocks
	 * @model opposite="unsafeBlocks" required="true" transient="false"
	 * @generated
	 */
	ConstraintBlock getConstraintBlock();

	/**
	 * Sets the value of the '{@link mymetamodel.UnsafeBlock#getConstraintBlock <em>Constraint Block</em>}' container reference.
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
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'A reason must be provided for using an Unsafe block.\',\n\tstatus : Boolean = \n    \t\tnot self.Reason.oclIsUndefined() and self.Reason.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean MustExplainUnsafe(DiagnosticChain diagnostics, Map<Object, Object> context);

} // UnsafeBlock
