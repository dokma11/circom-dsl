/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Let Binding</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.LetBinding#getName <em>Name</em>}</li>
 *   <li>{@link mymetamodel.LetBinding#getValue <em>Value</em>}</li>
 *   <li>{@link mymetamodel.LetBinding#getConstraintBlock <em>Constraint Block</em>}</li>
 * </ul>
 *
 * @see mymetamodel.MymetamodelPackage#getLetBinding()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='LetValueMustBeSet'"
 * @generated
 */
public interface LetBinding extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see mymetamodel.MymetamodelPackage#getLetBinding_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link mymetamodel.LetBinding#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(String)
	 * @see mymetamodel.MymetamodelPackage#getLetBinding_Value()
	 * @model
	 * @generated
	 */
	String getValue();

	/**
	 * Sets the value of the '{@link mymetamodel.LetBinding#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(String value);

	/**
	 * Returns the value of the '<em><b>Constraint Block</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link mymetamodel.ConstraintBlock#getLetBindings <em>Let Bindings</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Constraint Block</em>' container reference.
	 * @see #setConstraintBlock(ConstraintBlock)
	 * @see mymetamodel.MymetamodelPackage#getLetBinding_ConstraintBlock()
	 * @see mymetamodel.ConstraintBlock#getLetBindings
	 * @model opposite="letBindings" required="true" transient="false"
	 * @generated
	 */
	ConstraintBlock getConstraintBlock();

	/**
	 * Sets the value of the '{@link mymetamodel.LetBinding#getConstraintBlock <em>Constraint Block</em>}' container reference.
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
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'The variable name is a reserved keyword.\',\n\tstatus : Boolean = \n\t        let reserved : Set(String) = Set{\'signal\', \'input\', \'output\', \'public\', \'template\', \'component\', \n\t            \'parallel\', \'var\', \'if\', \'else\', \'for\', \'while\', \'return\', \n\t            \'include\', \'main\', \'assert\', \'log\'} in reserved-&gt;excludes(self.Name)\n}.status'"
	 * @generated
	 */
	boolean LetNoReservedKeywords(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'The variable name is already used by a signal in this circuit.\',\n\tstatus : Boolean = \n        \tself.constraintBlock.circuit.signals-&gt;forAll(s | s.Name &lt;&gt; self.Name)\n}.status'"
	 * @generated
	 */
	boolean UniqueLetName(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'LetBinding must have a non-empty name.\',\n\tstatus : Boolean = \n    \t\tnot self.Name.oclIsUndefined() and self.Name.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean LetNameMustBeSet(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'LetBinding must have a value expression.\',\n\tstatus : Boolean = \n    \t\tnot self.Value.oclIsUndefined() and self.Value.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean LetValueMustBeSet(DiagnosticChain diagnostics, Map<Object, Object> context);

} // LetBinding
