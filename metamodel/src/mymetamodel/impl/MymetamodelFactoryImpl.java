/**
 */
package mymetamodel.impl;

import mymetamodel.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class MymetamodelFactoryImpl extends EFactoryImpl implements MymetamodelFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static MymetamodelFactory init() {
		try {
			MymetamodelFactory theMymetamodelFactory = (MymetamodelFactory)EPackage.Registry.INSTANCE.getEFactory(MymetamodelPackage.eNS_URI);
			if (theMymetamodelFactory != null) {
				return theMymetamodelFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new MymetamodelFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MymetamodelFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case MymetamodelPackage.SIGNAL: return createSignal();
			case MymetamodelPackage.CIRCUIT: return createCircuit();
			case MymetamodelPackage.CONSTRAINT_BLOCK: return createConstraintBlock();
			case MymetamodelPackage.COMPARISON: return createComparison();
			case MymetamodelPackage.MUX_EXPRESSION: return createMuxExpression();
			case MymetamodelPackage.LET_BINDING: return createLetBinding();
			case MymetamodelPackage.UNSAFE_BLOCK: return createUnsafeBlock();
			case MymetamodelPackage.ANNOTATION: return createAnnotation();
			case MymetamodelPackage.SUB_CIRCUIT: return createSubCircuit();
			case MymetamodelPackage.SUB_CIRCUIT_CALL: return createSubCircuitCall();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case MymetamodelPackage.EVISIBILITY:
				return createEVisibilityFromString(eDataType, initialValue);
			case MymetamodelPackage.EDIRECTION:
				return createEDirectionFromString(eDataType, initialValue);
			case MymetamodelPackage.ESIGNAL_TYPE:
				return createESignalTypeFromString(eDataType, initialValue);
			case MymetamodelPackage.ECOMPARISON_OPERATION:
				return createEComparisonOperationFromString(eDataType, initialValue);
			case MymetamodelPackage.ECURVE:
				return createECurveFromString(eDataType, initialValue);
			case MymetamodelPackage.EHASH_FUNCTION:
				return createEHashFunctionFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case MymetamodelPackage.EVISIBILITY:
				return convertEVisibilityToString(eDataType, instanceValue);
			case MymetamodelPackage.EDIRECTION:
				return convertEDirectionToString(eDataType, instanceValue);
			case MymetamodelPackage.ESIGNAL_TYPE:
				return convertESignalTypeToString(eDataType, instanceValue);
			case MymetamodelPackage.ECOMPARISON_OPERATION:
				return convertEComparisonOperationToString(eDataType, instanceValue);
			case MymetamodelPackage.ECURVE:
				return convertECurveToString(eDataType, instanceValue);
			case MymetamodelPackage.EHASH_FUNCTION:
				return convertEHashFunctionToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Signal createSignal() {
		SignalImpl signal = new SignalImpl();
		return signal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Circuit createCircuit() {
		CircuitImpl circuit = new CircuitImpl();
		return circuit;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ConstraintBlock createConstraintBlock() {
		ConstraintBlockImpl constraintBlock = new ConstraintBlockImpl();
		return constraintBlock;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Comparison createComparison() {
		ComparisonImpl comparison = new ComparisonImpl();
		return comparison;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MuxExpression createMuxExpression() {
		MuxExpressionImpl muxExpression = new MuxExpressionImpl();
		return muxExpression;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LetBinding createLetBinding() {
		LetBindingImpl letBinding = new LetBindingImpl();
		return letBinding;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public UnsafeBlock createUnsafeBlock() {
		UnsafeBlockImpl unsafeBlock = new UnsafeBlockImpl();
		return unsafeBlock;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Annotation createAnnotation() {
		AnnotationImpl annotation = new AnnotationImpl();
		return annotation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SubCircuit createSubCircuit() {
		SubCircuitImpl subCircuit = new SubCircuitImpl();
		return subCircuit;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SubCircuitCall createSubCircuitCall() {
		SubCircuitCallImpl subCircuitCall = new SubCircuitCallImpl();
		return subCircuitCall;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EVisibility createEVisibilityFromString(EDataType eDataType, String initialValue) {
		EVisibility result = EVisibility.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertEVisibilityToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EDirection createEDirectionFromString(EDataType eDataType, String initialValue) {
		EDirection result = EDirection.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertEDirectionToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ESignalType createESignalTypeFromString(EDataType eDataType, String initialValue) {
		ESignalType result = ESignalType.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertESignalTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EComparisonOperation createEComparisonOperationFromString(EDataType eDataType, String initialValue) {
		EComparisonOperation result = EComparisonOperation.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertEComparisonOperationToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ECurve createECurveFromString(EDataType eDataType, String initialValue) {
		ECurve result = ECurve.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertECurveToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EHashFunction createEHashFunctionFromString(EDataType eDataType, String initialValue) {
		EHashFunction result = EHashFunction.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertEHashFunctionToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MymetamodelPackage getMymetamodelPackage() {
		return (MymetamodelPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static MymetamodelPackage getPackage() {
		return MymetamodelPackage.eINSTANCE;
	}

} //MymetamodelFactoryImpl
