/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Annotation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.Annotation#getCircuit <em>Circuit</em>}</li>
 *   <li>{@link mymetamodel.Annotation#getCurve <em>Curve</em>}</li>
 *   <li>{@link mymetamodel.Annotation#getHashFunction <em>Hash Function</em>}</li>
 * </ul>
 *
 * @see mymetamodel.MymetamodelPackage#getAnnotation()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='Bls12381IncompatibleWithSHA256'"
 * @generated
 */
public interface Annotation extends EObject {
	/**
	 * Returns the value of the '<em><b>Circuit</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link mymetamodel.Circuit#getAnnotations <em>Annotations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Circuit</em>' container reference.
	 * @see #setCircuit(Circuit)
	 * @see mymetamodel.MymetamodelPackage#getAnnotation_Circuit()
	 * @see mymetamodel.Circuit#getAnnotations
	 * @model opposite="annotations" required="true" transient="false"
	 * @generated
	 */
	Circuit getCircuit();

	/**
	 * Sets the value of the '{@link mymetamodel.Annotation#getCircuit <em>Circuit</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Circuit</em>' container reference.
	 * @see #getCircuit()
	 * @generated
	 */
	void setCircuit(Circuit value);

	/**
	 * Returns the value of the '<em><b>Curve</b></em>' attribute.
	 * The literals are from the enumeration {@link mymetamodel.ECurve}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Curve</em>' attribute.
	 * @see mymetamodel.ECurve
	 * @see #setCurve(ECurve)
	 * @see mymetamodel.MymetamodelPackage#getAnnotation_Curve()
	 * @model
	 * @generated
	 */
	ECurve getCurve();

	/**
	 * Sets the value of the '{@link mymetamodel.Annotation#getCurve <em>Curve</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Curve</em>' attribute.
	 * @see mymetamodel.ECurve
	 * @see #getCurve()
	 * @generated
	 */
	void setCurve(ECurve value);

	/**
	 * Returns the value of the '<em><b>Hash Function</b></em>' attribute.
	 * The literals are from the enumeration {@link mymetamodel.EHashFunction}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Hash Function</em>' attribute.
	 * @see mymetamodel.EHashFunction
	 * @see #setHashFunction(EHashFunction)
	 * @see mymetamodel.MymetamodelPackage#getAnnotation_HashFunction()
	 * @model
	 * @generated
	 */
	EHashFunction getHashFunction();

	/**
	 * Sets the value of the '{@link mymetamodel.Annotation#getHashFunction <em>Hash Function</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Hash Function</em>' attribute.
	 * @see mymetamodel.EHashFunction
	 * @see #getHashFunction()
	 * @generated
	 */
	void setHashFunction(EHashFunction value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'An annotation must specify at least a Curve or a HashFunction.\',\n\tstatus : Boolean = \n    \t\tnot self.Curve.oclIsUndefined() or not self.HashFunction.oclIsUndefined()\n}.status'"
	 * @generated
	 */
	boolean AnnotationMustHaveContent(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'SHA256 is not compatible with bls12_381 curve due to circuit size constraints.\',\n\tstatus : Boolean = \n\t\t    (self.Curve = ECurve::bls12_381) implies (self.HashFunction &lt;&gt; EHashFunction::SHA256)\n}.status'"
	 * @generated
	 */
	boolean Bls12381IncompatibleWithSHA256(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Annotation
