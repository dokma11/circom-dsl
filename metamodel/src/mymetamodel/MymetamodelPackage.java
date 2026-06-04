/**
 */
package mymetamodel;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see mymetamodel.MymetamodelFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface MymetamodelPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "mymetamodel";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "mymetamodel1";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "mymm";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	MymetamodelPackage eINSTANCE = mymetamodel.impl.MymetamodelPackageImpl.init();

	/**
	 * The meta object id for the '{@link mymetamodel.impl.SignalImpl <em>Signal</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.SignalImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getSignal()
	 * @generated
	 */
	int SIGNAL = 0;

	/**
	 * The feature id for the '<em><b>Visibility</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__VISIBILITY = 0;

	/**
	 * The feature id for the '<em><b>Direction</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__DIRECTION = 1;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__TYPE = 2;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__NAME = 3;

	/**
	 * The feature id for the '<em><b>Circuit</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__CIRCUIT = 4;

	/**
	 * The feature id for the '<em><b>Bit Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__BIT_WIDTH = 5;

	/**
	 * The feature id for the '<em><b>Array Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__ARRAY_SIZE = 6;

	/**
	 * The feature id for the '<em><b>Element Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__ELEMENT_TYPE = 7;

	/**
	 * The number of structural features of the '<em>Signal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_FEATURE_COUNT = 8;

	/**
	 * The operation id for the '<em>Bit Width Only For Bits Or Unsigned Type</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___BIT_WIDTH_ONLY_FOR_BITS_OR_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>No Reserved Keywords</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___NO_RESERVED_KEYWORDS__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Bit Width Required For Bits</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___BIT_WIDTH_REQUIRED_FOR_BITS__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>No Namespace Collision</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___NO_NAMESPACE_COLLISION__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The operation id for the '<em>Array Requires Size And Element Type</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___ARRAY_REQUIRES_SIZE_AND_ELEMENT_TYPE__DIAGNOSTICCHAIN_MAP = 4;

	/**
	 * The operation id for the '<em>Array Size Only For Array Type</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___ARRAY_SIZE_ONLY_FOR_ARRAY_TYPE__DIAGNOSTICCHAIN_MAP = 5;

	/**
	 * The operation id for the '<em>Intermediate Must Be Private</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___INTERMEDIATE_MUST_BE_PRIVATE__DIAGNOSTICCHAIN_MAP = 6;

	/**
	 * The operation id for the '<em>Output Must Be Public</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___OUTPUT_MUST_BE_PUBLIC__DIAGNOSTICCHAIN_MAP = 7;

	/**
	 * The operation id for the '<em>Undefined Direction Is Private</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___UNDEFINED_DIRECTION_IS_PRIVATE__DIAGNOSTICCHAIN_MAP = 8;

	/**
	 * The operation id for the '<em>Bit Width Matches Unsigned Type</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___BIT_WIDTH_MATCHES_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP = 9;

	/**
	 * The operation id for the '<em>Name Is Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___NAME_IS_SET__DIAGNOSTICCHAIN_MAP = 10;

	/**
	 * The operation id for the '<em>Array Element Type Cannot Be Array</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___ARRAY_ELEMENT_TYPE_CANNOT_BE_ARRAY__DIAGNOSTICCHAIN_MAP = 11;

	/**
	 * The operation id for the '<em>Signal Is Used</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL___SIGNAL_IS_USED__DIAGNOSTICCHAIN_MAP = 12;

	/**
	 * The number of operations of the '<em>Signal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_OPERATION_COUNT = 13;

	/**
	 * The meta object id for the '{@link mymetamodel.impl.CircuitImpl <em>Circuit</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.CircuitImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getCircuit()
	 * @generated
	 */
	int CIRCUIT = 1;

	/**
	 * The feature id for the '<em><b>Signals</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT__SIGNALS = 0;

	/**
	 * The feature id for the '<em><b>Constraint Block</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT__CONSTRAINT_BLOCK = 1;

	/**
	 * The feature id for the '<em><b>Annotations</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT__ANNOTATIONS = 2;

	/**
	 * The feature id for the '<em><b>Sub Circuits</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT__SUB_CIRCUITS = 3;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT__NAME = 4;

	/**
	 * The number of structural features of the '<em>Circuit</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT_FEATURE_COUNT = 5;

	/**
	 * The operation id for the '<em>At Least One Circuit</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT___AT_LEAST_ONE_CIRCUIT__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Circuit Name Is Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT___CIRCUIT_NAME_IS_SET__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Unique Signal Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT___UNIQUE_SIGNAL_NAMES__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>No Self Inclusion</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT___NO_SELF_INCLUSION__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The operation id for the '<em>Bls12381 Incompatible With SHA256</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT___BLS12381_INCOMPATIBLE_WITH_SHA256__DIAGNOSTICCHAIN_MAP = 4;

	/**
	 * The operation id for the '<em>Has Constraint Block</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT___HAS_CONSTRAINT_BLOCK__DIAGNOSTICCHAIN_MAP = 5;

	/**
	 * The operation id for the '<em>Valid Circuit Name</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT___VALID_CIRCUIT_NAME__DIAGNOSTICCHAIN_MAP = 6;

	/**
	 * The operation id for the '<em>Unique Circuit Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT___UNIQUE_CIRCUIT_NAMES__DIAGNOSTICCHAIN_MAP = 7;

	/**
	 * The operation id for the '<em>Target Sub Circuit Must Exist</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT___TARGET_SUB_CIRCUIT_MUST_EXIST__DIAGNOSTICCHAIN_MAP = 8;

	/**
	 * The number of operations of the '<em>Circuit</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CIRCUIT_OPERATION_COUNT = 9;

	/**
	 * The meta object id for the '{@link mymetamodel.impl.ConstraintBlockImpl <em>Constraint Block</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.ConstraintBlockImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getConstraintBlock()
	 * @generated
	 */
	int CONSTRAINT_BLOCK = 2;

	/**
	 * The feature id for the '<em><b>Circuit</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK__CIRCUIT = 0;

	/**
	 * The feature id for the '<em><b>Ordered</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK__ORDERED = 1;

	/**
	 * The feature id for the '<em><b>Comparisons</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK__COMPARISONS = 2;

	/**
	 * The feature id for the '<em><b>Mux Expressions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK__MUX_EXPRESSIONS = 3;

	/**
	 * The feature id for the '<em><b>Let Bindings</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK__LET_BINDINGS = 4;

	/**
	 * The feature id for the '<em><b>Unsafe Blocks</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK__UNSAFE_BLOCKS = 5;

	/**
	 * The feature id for the '<em><b>Sub Circuit Calls</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS = 6;

	/**
	 * The number of structural features of the '<em>Constraint Block</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK_FEATURE_COUNT = 7;

	/**
	 * The operation id for the '<em>Must Have Logic</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK___MUST_HAVE_LOGIC__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Unique Let Binding Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK___UNIQUE_LET_BINDING_NAMES__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Max One Unsafe Block</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK___MAX_ONE_UNSAFE_BLOCK__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Constraint Block</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTRAINT_BLOCK_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link mymetamodel.impl.ComparisonImpl <em>Comparison</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.ComparisonImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getComparison()
	 * @generated
	 */
	int COMPARISON = 3;

	/**
	 * The feature id for the '<em><b>Lhs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON__LHS = 0;

	/**
	 * The feature id for the '<em><b>Rhs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON__RHS = 1;

	/**
	 * The feature id for the '<em><b>Operation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON__OPERATION = 2;

	/**
	 * The feature id for the '<em><b>Constraint Block</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON__CONSTRAINT_BLOCK = 3;

	/**
	 * The number of structural features of the '<em>Comparison</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>Rhs Must Be Valid Signal Or Literal</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON___RHS_MUST_BE_VALID_SIGNAL_OR_LITERAL__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Lhs Must Be Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON___LHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Lhs Must Be Valid Signal</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON___LHS_MUST_BE_VALID_SIGNAL__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>Non Equality Requires Typed Signal</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON___NON_EQUALITY_REQUIRES_TYPED_SIGNAL__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The operation id for the '<em>Rhs Must Be Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON___RHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = 4;

	/**
	 * The operation id for the '<em>Operation Must Be Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON___OPERATION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = 5;

	/**
	 * The operation id for the '<em>Same Type Comparison</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON___SAME_TYPE_COMPARISON__DIAGNOSTICCHAIN_MAP = 6;

	/**
	 * The number of operations of the '<em>Comparison</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_OPERATION_COUNT = 7;

	/**
	 * The meta object id for the '{@link mymetamodel.impl.MuxExpressionImpl <em>Mux Expression</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.MuxExpressionImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getMuxExpression()
	 * @generated
	 */
	int MUX_EXPRESSION = 4;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION__CONDITION = 0;

	/**
	 * The feature id for the '<em><b>True Branch</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION__TRUE_BRANCH = 1;

	/**
	 * The feature id for the '<em><b>False Branch</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION__FALSE_BRANCH = 2;

	/**
	 * The feature id for the '<em><b>Constraint Block</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION__CONSTRAINT_BLOCK = 3;

	/**
	 * The number of structural features of the '<em>Mux Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>Mux Branches Are Valid</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION___MUX_BRANCHES_ARE_VALID__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Mux Condition Must Be Bool</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION___MUX_CONDITION_MUST_BE_BOOL__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Mux Condition Must Be Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION___MUX_CONDITION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>Useful Mux</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION___USEFUL_MUX__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The operation id for the '<em>Mux Branches Must Be Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION___MUX_BRANCHES_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = 4;

	/**
	 * The number of operations of the '<em>Mux Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MUX_EXPRESSION_OPERATION_COUNT = 5;

	/**
	 * The meta object id for the '{@link mymetamodel.impl.LetBindingImpl <em>Let Binding</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.LetBindingImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getLetBinding()
	 * @generated
	 */
	int LET_BINDING = 5;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LET_BINDING__NAME = 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LET_BINDING__VALUE = 1;

	/**
	 * The feature id for the '<em><b>Constraint Block</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LET_BINDING__CONSTRAINT_BLOCK = 2;

	/**
	 * The number of structural features of the '<em>Let Binding</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LET_BINDING_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Let No Reserved Keywords</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LET_BINDING___LET_NO_RESERVED_KEYWORDS__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Unique Let Name</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LET_BINDING___UNIQUE_LET_NAME__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Let Name Must Be Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LET_BINDING___LET_NAME_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>Let Value Must Be Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LET_BINDING___LET_VALUE_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The number of operations of the '<em>Let Binding</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LET_BINDING_OPERATION_COUNT = 4;

	/**
	 * The meta object id for the '{@link mymetamodel.impl.UnsafeBlockImpl <em>Unsafe Block</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.UnsafeBlockImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getUnsafeBlock()
	 * @generated
	 */
	int UNSAFE_BLOCK = 6;

	/**
	 * The feature id for the '<em><b>Reason</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNSAFE_BLOCK__REASON = 0;

	/**
	 * The feature id for the '<em><b>Constraint Block</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNSAFE_BLOCK__CONSTRAINT_BLOCK = 1;

	/**
	 * The number of structural features of the '<em>Unsafe Block</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNSAFE_BLOCK_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Must Explain Unsafe</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNSAFE_BLOCK___MUST_EXPLAIN_UNSAFE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Unsafe Block</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNSAFE_BLOCK_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link mymetamodel.impl.AnnotationImpl <em>Annotation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.AnnotationImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getAnnotation()
	 * @generated
	 */
	int ANNOTATION = 7;

	/**
	 * The feature id for the '<em><b>Circuit</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANNOTATION__CIRCUIT = 0;

	/**
	 * The feature id for the '<em><b>Curve</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANNOTATION__CURVE = 1;

	/**
	 * The feature id for the '<em><b>Hash Function</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANNOTATION__HASH_FUNCTION = 2;

	/**
	 * The number of structural features of the '<em>Annotation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANNOTATION_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Annotation Must Have Content</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANNOTATION___ANNOTATION_MUST_HAVE_CONTENT__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Annotation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANNOTATION_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link mymetamodel.impl.SubCircuitImpl <em>Sub Circuit</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.SubCircuitImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getSubCircuit()
	 * @generated
	 */
	int SUB_CIRCUIT = 8;

	/**
	 * The feature id for the '<em><b>Signals</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT__SIGNALS = CIRCUIT__SIGNALS;

	/**
	 * The feature id for the '<em><b>Constraint Block</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT__CONSTRAINT_BLOCK = CIRCUIT__CONSTRAINT_BLOCK;

	/**
	 * The feature id for the '<em><b>Annotations</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT__ANNOTATIONS = CIRCUIT__ANNOTATIONS;

	/**
	 * The feature id for the '<em><b>Sub Circuits</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT__SUB_CIRCUITS = CIRCUIT__SUB_CIRCUITS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT__NAME = CIRCUIT__NAME;

	/**
	 * The number of structural features of the '<em>Sub Circuit</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT_FEATURE_COUNT = CIRCUIT_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>At Least One Circuit</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___AT_LEAST_ONE_CIRCUIT__DIAGNOSTICCHAIN_MAP = CIRCUIT___AT_LEAST_ONE_CIRCUIT__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Circuit Name Is Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___CIRCUIT_NAME_IS_SET__DIAGNOSTICCHAIN_MAP = CIRCUIT___CIRCUIT_NAME_IS_SET__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Unique Signal Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___UNIQUE_SIGNAL_NAMES__DIAGNOSTICCHAIN_MAP = CIRCUIT___UNIQUE_SIGNAL_NAMES__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>No Self Inclusion</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___NO_SELF_INCLUSION__DIAGNOSTICCHAIN_MAP = CIRCUIT___NO_SELF_INCLUSION__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Bls12381 Incompatible With SHA256</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___BLS12381_INCOMPATIBLE_WITH_SHA256__DIAGNOSTICCHAIN_MAP = CIRCUIT___BLS12381_INCOMPATIBLE_WITH_SHA256__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Has Constraint Block</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___HAS_CONSTRAINT_BLOCK__DIAGNOSTICCHAIN_MAP = CIRCUIT___HAS_CONSTRAINT_BLOCK__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Valid Circuit Name</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___VALID_CIRCUIT_NAME__DIAGNOSTICCHAIN_MAP = CIRCUIT___VALID_CIRCUIT_NAME__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Unique Circuit Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___UNIQUE_CIRCUIT_NAMES__DIAGNOSTICCHAIN_MAP = CIRCUIT___UNIQUE_CIRCUIT_NAMES__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Target Sub Circuit Must Exist</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___TARGET_SUB_CIRCUIT_MUST_EXIST__DIAGNOSTICCHAIN_MAP = CIRCUIT___TARGET_SUB_CIRCUIT_MUST_EXIST__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Sub Circuit Cannot Contain Sub Circuits</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CONTAIN_SUB_CIRCUITS__DIAGNOSTICCHAIN_MAP = CIRCUIT_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Sub Circuit Cannot Call Itself</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CALL_ITSELF__DIAGNOSTICCHAIN_MAP = CIRCUIT_OPERATION_COUNT + 1;

	/**
	 * The operation id for the '<em>No Mutual Recursion</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___NO_MUTUAL_RECURSION__DIAGNOSTICCHAIN_MAP = CIRCUIT_OPERATION_COUNT + 2;

	/**
	 * The operation id for the '<em>No Indirect Recursion</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT___NO_INDIRECT_RECURSION__DIAGNOSTICCHAIN_MAP = CIRCUIT_OPERATION_COUNT + 3;

	/**
	 * The number of operations of the '<em>Sub Circuit</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT_OPERATION_COUNT = CIRCUIT_OPERATION_COUNT + 4;

	/**
	 * The meta object id for the '{@link mymetamodel.impl.SubCircuitCallImpl <em>Sub Circuit Call</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.impl.SubCircuitCallImpl
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getSubCircuitCall()
	 * @generated
	 */
	int SUB_CIRCUIT_CALL = 9;

	/**
	 * The feature id for the '<em><b>Target Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT_CALL__TARGET_NAME = 0;

	/**
	 * The feature id for the '<em><b>Constraint Block</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK = 1;

	/**
	 * The number of structural features of the '<em>Sub Circuit Call</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT_CALL_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Target Name Must Be Set</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT_CALL___TARGET_NAME_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Sub Circuit Call</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_CIRCUIT_CALL_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link mymetamodel.EVisibility <em>EVisibility</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.EVisibility
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getEVisibility()
	 * @generated
	 */
	int EVISIBILITY = 10;

	/**
	 * The meta object id for the '{@link mymetamodel.EDirection <em>EDirection</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.EDirection
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getEDirection()
	 * @generated
	 */
	int EDIRECTION = 11;

	/**
	 * The meta object id for the '{@link mymetamodel.ESignalType <em>ESignal Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.ESignalType
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getESignalType()
	 * @generated
	 */
	int ESIGNAL_TYPE = 12;

	/**
	 * The meta object id for the '{@link mymetamodel.EComparisonOperation <em>EComparison Operation</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.EComparisonOperation
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getEComparisonOperation()
	 * @generated
	 */
	int ECOMPARISON_OPERATION = 13;

	/**
	 * The meta object id for the '{@link mymetamodel.ECurve <em>ECurve</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.ECurve
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getECurve()
	 * @generated
	 */
	int ECURVE = 14;

	/**
	 * The meta object id for the '{@link mymetamodel.EHashFunction <em>EHash Function</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mymetamodel.EHashFunction
	 * @see mymetamodel.impl.MymetamodelPackageImpl#getEHashFunction()
	 * @generated
	 */
	int EHASH_FUNCTION = 15;


	/**
	 * Returns the meta object for class '{@link mymetamodel.Signal <em>Signal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Signal</em>'.
	 * @see mymetamodel.Signal
	 * @generated
	 */
	EClass getSignal();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Signal#getVisibility <em>Visibility</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Visibility</em>'.
	 * @see mymetamodel.Signal#getVisibility()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_Visibility();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Signal#getDirection <em>Direction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Direction</em>'.
	 * @see mymetamodel.Signal#getDirection()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_Direction();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Signal#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see mymetamodel.Signal#getType()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_Type();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Signal#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see mymetamodel.Signal#getName()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_Name();

	/**
	 * Returns the meta object for the container reference '{@link mymetamodel.Signal#getCircuit <em>Circuit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Circuit</em>'.
	 * @see mymetamodel.Signal#getCircuit()
	 * @see #getSignal()
	 * @generated
	 */
	EReference getSignal_Circuit();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Signal#getBitWidth <em>Bit Width</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Bit Width</em>'.
	 * @see mymetamodel.Signal#getBitWidth()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_BitWidth();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Signal#getArraySize <em>Array Size</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Array Size</em>'.
	 * @see mymetamodel.Signal#getArraySize()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_ArraySize();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Signal#getElementType <em>Element Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Element Type</em>'.
	 * @see mymetamodel.Signal#getElementType()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_ElementType();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#BitWidthOnlyForBitsOrUnsignedType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Bit Width Only For Bits Or Unsigned Type</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Bit Width Only For Bits Or Unsigned Type</em>' operation.
	 * @see mymetamodel.Signal#BitWidthOnlyForBitsOrUnsignedType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__BitWidthOnlyForBitsOrUnsignedType__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#NoReservedKeywords(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>No Reserved Keywords</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>No Reserved Keywords</em>' operation.
	 * @see mymetamodel.Signal#NoReservedKeywords(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__NoReservedKeywords__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#BitWidthRequiredForBits(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Bit Width Required For Bits</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Bit Width Required For Bits</em>' operation.
	 * @see mymetamodel.Signal#BitWidthRequiredForBits(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__BitWidthRequiredForBits__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#NoNamespaceCollision(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>No Namespace Collision</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>No Namespace Collision</em>' operation.
	 * @see mymetamodel.Signal#NoNamespaceCollision(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__NoNamespaceCollision__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#ArrayRequiresSizeAndElementType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Array Requires Size And Element Type</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Array Requires Size And Element Type</em>' operation.
	 * @see mymetamodel.Signal#ArrayRequiresSizeAndElementType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__ArrayRequiresSizeAndElementType__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#ArraySizeOnlyForArrayType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Array Size Only For Array Type</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Array Size Only For Array Type</em>' operation.
	 * @see mymetamodel.Signal#ArraySizeOnlyForArrayType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__ArraySizeOnlyForArrayType__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#IntermediateMustBePrivate(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Intermediate Must Be Private</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Intermediate Must Be Private</em>' operation.
	 * @see mymetamodel.Signal#IntermediateMustBePrivate(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__IntermediateMustBePrivate__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#OutputMustBePublic(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Output Must Be Public</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Output Must Be Public</em>' operation.
	 * @see mymetamodel.Signal#OutputMustBePublic(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__OutputMustBePublic__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#UndefinedDirectionIsPrivate(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Undefined Direction Is Private</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Undefined Direction Is Private</em>' operation.
	 * @see mymetamodel.Signal#UndefinedDirectionIsPrivate(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__UndefinedDirectionIsPrivate__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#BitWidthMatchesUnsignedType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Bit Width Matches Unsigned Type</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Bit Width Matches Unsigned Type</em>' operation.
	 * @see mymetamodel.Signal#BitWidthMatchesUnsignedType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__BitWidthMatchesUnsignedType__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#NameIsSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Is Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Is Set</em>' operation.
	 * @see mymetamodel.Signal#NameIsSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__NameIsSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#ArrayElementTypeCannotBeArray(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Array Element Type Cannot Be Array</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Array Element Type Cannot Be Array</em>' operation.
	 * @see mymetamodel.Signal#ArrayElementTypeCannotBeArray(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__ArrayElementTypeCannotBeArray__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Signal#SignalIsUsed(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Signal Is Used</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Signal Is Used</em>' operation.
	 * @see mymetamodel.Signal#SignalIsUsed(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSignal__SignalIsUsed__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mymetamodel.Circuit <em>Circuit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Circuit</em>'.
	 * @see mymetamodel.Circuit
	 * @generated
	 */
	EClass getCircuit();

	/**
	 * Returns the meta object for the containment reference list '{@link mymetamodel.Circuit#getSignals <em>Signals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Signals</em>'.
	 * @see mymetamodel.Circuit#getSignals()
	 * @see #getCircuit()
	 * @generated
	 */
	EReference getCircuit_Signals();

	/**
	 * Returns the meta object for the containment reference '{@link mymetamodel.Circuit#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Constraint Block</em>'.
	 * @see mymetamodel.Circuit#getConstraintBlock()
	 * @see #getCircuit()
	 * @generated
	 */
	EReference getCircuit_ConstraintBlock();

	/**
	 * Returns the meta object for the containment reference list '{@link mymetamodel.Circuit#getAnnotations <em>Annotations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Annotations</em>'.
	 * @see mymetamodel.Circuit#getAnnotations()
	 * @see #getCircuit()
	 * @generated
	 */
	EReference getCircuit_Annotations();

	/**
	 * Returns the meta object for the containment reference list '{@link mymetamodel.Circuit#getSubCircuits <em>Sub Circuits</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sub Circuits</em>'.
	 * @see mymetamodel.Circuit#getSubCircuits()
	 * @see #getCircuit()
	 * @generated
	 */
	EReference getCircuit_SubCircuits();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Circuit#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see mymetamodel.Circuit#getName()
	 * @see #getCircuit()
	 * @generated
	 */
	EAttribute getCircuit_Name();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Circuit#HasConstraintBlock(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Has Constraint Block</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Has Constraint Block</em>' operation.
	 * @see mymetamodel.Circuit#HasConstraintBlock(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCircuit__HasConstraintBlock__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Circuit#Bls12381IncompatibleWithSHA256(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Bls12381 Incompatible With SHA256</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Bls12381 Incompatible With SHA256</em>' operation.
	 * @see mymetamodel.Circuit#Bls12381IncompatibleWithSHA256(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCircuit__Bls12381IncompatibleWithSHA256__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Circuit#UniqueSignalNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Signal Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Signal Names</em>' operation.
	 * @see mymetamodel.Circuit#UniqueSignalNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCircuit__UniqueSignalNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Circuit#NoSelfInclusion(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>No Self Inclusion</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>No Self Inclusion</em>' operation.
	 * @see mymetamodel.Circuit#NoSelfInclusion(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCircuit__NoSelfInclusion__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Circuit#CircuitNameIsSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Circuit Name Is Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Circuit Name Is Set</em>' operation.
	 * @see mymetamodel.Circuit#CircuitNameIsSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCircuit__CircuitNameIsSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Circuit#AtLeastOneCircuit(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>At Least One Circuit</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>At Least One Circuit</em>' operation.
	 * @see mymetamodel.Circuit#AtLeastOneCircuit(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCircuit__AtLeastOneCircuit__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Circuit#UniqueCircuitNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Circuit Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Circuit Names</em>' operation.
	 * @see mymetamodel.Circuit#UniqueCircuitNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCircuit__UniqueCircuitNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Circuit#TargetSubCircuitMustExist(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Target Sub Circuit Must Exist</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Target Sub Circuit Must Exist</em>' operation.
	 * @see mymetamodel.Circuit#TargetSubCircuitMustExist(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCircuit__TargetSubCircuitMustExist__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Circuit#ValidCircuitName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Circuit Name</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Circuit Name</em>' operation.
	 * @see mymetamodel.Circuit#ValidCircuitName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCircuit__ValidCircuitName__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mymetamodel.ConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Constraint Block</em>'.
	 * @see mymetamodel.ConstraintBlock
	 * @generated
	 */
	EClass getConstraintBlock();

	/**
	 * Returns the meta object for the container reference '{@link mymetamodel.ConstraintBlock#getCircuit <em>Circuit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Circuit</em>'.
	 * @see mymetamodel.ConstraintBlock#getCircuit()
	 * @see #getConstraintBlock()
	 * @generated
	 */
	EReference getConstraintBlock_Circuit();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.ConstraintBlock#isOrdered <em>Ordered</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Ordered</em>'.
	 * @see mymetamodel.ConstraintBlock#isOrdered()
	 * @see #getConstraintBlock()
	 * @generated
	 */
	EAttribute getConstraintBlock_Ordered();

	/**
	 * Returns the meta object for the containment reference list '{@link mymetamodel.ConstraintBlock#getComparisons <em>Comparisons</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Comparisons</em>'.
	 * @see mymetamodel.ConstraintBlock#getComparisons()
	 * @see #getConstraintBlock()
	 * @generated
	 */
	EReference getConstraintBlock_Comparisons();

	/**
	 * Returns the meta object for the containment reference list '{@link mymetamodel.ConstraintBlock#getMuxExpressions <em>Mux Expressions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Mux Expressions</em>'.
	 * @see mymetamodel.ConstraintBlock#getMuxExpressions()
	 * @see #getConstraintBlock()
	 * @generated
	 */
	EReference getConstraintBlock_MuxExpressions();

	/**
	 * Returns the meta object for the containment reference list '{@link mymetamodel.ConstraintBlock#getLetBindings <em>Let Bindings</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Let Bindings</em>'.
	 * @see mymetamodel.ConstraintBlock#getLetBindings()
	 * @see #getConstraintBlock()
	 * @generated
	 */
	EReference getConstraintBlock_LetBindings();

	/**
	 * Returns the meta object for the containment reference list '{@link mymetamodel.ConstraintBlock#getUnsafeBlocks <em>Unsafe Blocks</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Unsafe Blocks</em>'.
	 * @see mymetamodel.ConstraintBlock#getUnsafeBlocks()
	 * @see #getConstraintBlock()
	 * @generated
	 */
	EReference getConstraintBlock_UnsafeBlocks();

	/**
	 * Returns the meta object for the containment reference list '{@link mymetamodel.ConstraintBlock#getSubCircuitCalls <em>Sub Circuit Calls</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sub Circuit Calls</em>'.
	 * @see mymetamodel.ConstraintBlock#getSubCircuitCalls()
	 * @see #getConstraintBlock()
	 * @generated
	 */
	EReference getConstraintBlock_SubCircuitCalls();

	/**
	 * Returns the meta object for the '{@link mymetamodel.ConstraintBlock#MustHaveLogic(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Must Have Logic</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Must Have Logic</em>' operation.
	 * @see mymetamodel.ConstraintBlock#MustHaveLogic(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getConstraintBlock__MustHaveLogic__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.ConstraintBlock#UniqueLetBindingNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Let Binding Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Let Binding Names</em>' operation.
	 * @see mymetamodel.ConstraintBlock#UniqueLetBindingNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getConstraintBlock__UniqueLetBindingNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.ConstraintBlock#MaxOneUnsafeBlock(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Max One Unsafe Block</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Max One Unsafe Block</em>' operation.
	 * @see mymetamodel.ConstraintBlock#MaxOneUnsafeBlock(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getConstraintBlock__MaxOneUnsafeBlock__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mymetamodel.Comparison <em>Comparison</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Comparison</em>'.
	 * @see mymetamodel.Comparison
	 * @generated
	 */
	EClass getComparison();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Comparison#getLhs <em>Lhs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Lhs</em>'.
	 * @see mymetamodel.Comparison#getLhs()
	 * @see #getComparison()
	 * @generated
	 */
	EAttribute getComparison_Lhs();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Comparison#getRhs <em>Rhs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Rhs</em>'.
	 * @see mymetamodel.Comparison#getRhs()
	 * @see #getComparison()
	 * @generated
	 */
	EAttribute getComparison_Rhs();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Comparison#getOperation <em>Operation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Operation</em>'.
	 * @see mymetamodel.Comparison#getOperation()
	 * @see #getComparison()
	 * @generated
	 */
	EAttribute getComparison_Operation();

	/**
	 * Returns the meta object for the container reference '{@link mymetamodel.Comparison#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Constraint Block</em>'.
	 * @see mymetamodel.Comparison#getConstraintBlock()
	 * @see #getComparison()
	 * @generated
	 */
	EReference getComparison_ConstraintBlock();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Comparison#RhsMustBeValidSignalOrLiteral(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Rhs Must Be Valid Signal Or Literal</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Rhs Must Be Valid Signal Or Literal</em>' operation.
	 * @see mymetamodel.Comparison#RhsMustBeValidSignalOrLiteral(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparison__RhsMustBeValidSignalOrLiteral__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Comparison#LhsMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Lhs Must Be Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Lhs Must Be Set</em>' operation.
	 * @see mymetamodel.Comparison#LhsMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparison__LhsMustBeSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Comparison#LhsMustBeValidSignal(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Lhs Must Be Valid Signal</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Lhs Must Be Valid Signal</em>' operation.
	 * @see mymetamodel.Comparison#LhsMustBeValidSignal(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparison__LhsMustBeValidSignal__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Comparison#NonEqualityRequiresTypedSignal(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Non Equality Requires Typed Signal</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Non Equality Requires Typed Signal</em>' operation.
	 * @see mymetamodel.Comparison#NonEqualityRequiresTypedSignal(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparison__NonEqualityRequiresTypedSignal__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Comparison#RhsMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Rhs Must Be Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Rhs Must Be Set</em>' operation.
	 * @see mymetamodel.Comparison#RhsMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparison__RhsMustBeSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Comparison#OperationMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Operation Must Be Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Operation Must Be Set</em>' operation.
	 * @see mymetamodel.Comparison#OperationMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparison__OperationMustBeSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Comparison#SameTypeComparison(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Same Type Comparison</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Same Type Comparison</em>' operation.
	 * @see mymetamodel.Comparison#SameTypeComparison(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparison__SameTypeComparison__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mymetamodel.MuxExpression <em>Mux Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mux Expression</em>'.
	 * @see mymetamodel.MuxExpression
	 * @generated
	 */
	EClass getMuxExpression();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.MuxExpression#getCondition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Condition</em>'.
	 * @see mymetamodel.MuxExpression#getCondition()
	 * @see #getMuxExpression()
	 * @generated
	 */
	EAttribute getMuxExpression_Condition();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.MuxExpression#getTrueBranch <em>True Branch</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>True Branch</em>'.
	 * @see mymetamodel.MuxExpression#getTrueBranch()
	 * @see #getMuxExpression()
	 * @generated
	 */
	EAttribute getMuxExpression_TrueBranch();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.MuxExpression#getFalseBranch <em>False Branch</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>False Branch</em>'.
	 * @see mymetamodel.MuxExpression#getFalseBranch()
	 * @see #getMuxExpression()
	 * @generated
	 */
	EAttribute getMuxExpression_FalseBranch();

	/**
	 * Returns the meta object for the container reference '{@link mymetamodel.MuxExpression#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Constraint Block</em>'.
	 * @see mymetamodel.MuxExpression#getConstraintBlock()
	 * @see #getMuxExpression()
	 * @generated
	 */
	EReference getMuxExpression_ConstraintBlock();

	/**
	 * Returns the meta object for the '{@link mymetamodel.MuxExpression#MuxBranchesAreValid(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Mux Branches Are Valid</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Mux Branches Are Valid</em>' operation.
	 * @see mymetamodel.MuxExpression#MuxBranchesAreValid(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMuxExpression__MuxBranchesAreValid__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.MuxExpression#MuxConditionMustBeBool(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Mux Condition Must Be Bool</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Mux Condition Must Be Bool</em>' operation.
	 * @see mymetamodel.MuxExpression#MuxConditionMustBeBool(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMuxExpression__MuxConditionMustBeBool__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.MuxExpression#MuxConditionMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Mux Condition Must Be Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Mux Condition Must Be Set</em>' operation.
	 * @see mymetamodel.MuxExpression#MuxConditionMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMuxExpression__MuxConditionMustBeSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.MuxExpression#UsefulMux(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Useful Mux</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Useful Mux</em>' operation.
	 * @see mymetamodel.MuxExpression#UsefulMux(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMuxExpression__UsefulMux__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.MuxExpression#MuxBranchesMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Mux Branches Must Be Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Mux Branches Must Be Set</em>' operation.
	 * @see mymetamodel.MuxExpression#MuxBranchesMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMuxExpression__MuxBranchesMustBeSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mymetamodel.LetBinding <em>Let Binding</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Let Binding</em>'.
	 * @see mymetamodel.LetBinding
	 * @generated
	 */
	EClass getLetBinding();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.LetBinding#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see mymetamodel.LetBinding#getName()
	 * @see #getLetBinding()
	 * @generated
	 */
	EAttribute getLetBinding_Name();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.LetBinding#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see mymetamodel.LetBinding#getValue()
	 * @see #getLetBinding()
	 * @generated
	 */
	EAttribute getLetBinding_Value();

	/**
	 * Returns the meta object for the container reference '{@link mymetamodel.LetBinding#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Constraint Block</em>'.
	 * @see mymetamodel.LetBinding#getConstraintBlock()
	 * @see #getLetBinding()
	 * @generated
	 */
	EReference getLetBinding_ConstraintBlock();

	/**
	 * Returns the meta object for the '{@link mymetamodel.LetBinding#LetNoReservedKeywords(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Let No Reserved Keywords</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Let No Reserved Keywords</em>' operation.
	 * @see mymetamodel.LetBinding#LetNoReservedKeywords(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getLetBinding__LetNoReservedKeywords__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.LetBinding#UniqueLetName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Let Name</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Let Name</em>' operation.
	 * @see mymetamodel.LetBinding#UniqueLetName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getLetBinding__UniqueLetName__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.LetBinding#LetNameMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Let Name Must Be Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Let Name Must Be Set</em>' operation.
	 * @see mymetamodel.LetBinding#LetNameMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getLetBinding__LetNameMustBeSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.LetBinding#LetValueMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Let Value Must Be Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Let Value Must Be Set</em>' operation.
	 * @see mymetamodel.LetBinding#LetValueMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getLetBinding__LetValueMustBeSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mymetamodel.UnsafeBlock <em>Unsafe Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Unsafe Block</em>'.
	 * @see mymetamodel.UnsafeBlock
	 * @generated
	 */
	EClass getUnsafeBlock();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.UnsafeBlock#getReason <em>Reason</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Reason</em>'.
	 * @see mymetamodel.UnsafeBlock#getReason()
	 * @see #getUnsafeBlock()
	 * @generated
	 */
	EAttribute getUnsafeBlock_Reason();

	/**
	 * Returns the meta object for the container reference '{@link mymetamodel.UnsafeBlock#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Constraint Block</em>'.
	 * @see mymetamodel.UnsafeBlock#getConstraintBlock()
	 * @see #getUnsafeBlock()
	 * @generated
	 */
	EReference getUnsafeBlock_ConstraintBlock();

	/**
	 * Returns the meta object for the '{@link mymetamodel.UnsafeBlock#MustExplainUnsafe(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Must Explain Unsafe</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Must Explain Unsafe</em>' operation.
	 * @see mymetamodel.UnsafeBlock#MustExplainUnsafe(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getUnsafeBlock__MustExplainUnsafe__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mymetamodel.Annotation <em>Annotation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Annotation</em>'.
	 * @see mymetamodel.Annotation
	 * @generated
	 */
	EClass getAnnotation();

	/**
	 * Returns the meta object for the container reference '{@link mymetamodel.Annotation#getCircuit <em>Circuit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Circuit</em>'.
	 * @see mymetamodel.Annotation#getCircuit()
	 * @see #getAnnotation()
	 * @generated
	 */
	EReference getAnnotation_Circuit();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Annotation#getCurve <em>Curve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Curve</em>'.
	 * @see mymetamodel.Annotation#getCurve()
	 * @see #getAnnotation()
	 * @generated
	 */
	EAttribute getAnnotation_Curve();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.Annotation#getHashFunction <em>Hash Function</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Hash Function</em>'.
	 * @see mymetamodel.Annotation#getHashFunction()
	 * @see #getAnnotation()
	 * @generated
	 */
	EAttribute getAnnotation_HashFunction();

	/**
	 * Returns the meta object for the '{@link mymetamodel.Annotation#AnnotationMustHaveContent(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Annotation Must Have Content</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Annotation Must Have Content</em>' operation.
	 * @see mymetamodel.Annotation#AnnotationMustHaveContent(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getAnnotation__AnnotationMustHaveContent__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mymetamodel.SubCircuit <em>Sub Circuit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Sub Circuit</em>'.
	 * @see mymetamodel.SubCircuit
	 * @generated
	 */
	EClass getSubCircuit();

	/**
	 * Returns the meta object for the '{@link mymetamodel.SubCircuit#SubCircuitCannotContainSubCircuits(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Sub Circuit Cannot Contain Sub Circuits</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Sub Circuit Cannot Contain Sub Circuits</em>' operation.
	 * @see mymetamodel.SubCircuit#SubCircuitCannotContainSubCircuits(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSubCircuit__SubCircuitCannotContainSubCircuits__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.SubCircuit#SubCircuitCannotCallItself(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Sub Circuit Cannot Call Itself</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Sub Circuit Cannot Call Itself</em>' operation.
	 * @see mymetamodel.SubCircuit#SubCircuitCannotCallItself(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSubCircuit__SubCircuitCannotCallItself__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.SubCircuit#NoMutualRecursion(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>No Mutual Recursion</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>No Mutual Recursion</em>' operation.
	 * @see mymetamodel.SubCircuit#NoMutualRecursion(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSubCircuit__NoMutualRecursion__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mymetamodel.SubCircuit#NoIndirectRecursion(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>No Indirect Recursion</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>No Indirect Recursion</em>' operation.
	 * @see mymetamodel.SubCircuit#NoIndirectRecursion(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSubCircuit__NoIndirectRecursion__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mymetamodel.SubCircuitCall <em>Sub Circuit Call</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Sub Circuit Call</em>'.
	 * @see mymetamodel.SubCircuitCall
	 * @generated
	 */
	EClass getSubCircuitCall();

	/**
	 * Returns the meta object for the attribute '{@link mymetamodel.SubCircuitCall#getTargetName <em>Target Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Target Name</em>'.
	 * @see mymetamodel.SubCircuitCall#getTargetName()
	 * @see #getSubCircuitCall()
	 * @generated
	 */
	EAttribute getSubCircuitCall_TargetName();

	/**
	 * Returns the meta object for the container reference '{@link mymetamodel.SubCircuitCall#getConstraintBlock <em>Constraint Block</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Constraint Block</em>'.
	 * @see mymetamodel.SubCircuitCall#getConstraintBlock()
	 * @see #getSubCircuitCall()
	 * @generated
	 */
	EReference getSubCircuitCall_ConstraintBlock();

	/**
	 * Returns the meta object for the '{@link mymetamodel.SubCircuitCall#TargetNameMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Target Name Must Be Set</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Target Name Must Be Set</em>' operation.
	 * @see mymetamodel.SubCircuitCall#TargetNameMustBeSet(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSubCircuitCall__TargetNameMustBeSet__DiagnosticChain_Map();

	/**
	 * Returns the meta object for enum '{@link mymetamodel.EVisibility <em>EVisibility</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>EVisibility</em>'.
	 * @see mymetamodel.EVisibility
	 * @generated
	 */
	EEnum getEVisibility();

	/**
	 * Returns the meta object for enum '{@link mymetamodel.EDirection <em>EDirection</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>EDirection</em>'.
	 * @see mymetamodel.EDirection
	 * @generated
	 */
	EEnum getEDirection();

	/**
	 * Returns the meta object for enum '{@link mymetamodel.ESignalType <em>ESignal Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>ESignal Type</em>'.
	 * @see mymetamodel.ESignalType
	 * @generated
	 */
	EEnum getESignalType();

	/**
	 * Returns the meta object for enum '{@link mymetamodel.EComparisonOperation <em>EComparison Operation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>EComparison Operation</em>'.
	 * @see mymetamodel.EComparisonOperation
	 * @generated
	 */
	EEnum getEComparisonOperation();

	/**
	 * Returns the meta object for enum '{@link mymetamodel.ECurve <em>ECurve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>ECurve</em>'.
	 * @see mymetamodel.ECurve
	 * @generated
	 */
	EEnum getECurve();

	/**
	 * Returns the meta object for enum '{@link mymetamodel.EHashFunction <em>EHash Function</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>EHash Function</em>'.
	 * @see mymetamodel.EHashFunction
	 * @generated
	 */
	EEnum getEHashFunction();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	MymetamodelFactory getMymetamodelFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link mymetamodel.impl.SignalImpl <em>Signal</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.SignalImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getSignal()
		 * @generated
		 */
		EClass SIGNAL = eINSTANCE.getSignal();

		/**
		 * The meta object literal for the '<em><b>Visibility</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__VISIBILITY = eINSTANCE.getSignal_Visibility();

		/**
		 * The meta object literal for the '<em><b>Direction</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__DIRECTION = eINSTANCE.getSignal_Direction();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__TYPE = eINSTANCE.getSignal_Type();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__NAME = eINSTANCE.getSignal_Name();

		/**
		 * The meta object literal for the '<em><b>Circuit</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL__CIRCUIT = eINSTANCE.getSignal_Circuit();

		/**
		 * The meta object literal for the '<em><b>Bit Width</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__BIT_WIDTH = eINSTANCE.getSignal_BitWidth();

		/**
		 * The meta object literal for the '<em><b>Array Size</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__ARRAY_SIZE = eINSTANCE.getSignal_ArraySize();

		/**
		 * The meta object literal for the '<em><b>Element Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__ELEMENT_TYPE = eINSTANCE.getSignal_ElementType();

		/**
		 * The meta object literal for the '<em><b>Bit Width Only For Bits Or Unsigned Type</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___BIT_WIDTH_ONLY_FOR_BITS_OR_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__BitWidthOnlyForBitsOrUnsignedType__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>No Reserved Keywords</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___NO_RESERVED_KEYWORDS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__NoReservedKeywords__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Bit Width Required For Bits</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___BIT_WIDTH_REQUIRED_FOR_BITS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__BitWidthRequiredForBits__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>No Namespace Collision</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___NO_NAMESPACE_COLLISION__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__NoNamespaceCollision__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Array Requires Size And Element Type</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___ARRAY_REQUIRES_SIZE_AND_ELEMENT_TYPE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__ArrayRequiresSizeAndElementType__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Array Size Only For Array Type</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___ARRAY_SIZE_ONLY_FOR_ARRAY_TYPE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__ArraySizeOnlyForArrayType__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Intermediate Must Be Private</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___INTERMEDIATE_MUST_BE_PRIVATE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__IntermediateMustBePrivate__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Output Must Be Public</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___OUTPUT_MUST_BE_PUBLIC__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__OutputMustBePublic__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Undefined Direction Is Private</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___UNDEFINED_DIRECTION_IS_PRIVATE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__UndefinedDirectionIsPrivate__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Bit Width Matches Unsigned Type</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___BIT_WIDTH_MATCHES_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__BitWidthMatchesUnsignedType__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Is Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___NAME_IS_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__NameIsSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Array Element Type Cannot Be Array</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___ARRAY_ELEMENT_TYPE_CANNOT_BE_ARRAY__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__ArrayElementTypeCannotBeArray__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Signal Is Used</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIGNAL___SIGNAL_IS_USED__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSignal__SignalIsUsed__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.impl.CircuitImpl <em>Circuit</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.CircuitImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getCircuit()
		 * @generated
		 */
		EClass CIRCUIT = eINSTANCE.getCircuit();

		/**
		 * The meta object literal for the '<em><b>Signals</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CIRCUIT__SIGNALS = eINSTANCE.getCircuit_Signals();

		/**
		 * The meta object literal for the '<em><b>Constraint Block</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CIRCUIT__CONSTRAINT_BLOCK = eINSTANCE.getCircuit_ConstraintBlock();

		/**
		 * The meta object literal for the '<em><b>Annotations</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CIRCUIT__ANNOTATIONS = eINSTANCE.getCircuit_Annotations();

		/**
		 * The meta object literal for the '<em><b>Sub Circuits</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CIRCUIT__SUB_CIRCUITS = eINSTANCE.getCircuit_SubCircuits();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CIRCUIT__NAME = eINSTANCE.getCircuit_Name();

		/**
		 * The meta object literal for the '<em><b>Has Constraint Block</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CIRCUIT___HAS_CONSTRAINT_BLOCK__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCircuit__HasConstraintBlock__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Bls12381 Incompatible With SHA256</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CIRCUIT___BLS12381_INCOMPATIBLE_WITH_SHA256__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCircuit__Bls12381IncompatibleWithSHA256__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Signal Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CIRCUIT___UNIQUE_SIGNAL_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCircuit__UniqueSignalNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>No Self Inclusion</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CIRCUIT___NO_SELF_INCLUSION__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCircuit__NoSelfInclusion__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Circuit Name Is Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CIRCUIT___CIRCUIT_NAME_IS_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCircuit__CircuitNameIsSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>At Least One Circuit</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CIRCUIT___AT_LEAST_ONE_CIRCUIT__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCircuit__AtLeastOneCircuit__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Circuit Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CIRCUIT___UNIQUE_CIRCUIT_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCircuit__UniqueCircuitNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Target Sub Circuit Must Exist</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CIRCUIT___TARGET_SUB_CIRCUIT_MUST_EXIST__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCircuit__TargetSubCircuitMustExist__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Valid Circuit Name</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CIRCUIT___VALID_CIRCUIT_NAME__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCircuit__ValidCircuitName__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.impl.ConstraintBlockImpl <em>Constraint Block</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.ConstraintBlockImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getConstraintBlock()
		 * @generated
		 */
		EClass CONSTRAINT_BLOCK = eINSTANCE.getConstraintBlock();

		/**
		 * The meta object literal for the '<em><b>Circuit</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONSTRAINT_BLOCK__CIRCUIT = eINSTANCE.getConstraintBlock_Circuit();

		/**
		 * The meta object literal for the '<em><b>Ordered</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONSTRAINT_BLOCK__ORDERED = eINSTANCE.getConstraintBlock_Ordered();

		/**
		 * The meta object literal for the '<em><b>Comparisons</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONSTRAINT_BLOCK__COMPARISONS = eINSTANCE.getConstraintBlock_Comparisons();

		/**
		 * The meta object literal for the '<em><b>Mux Expressions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONSTRAINT_BLOCK__MUX_EXPRESSIONS = eINSTANCE.getConstraintBlock_MuxExpressions();

		/**
		 * The meta object literal for the '<em><b>Let Bindings</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONSTRAINT_BLOCK__LET_BINDINGS = eINSTANCE.getConstraintBlock_LetBindings();

		/**
		 * The meta object literal for the '<em><b>Unsafe Blocks</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONSTRAINT_BLOCK__UNSAFE_BLOCKS = eINSTANCE.getConstraintBlock_UnsafeBlocks();

		/**
		 * The meta object literal for the '<em><b>Sub Circuit Calls</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS = eINSTANCE.getConstraintBlock_SubCircuitCalls();

		/**
		 * The meta object literal for the '<em><b>Must Have Logic</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CONSTRAINT_BLOCK___MUST_HAVE_LOGIC__DIAGNOSTICCHAIN_MAP = eINSTANCE.getConstraintBlock__MustHaveLogic__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Let Binding Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CONSTRAINT_BLOCK___UNIQUE_LET_BINDING_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getConstraintBlock__UniqueLetBindingNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Max One Unsafe Block</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CONSTRAINT_BLOCK___MAX_ONE_UNSAFE_BLOCK__DIAGNOSTICCHAIN_MAP = eINSTANCE.getConstraintBlock__MaxOneUnsafeBlock__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.impl.ComparisonImpl <em>Comparison</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.ComparisonImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getComparison()
		 * @generated
		 */
		EClass COMPARISON = eINSTANCE.getComparison();

		/**
		 * The meta object literal for the '<em><b>Lhs</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPARISON__LHS = eINSTANCE.getComparison_Lhs();

		/**
		 * The meta object literal for the '<em><b>Rhs</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPARISON__RHS = eINSTANCE.getComparison_Rhs();

		/**
		 * The meta object literal for the '<em><b>Operation</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPARISON__OPERATION = eINSTANCE.getComparison_Operation();

		/**
		 * The meta object literal for the '<em><b>Constraint Block</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPARISON__CONSTRAINT_BLOCK = eINSTANCE.getComparison_ConstraintBlock();

		/**
		 * The meta object literal for the '<em><b>Rhs Must Be Valid Signal Or Literal</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON___RHS_MUST_BE_VALID_SIGNAL_OR_LITERAL__DIAGNOSTICCHAIN_MAP = eINSTANCE.getComparison__RhsMustBeValidSignalOrLiteral__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Lhs Must Be Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON___LHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getComparison__LhsMustBeSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Lhs Must Be Valid Signal</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON___LHS_MUST_BE_VALID_SIGNAL__DIAGNOSTICCHAIN_MAP = eINSTANCE.getComparison__LhsMustBeValidSignal__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Non Equality Requires Typed Signal</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON___NON_EQUALITY_REQUIRES_TYPED_SIGNAL__DIAGNOSTICCHAIN_MAP = eINSTANCE.getComparison__NonEqualityRequiresTypedSignal__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Rhs Must Be Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON___RHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getComparison__RhsMustBeSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Operation Must Be Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON___OPERATION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getComparison__OperationMustBeSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Same Type Comparison</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON___SAME_TYPE_COMPARISON__DIAGNOSTICCHAIN_MAP = eINSTANCE.getComparison__SameTypeComparison__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.impl.MuxExpressionImpl <em>Mux Expression</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.MuxExpressionImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getMuxExpression()
		 * @generated
		 */
		EClass MUX_EXPRESSION = eINSTANCE.getMuxExpression();

		/**
		 * The meta object literal for the '<em><b>Condition</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MUX_EXPRESSION__CONDITION = eINSTANCE.getMuxExpression_Condition();

		/**
		 * The meta object literal for the '<em><b>True Branch</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MUX_EXPRESSION__TRUE_BRANCH = eINSTANCE.getMuxExpression_TrueBranch();

		/**
		 * The meta object literal for the '<em><b>False Branch</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MUX_EXPRESSION__FALSE_BRANCH = eINSTANCE.getMuxExpression_FalseBranch();

		/**
		 * The meta object literal for the '<em><b>Constraint Block</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MUX_EXPRESSION__CONSTRAINT_BLOCK = eINSTANCE.getMuxExpression_ConstraintBlock();

		/**
		 * The meta object literal for the '<em><b>Mux Branches Are Valid</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MUX_EXPRESSION___MUX_BRANCHES_ARE_VALID__DIAGNOSTICCHAIN_MAP = eINSTANCE.getMuxExpression__MuxBranchesAreValid__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Mux Condition Must Be Bool</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MUX_EXPRESSION___MUX_CONDITION_MUST_BE_BOOL__DIAGNOSTICCHAIN_MAP = eINSTANCE.getMuxExpression__MuxConditionMustBeBool__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Mux Condition Must Be Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MUX_EXPRESSION___MUX_CONDITION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getMuxExpression__MuxConditionMustBeSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Useful Mux</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MUX_EXPRESSION___USEFUL_MUX__DIAGNOSTICCHAIN_MAP = eINSTANCE.getMuxExpression__UsefulMux__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Mux Branches Must Be Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MUX_EXPRESSION___MUX_BRANCHES_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getMuxExpression__MuxBranchesMustBeSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.impl.LetBindingImpl <em>Let Binding</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.LetBindingImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getLetBinding()
		 * @generated
		 */
		EClass LET_BINDING = eINSTANCE.getLetBinding();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LET_BINDING__NAME = eINSTANCE.getLetBinding_Name();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LET_BINDING__VALUE = eINSTANCE.getLetBinding_Value();

		/**
		 * The meta object literal for the '<em><b>Constraint Block</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LET_BINDING__CONSTRAINT_BLOCK = eINSTANCE.getLetBinding_ConstraintBlock();

		/**
		 * The meta object literal for the '<em><b>Let No Reserved Keywords</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LET_BINDING___LET_NO_RESERVED_KEYWORDS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getLetBinding__LetNoReservedKeywords__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Let Name</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LET_BINDING___UNIQUE_LET_NAME__DIAGNOSTICCHAIN_MAP = eINSTANCE.getLetBinding__UniqueLetName__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Let Name Must Be Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LET_BINDING___LET_NAME_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getLetBinding__LetNameMustBeSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Let Value Must Be Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LET_BINDING___LET_VALUE_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getLetBinding__LetValueMustBeSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.impl.UnsafeBlockImpl <em>Unsafe Block</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.UnsafeBlockImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getUnsafeBlock()
		 * @generated
		 */
		EClass UNSAFE_BLOCK = eINSTANCE.getUnsafeBlock();

		/**
		 * The meta object literal for the '<em><b>Reason</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute UNSAFE_BLOCK__REASON = eINSTANCE.getUnsafeBlock_Reason();

		/**
		 * The meta object literal for the '<em><b>Constraint Block</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference UNSAFE_BLOCK__CONSTRAINT_BLOCK = eINSTANCE.getUnsafeBlock_ConstraintBlock();

		/**
		 * The meta object literal for the '<em><b>Must Explain Unsafe</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation UNSAFE_BLOCK___MUST_EXPLAIN_UNSAFE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getUnsafeBlock__MustExplainUnsafe__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.impl.AnnotationImpl <em>Annotation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.AnnotationImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getAnnotation()
		 * @generated
		 */
		EClass ANNOTATION = eINSTANCE.getAnnotation();

		/**
		 * The meta object literal for the '<em><b>Circuit</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ANNOTATION__CIRCUIT = eINSTANCE.getAnnotation_Circuit();

		/**
		 * The meta object literal for the '<em><b>Curve</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ANNOTATION__CURVE = eINSTANCE.getAnnotation_Curve();

		/**
		 * The meta object literal for the '<em><b>Hash Function</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ANNOTATION__HASH_FUNCTION = eINSTANCE.getAnnotation_HashFunction();

		/**
		 * The meta object literal for the '<em><b>Annotation Must Have Content</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ANNOTATION___ANNOTATION_MUST_HAVE_CONTENT__DIAGNOSTICCHAIN_MAP = eINSTANCE.getAnnotation__AnnotationMustHaveContent__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.impl.SubCircuitImpl <em>Sub Circuit</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.SubCircuitImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getSubCircuit()
		 * @generated
		 */
		EClass SUB_CIRCUIT = eINSTANCE.getSubCircuit();

		/**
		 * The meta object literal for the '<em><b>Sub Circuit Cannot Contain Sub Circuits</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CONTAIN_SUB_CIRCUITS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSubCircuit__SubCircuitCannotContainSubCircuits__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Sub Circuit Cannot Call Itself</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CALL_ITSELF__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSubCircuit__SubCircuitCannotCallItself__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>No Mutual Recursion</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SUB_CIRCUIT___NO_MUTUAL_RECURSION__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSubCircuit__NoMutualRecursion__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>No Indirect Recursion</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SUB_CIRCUIT___NO_INDIRECT_RECURSION__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSubCircuit__NoIndirectRecursion__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.impl.SubCircuitCallImpl <em>Sub Circuit Call</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.impl.SubCircuitCallImpl
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getSubCircuitCall()
		 * @generated
		 */
		EClass SUB_CIRCUIT_CALL = eINSTANCE.getSubCircuitCall();

		/**
		 * The meta object literal for the '<em><b>Target Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SUB_CIRCUIT_CALL__TARGET_NAME = eINSTANCE.getSubCircuitCall_TargetName();

		/**
		 * The meta object literal for the '<em><b>Constraint Block</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK = eINSTANCE.getSubCircuitCall_ConstraintBlock();

		/**
		 * The meta object literal for the '<em><b>Target Name Must Be Set</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SUB_CIRCUIT_CALL___TARGET_NAME_MUST_BE_SET__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSubCircuitCall__TargetNameMustBeSet__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mymetamodel.EVisibility <em>EVisibility</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.EVisibility
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getEVisibility()
		 * @generated
		 */
		EEnum EVISIBILITY = eINSTANCE.getEVisibility();

		/**
		 * The meta object literal for the '{@link mymetamodel.EDirection <em>EDirection</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.EDirection
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getEDirection()
		 * @generated
		 */
		EEnum EDIRECTION = eINSTANCE.getEDirection();

		/**
		 * The meta object literal for the '{@link mymetamodel.ESignalType <em>ESignal Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.ESignalType
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getESignalType()
		 * @generated
		 */
		EEnum ESIGNAL_TYPE = eINSTANCE.getESignalType();

		/**
		 * The meta object literal for the '{@link mymetamodel.EComparisonOperation <em>EComparison Operation</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.EComparisonOperation
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getEComparisonOperation()
		 * @generated
		 */
		EEnum ECOMPARISON_OPERATION = eINSTANCE.getEComparisonOperation();

		/**
		 * The meta object literal for the '{@link mymetamodel.ECurve <em>ECurve</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.ECurve
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getECurve()
		 * @generated
		 */
		EEnum ECURVE = eINSTANCE.getECurve();

		/**
		 * The meta object literal for the '{@link mymetamodel.EHashFunction <em>EHash Function</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mymetamodel.EHashFunction
		 * @see mymetamodel.impl.MymetamodelPackageImpl#getEHashFunction()
		 * @generated
		 */
		EEnum EHASH_FUNCTION = eINSTANCE.getEHashFunction();

	}

} //MymetamodelPackage
