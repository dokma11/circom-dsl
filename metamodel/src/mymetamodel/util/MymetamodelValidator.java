/**
 */
package mymetamodel.util;

import java.util.Map;

import mymetamodel.*;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see mymetamodel.MymetamodelPackage
 * @generated
 */
public class MymetamodelValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final MymetamodelValidator INSTANCE = new MymetamodelValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "mymetamodel";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Bit Width Only For Bits Or Unsigned Type' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__BIT_WIDTH_ONLY_FOR_BITS_OR_UNSIGNED_TYPE = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'No Reserved Keywords' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__NO_RESERVED_KEYWORDS = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Bit Width Required For Bits' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__BIT_WIDTH_REQUIRED_FOR_BITS = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'No Namespace Collision' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__NO_NAMESPACE_COLLISION = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Array Requires Size And Element Type' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__ARRAY_REQUIRES_SIZE_AND_ELEMENT_TYPE = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Array Size Only For Array Type' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__ARRAY_SIZE_ONLY_FOR_ARRAY_TYPE = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Intermediate Must Be Private' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__INTERMEDIATE_MUST_BE_PRIVATE = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Output Must Be Public' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__OUTPUT_MUST_BE_PUBLIC = 8;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Undefined Direction Is Private' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__UNDEFINED_DIRECTION_IS_PRIVATE = 9;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Bit Width Matches Unsigned Type' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__BIT_WIDTH_MATCHES_UNSIGNED_TYPE = 10;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Is Set' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__NAME_IS_SET = 11;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Array Element Type Cannot Be Array' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__ARRAY_ELEMENT_TYPE_CANNOT_BE_ARRAY = 12;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Signal Is Used' of 'Signal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIGNAL__SIGNAL_IS_USED = 13;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Has Constraint Block' of 'Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CIRCUIT__HAS_CONSTRAINT_BLOCK = 19;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Bls12381 Incompatible With SHA256' of 'Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CIRCUIT__BLS12381_INCOMPATIBLE_WITH_SHA256 = 18;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Signal Names' of 'Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CIRCUIT__UNIQUE_SIGNAL_NAMES = 16;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'No Self Inclusion' of 'Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CIRCUIT__NO_SELF_INCLUSION = 17;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Circuit Name Is Set' of 'Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CIRCUIT__CIRCUIT_NAME_IS_SET = 15;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'At Least One Circuit' of 'Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CIRCUIT__AT_LEAST_ONE_CIRCUIT = 14;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Circuit Names' of 'Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CIRCUIT__UNIQUE_CIRCUIT_NAMES = 21;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Target Sub Circuit Must Exist' of 'Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CIRCUIT__TARGET_SUB_CIRCUIT_MUST_EXIST = 22;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Circuit Name' of 'Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CIRCUIT__VALID_CIRCUIT_NAME = 20;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Must Have Logic' of 'Constraint Block'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CONSTRAINT_BLOCK__MUST_HAVE_LOGIC = 23;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Let Binding Names' of 'Constraint Block'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CONSTRAINT_BLOCK__UNIQUE_LET_BINDING_NAMES = 24;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Max One Unsafe Block' of 'Constraint Block'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CONSTRAINT_BLOCK__MAX_ONE_UNSAFE_BLOCK = 25;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Rhs Must Be Valid Signal Or Literal' of 'Comparison'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON__RHS_MUST_BE_VALID_SIGNAL_OR_LITERAL = 26;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Lhs Must Be Set' of 'Comparison'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON__LHS_MUST_BE_SET = 27;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Lhs Must Be Valid Signal' of 'Comparison'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON__LHS_MUST_BE_VALID_SIGNAL = 28;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Non Equality Requires Typed Signal' of 'Comparison'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON__NON_EQUALITY_REQUIRES_TYPED_SIGNAL = 29;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Rhs Must Be Set' of 'Comparison'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON__RHS_MUST_BE_SET = 30;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Operation Must Be Set' of 'Comparison'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON__OPERATION_MUST_BE_SET = 31;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Same Type Comparison' of 'Comparison'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON__SAME_TYPE_COMPARISON = 32;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Mux Branches Are Valid' of 'Mux Expression'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MUX_EXPRESSION__MUX_BRANCHES_ARE_VALID = 33;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Mux Condition Must Be Bool' of 'Mux Expression'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MUX_EXPRESSION__MUX_CONDITION_MUST_BE_BOOL = 34;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Mux Condition Must Be Set' of 'Mux Expression'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MUX_EXPRESSION__MUX_CONDITION_MUST_BE_SET = 35;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Useful Mux' of 'Mux Expression'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MUX_EXPRESSION__USEFUL_MUX = 36;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Mux Branches Must Be Set' of 'Mux Expression'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MUX_EXPRESSION__MUX_BRANCHES_MUST_BE_SET = 37;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Let No Reserved Keywords' of 'Let Binding'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LET_BINDING__LET_NO_RESERVED_KEYWORDS = 38;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Let Name' of 'Let Binding'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LET_BINDING__UNIQUE_LET_NAME = 39;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Let Name Must Be Set' of 'Let Binding'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LET_BINDING__LET_NAME_MUST_BE_SET = 40;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Let Value Must Be Set' of 'Let Binding'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LET_BINDING__LET_VALUE_MUST_BE_SET = 41;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Must Explain Unsafe' of 'Unsafe Block'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int UNSAFE_BLOCK__MUST_EXPLAIN_UNSAFE = 42;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Annotation Must Have Content' of 'Annotation'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ANNOTATION__ANNOTATION_MUST_HAVE_CONTENT = 43;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Sub Circuit Cannot Contain Sub Circuits' of 'Sub Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SUB_CIRCUIT__SUB_CIRCUIT_CANNOT_CONTAIN_SUB_CIRCUITS = 44;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Sub Circuit Cannot Call Itself' of 'Sub Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SUB_CIRCUIT__SUB_CIRCUIT_CANNOT_CALL_ITSELF = 45;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'No Mutual Recursion' of 'Sub Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SUB_CIRCUIT__NO_MUTUAL_RECURSION = 46;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'No Indirect Recursion' of 'Sub Circuit'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SUB_CIRCUIT__NO_INDIRECT_RECURSION = 47;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Target Name Must Be Set' of 'Sub Circuit Call'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SUB_CIRCUIT_CALL__TARGET_NAME_MUST_BE_SET = 48;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 48;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MymetamodelValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return MymetamodelPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case MymetamodelPackage.SIGNAL:
				return validateSignal((Signal)value, diagnostics, context);
			case MymetamodelPackage.CIRCUIT:
				return validateCircuit((Circuit)value, diagnostics, context);
			case MymetamodelPackage.CONSTRAINT_BLOCK:
				return validateConstraintBlock((ConstraintBlock)value, diagnostics, context);
			case MymetamodelPackage.COMPARISON:
				return validateComparison((Comparison)value, diagnostics, context);
			case MymetamodelPackage.MUX_EXPRESSION:
				return validateMuxExpression((MuxExpression)value, diagnostics, context);
			case MymetamodelPackage.LET_BINDING:
				return validateLetBinding((LetBinding)value, diagnostics, context);
			case MymetamodelPackage.UNSAFE_BLOCK:
				return validateUnsafeBlock((UnsafeBlock)value, diagnostics, context);
			case MymetamodelPackage.ANNOTATION:
				return validateAnnotation((Annotation)value, diagnostics, context);
			case MymetamodelPackage.SUB_CIRCUIT:
				return validateSubCircuit((SubCircuit)value, diagnostics, context);
			case MymetamodelPackage.SUB_CIRCUIT_CALL:
				return validateSubCircuitCall((SubCircuitCall)value, diagnostics, context);
			case MymetamodelPackage.EVISIBILITY:
				return validateEVisibility((EVisibility)value, diagnostics, context);
			case MymetamodelPackage.EDIRECTION:
				return validateEDirection((EDirection)value, diagnostics, context);
			case MymetamodelPackage.ESIGNAL_TYPE:
				return validateESignalType((ESignalType)value, diagnostics, context);
			case MymetamodelPackage.ECOMPARISON_OPERATION:
				return validateEComparisonOperation((EComparisonOperation)value, diagnostics, context);
			case MymetamodelPackage.ECURVE:
				return validateECurve((ECurve)value, diagnostics, context);
			case MymetamodelPackage.EHASH_FUNCTION:
				return validateEHashFunction((EHashFunction)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(signal, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_SignalIsUsed(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_BitWidthOnlyForBitsOrUnsignedType(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_NoReservedKeywords(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_BitWidthRequiredForBits(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_NoNamespaceCollision(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_ArrayRequiresSizeAndElementType(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_ArraySizeOnlyForArrayType(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_IntermediateMustBePrivate(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_OutputMustBePublic(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_UndefinedDirectionIsPrivate(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_BitWidthMatchesUnsignedType(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_NameIsSet(signal, diagnostics, context);
		if (result || diagnostics != null) result &= validateSignal_ArrayElementTypeCannotBeArray(signal, diagnostics, context);
		return result;
	}

	/**
	 * Validates the SignalIsUsed constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_SignalIsUsed(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.SignalIsUsed(diagnostics, context);
	}

	/**
	 * Validates the BitWidthOnlyForBitsOrUnsignedType constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_BitWidthOnlyForBitsOrUnsignedType(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.BitWidthOnlyForBitsOrUnsignedType(diagnostics, context);
	}

	/**
	 * Validates the NoReservedKeywords constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_NoReservedKeywords(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.NoReservedKeywords(diagnostics, context);
	}

	/**
	 * Validates the BitWidthRequiredForBits constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_BitWidthRequiredForBits(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.BitWidthRequiredForBits(diagnostics, context);
	}

	/**
	 * Validates the NoNamespaceCollision constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_NoNamespaceCollision(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.NoNamespaceCollision(diagnostics, context);
	}

	/**
	 * Validates the ArrayRequiresSizeAndElementType constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_ArrayRequiresSizeAndElementType(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.ArrayRequiresSizeAndElementType(diagnostics, context);
	}

	/**
	 * Validates the ArraySizeOnlyForArrayType constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_ArraySizeOnlyForArrayType(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.ArraySizeOnlyForArrayType(diagnostics, context);
	}

	/**
	 * Validates the IntermediateMustBePrivate constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_IntermediateMustBePrivate(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.IntermediateMustBePrivate(diagnostics, context);
	}

	/**
	 * Validates the OutputMustBePublic constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_OutputMustBePublic(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.OutputMustBePublic(diagnostics, context);
	}

	/**
	 * Validates the UndefinedDirectionIsPrivate constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_UndefinedDirectionIsPrivate(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.UndefinedDirectionIsPrivate(diagnostics, context);
	}

	/**
	 * Validates the BitWidthMatchesUnsignedType constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_BitWidthMatchesUnsignedType(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.BitWidthMatchesUnsignedType(diagnostics, context);
	}

	/**
	 * Validates the NameIsSet constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_NameIsSet(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.NameIsSet(diagnostics, context);
	}

	/**
	 * Validates the ArrayElementTypeCannotBeArray constraint of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSignal_ArrayElementTypeCannotBeArray(Signal signal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return signal.ArrayElementTypeCannotBeArray(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(circuit, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_TargetSubCircuitMustExist(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_AtLeastOneCircuit(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_CircuitNameIsSet(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_UniqueSignalNames(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_NoSelfInclusion(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_Bls12381IncompatibleWithSHA256(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_HasConstraintBlock(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_ValidCircuitName(circuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_UniqueCircuitNames(circuit, diagnostics, context);
		return result;
	}

	/**
	 * Validates the TargetSubCircuitMustExist constraint of '<em>Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit_TargetSubCircuitMustExist(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return circuit.TargetSubCircuitMustExist(diagnostics, context);
	}

	/**
	 * Validates the ValidCircuitName constraint of '<em>Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit_ValidCircuitName(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return circuit.ValidCircuitName(diagnostics, context);
	}

	/**
	 * Validates the HasConstraintBlock constraint of '<em>Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit_HasConstraintBlock(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return circuit.HasConstraintBlock(diagnostics, context);
	}

	/**
	 * Validates the Bls12381IncompatibleWithSHA256 constraint of '<em>Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit_Bls12381IncompatibleWithSHA256(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return circuit.Bls12381IncompatibleWithSHA256(diagnostics, context);
	}

	/**
	 * Validates the UniqueSignalNames constraint of '<em>Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit_UniqueSignalNames(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return circuit.UniqueSignalNames(diagnostics, context);
	}

	/**
	 * Validates the NoSelfInclusion constraint of '<em>Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit_NoSelfInclusion(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return circuit.NoSelfInclusion(diagnostics, context);
	}

	/**
	 * Validates the CircuitNameIsSet constraint of '<em>Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit_CircuitNameIsSet(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return circuit.CircuitNameIsSet(diagnostics, context);
	}

	/**
	 * Validates the AtLeastOneCircuit constraint of '<em>Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit_AtLeastOneCircuit(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return circuit.AtLeastOneCircuit(diagnostics, context);
	}

	/**
	 * Validates the UniqueCircuitNames constraint of '<em>Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCircuit_UniqueCircuitNames(Circuit circuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return circuit.UniqueCircuitNames(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateConstraintBlock(ConstraintBlock constraintBlock, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(constraintBlock, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validateConstraintBlock_MaxOneUnsafeBlock(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validateConstraintBlock_MustHaveLogic(constraintBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validateConstraintBlock_UniqueLetBindingNames(constraintBlock, diagnostics, context);
		return result;
	}

	/**
	 * Validates the MaxOneUnsafeBlock constraint of '<em>Constraint Block</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateConstraintBlock_MaxOneUnsafeBlock(ConstraintBlock constraintBlock, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return constraintBlock.MaxOneUnsafeBlock(diagnostics, context);
	}

	/**
	 * Validates the MustHaveLogic constraint of '<em>Constraint Block</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateConstraintBlock_MustHaveLogic(ConstraintBlock constraintBlock, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return constraintBlock.MustHaveLogic(diagnostics, context);
	}

	/**
	 * Validates the UniqueLetBindingNames constraint of '<em>Constraint Block</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateConstraintBlock_UniqueLetBindingNames(ConstraintBlock constraintBlock, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return constraintBlock.UniqueLetBindingNames(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparison(Comparison comparison, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(comparison, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validateComparison_SameTypeComparison(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validateComparison_RhsMustBeValidSignalOrLiteral(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validateComparison_LhsMustBeSet(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validateComparison_LhsMustBeValidSignal(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validateComparison_NonEqualityRequiresTypedSignal(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validateComparison_RhsMustBeSet(comparison, diagnostics, context);
		if (result || diagnostics != null) result &= validateComparison_OperationMustBeSet(comparison, diagnostics, context);
		return result;
	}

	/**
	 * Validates the SameTypeComparison constraint of '<em>Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparison_SameTypeComparison(Comparison comparison, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparison.SameTypeComparison(diagnostics, context);
	}

	/**
	 * Validates the RhsMustBeValidSignalOrLiteral constraint of '<em>Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparison_RhsMustBeValidSignalOrLiteral(Comparison comparison, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparison.RhsMustBeValidSignalOrLiteral(diagnostics, context);
	}

	/**
	 * Validates the LhsMustBeSet constraint of '<em>Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparison_LhsMustBeSet(Comparison comparison, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparison.LhsMustBeSet(diagnostics, context);
	}

	/**
	 * Validates the LhsMustBeValidSignal constraint of '<em>Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparison_LhsMustBeValidSignal(Comparison comparison, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparison.LhsMustBeValidSignal(diagnostics, context);
	}

	/**
	 * Validates the NonEqualityRequiresTypedSignal constraint of '<em>Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparison_NonEqualityRequiresTypedSignal(Comparison comparison, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparison.NonEqualityRequiresTypedSignal(diagnostics, context);
	}

	/**
	 * Validates the RhsMustBeSet constraint of '<em>Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparison_RhsMustBeSet(Comparison comparison, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparison.RhsMustBeSet(diagnostics, context);
	}

	/**
	 * Validates the OperationMustBeSet constraint of '<em>Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparison_OperationMustBeSet(Comparison comparison, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparison.OperationMustBeSet(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMuxExpression(MuxExpression muxExpression, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(muxExpression, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validateMuxExpression_MuxBranchesMustBeSet(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validateMuxExpression_MuxBranchesAreValid(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validateMuxExpression_MuxConditionMustBeBool(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validateMuxExpression_MuxConditionMustBeSet(muxExpression, diagnostics, context);
		if (result || diagnostics != null) result &= validateMuxExpression_UsefulMux(muxExpression, diagnostics, context);
		return result;
	}

	/**
	 * Validates the MuxBranchesMustBeSet constraint of '<em>Mux Expression</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMuxExpression_MuxBranchesMustBeSet(MuxExpression muxExpression, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return muxExpression.MuxBranchesMustBeSet(diagnostics, context);
	}

	/**
	 * Validates the MuxBranchesAreValid constraint of '<em>Mux Expression</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMuxExpression_MuxBranchesAreValid(MuxExpression muxExpression, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return muxExpression.MuxBranchesAreValid(diagnostics, context);
	}

	/**
	 * Validates the MuxConditionMustBeBool constraint of '<em>Mux Expression</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMuxExpression_MuxConditionMustBeBool(MuxExpression muxExpression, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return muxExpression.MuxConditionMustBeBool(diagnostics, context);
	}

	/**
	 * Validates the MuxConditionMustBeSet constraint of '<em>Mux Expression</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMuxExpression_MuxConditionMustBeSet(MuxExpression muxExpression, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return muxExpression.MuxConditionMustBeSet(diagnostics, context);
	}

	/**
	 * Validates the UsefulMux constraint of '<em>Mux Expression</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMuxExpression_UsefulMux(MuxExpression muxExpression, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return muxExpression.UsefulMux(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLetBinding(LetBinding letBinding, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(letBinding, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validateLetBinding_LetValueMustBeSet(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validateLetBinding_LetNoReservedKeywords(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validateLetBinding_UniqueLetName(letBinding, diagnostics, context);
		if (result || diagnostics != null) result &= validateLetBinding_LetNameMustBeSet(letBinding, diagnostics, context);
		return result;
	}

	/**
	 * Validates the LetValueMustBeSet constraint of '<em>Let Binding</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLetBinding_LetValueMustBeSet(LetBinding letBinding, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return letBinding.LetValueMustBeSet(diagnostics, context);
	}

	/**
	 * Validates the LetNoReservedKeywords constraint of '<em>Let Binding</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLetBinding_LetNoReservedKeywords(LetBinding letBinding, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return letBinding.LetNoReservedKeywords(diagnostics, context);
	}

	/**
	 * Validates the UniqueLetName constraint of '<em>Let Binding</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLetBinding_UniqueLetName(LetBinding letBinding, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return letBinding.UniqueLetName(diagnostics, context);
	}

	/**
	 * Validates the LetNameMustBeSet constraint of '<em>Let Binding</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLetBinding_LetNameMustBeSet(LetBinding letBinding, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return letBinding.LetNameMustBeSet(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUnsafeBlock(UnsafeBlock unsafeBlock, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(unsafeBlock, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(unsafeBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(unsafeBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(unsafeBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(unsafeBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(unsafeBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(unsafeBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(unsafeBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(unsafeBlock, diagnostics, context);
		if (result || diagnostics != null) result &= validateUnsafeBlock_MustExplainUnsafe(unsafeBlock, diagnostics, context);
		return result;
	}

	/**
	 * Validates the MustExplainUnsafe constraint of '<em>Unsafe Block</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUnsafeBlock_MustExplainUnsafe(UnsafeBlock unsafeBlock, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return unsafeBlock.MustExplainUnsafe(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAnnotation(Annotation annotation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(annotation, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(annotation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(annotation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(annotation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(annotation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(annotation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(annotation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(annotation, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(annotation, diagnostics, context);
		if (result || diagnostics != null) result &= validateAnnotation_AnnotationMustHaveContent(annotation, diagnostics, context);
		return result;
	}

	/**
	 * Validates the AnnotationMustHaveContent constraint of '<em>Annotation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAnnotation_AnnotationMustHaveContent(Annotation annotation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return annotation.AnnotationMustHaveContent(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSubCircuit(SubCircuit subCircuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(subCircuit, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_TargetSubCircuitMustExist(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_AtLeastOneCircuit(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_CircuitNameIsSet(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_UniqueSignalNames(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_NoSelfInclusion(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_Bls12381IncompatibleWithSHA256(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_HasConstraintBlock(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_ValidCircuitName(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateCircuit_UniqueCircuitNames(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateSubCircuit_NoIndirectRecursion(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateSubCircuit_SubCircuitCannotContainSubCircuits(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateSubCircuit_SubCircuitCannotCallItself(subCircuit, diagnostics, context);
		if (result || diagnostics != null) result &= validateSubCircuit_NoMutualRecursion(subCircuit, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NoIndirectRecursion constraint of '<em>Sub Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSubCircuit_NoIndirectRecursion(SubCircuit subCircuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return subCircuit.NoIndirectRecursion(diagnostics, context);
	}

	/**
	 * Validates the SubCircuitCannotContainSubCircuits constraint of '<em>Sub Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSubCircuit_SubCircuitCannotContainSubCircuits(SubCircuit subCircuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return subCircuit.SubCircuitCannotContainSubCircuits(diagnostics, context);
	}

	/**
	 * Validates the SubCircuitCannotCallItself constraint of '<em>Sub Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSubCircuit_SubCircuitCannotCallItself(SubCircuit subCircuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return subCircuit.SubCircuitCannotCallItself(diagnostics, context);
	}

	/**
	 * Validates the NoMutualRecursion constraint of '<em>Sub Circuit</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSubCircuit_NoMutualRecursion(SubCircuit subCircuit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return subCircuit.NoMutualRecursion(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSubCircuitCall(SubCircuitCall subCircuitCall, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(subCircuitCall, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(subCircuitCall, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(subCircuitCall, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(subCircuitCall, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(subCircuitCall, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(subCircuitCall, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(subCircuitCall, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(subCircuitCall, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(subCircuitCall, diagnostics, context);
		if (result || diagnostics != null) result &= validateSubCircuitCall_TargetNameMustBeSet(subCircuitCall, diagnostics, context);
		return result;
	}

	/**
	 * Validates the TargetNameMustBeSet constraint of '<em>Sub Circuit Call</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSubCircuitCall_TargetNameMustBeSet(SubCircuitCall subCircuitCall, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return subCircuitCall.TargetNameMustBeSet(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEVisibility(EVisibility eVisibility, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEDirection(EDirection eDirection, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateESignalType(ESignalType eSignalType, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEComparisonOperation(EComparisonOperation eComparisonOperation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateECurve(ECurve eCurve, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEHashFunction(EHashFunction eHashFunction, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //MymetamodelValidator
