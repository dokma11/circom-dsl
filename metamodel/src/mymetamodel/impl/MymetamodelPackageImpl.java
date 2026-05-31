/**
 */
package mymetamodel.impl;

import mymetamodel.Annotation;
import mymetamodel.Circuit;
import mymetamodel.Comparison;
import mymetamodel.ConstraintBlock;
import mymetamodel.EComparisonOperation;
import mymetamodel.ECurve;
import mymetamodel.EDirection;
import mymetamodel.EHashFunction;
import mymetamodel.ESignalType;
import mymetamodel.EVisibility;
import mymetamodel.LetBinding;
import mymetamodel.MuxExpression;
import mymetamodel.MymetamodelFactory;
import mymetamodel.MymetamodelPackage;
import mymetamodel.Signal;
import mymetamodel.SubCircuit;
import mymetamodel.SubCircuitCall;
import mymetamodel.UnsafeBlock;

import mymetamodel.util.MymetamodelValidator;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class MymetamodelPackageImpl extends EPackageImpl implements MymetamodelPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass signalEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass circuitEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass constraintBlockEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass comparisonEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass muxExpressionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass letBindingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass unsafeBlockEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass annotationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass subCircuitEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass subCircuitCallEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum eVisibilityEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum eDirectionEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum eSignalTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum eComparisonOperationEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum eCurveEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum eHashFunctionEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see mymetamodel.MymetamodelPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private MymetamodelPackageImpl() {
		super(eNS_URI, MymetamodelFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link MymetamodelPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static MymetamodelPackage init() {
		if (isInited) return (MymetamodelPackage)EPackage.Registry.INSTANCE.getEPackage(MymetamodelPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredMymetamodelPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		MymetamodelPackageImpl theMymetamodelPackage = registeredMymetamodelPackage instanceof MymetamodelPackageImpl ? (MymetamodelPackageImpl)registeredMymetamodelPackage : new MymetamodelPackageImpl();

		isInited = true;

		// Create package meta-data objects
		theMymetamodelPackage.createPackageContents();

		// Initialize created meta-data
		theMymetamodelPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put
			(theMymetamodelPackage,
			 new EValidator.Descriptor() {
				 @Override
				 public EValidator getEValidator() {
					 return MymetamodelValidator.INSTANCE;
				 }
			 });

		// Mark meta-data to indicate it can't be changed
		theMymetamodelPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(MymetamodelPackage.eNS_URI, theMymetamodelPackage);
		return theMymetamodelPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSignal() {
		return signalEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSignal_Visibility() {
		return (EAttribute)signalEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSignal_Direction() {
		return (EAttribute)signalEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSignal_Type() {
		return (EAttribute)signalEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSignal_Name() {
		return (EAttribute)signalEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSignal_Circuit() {
		return (EReference)signalEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSignal_BitWidth() {
		return (EAttribute)signalEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSignal_ArraySize() {
		return (EAttribute)signalEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSignal_ElementType() {
		return (EAttribute)signalEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__BitWidthOnlyForBitsOrUnsignedType__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__NoReservedKeywords__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__BitWidthRequiredForBits__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__NoNamespaceCollision__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__ArrayRequiresSizeAndElementType__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__ArraySizeOnlyForArrayType__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__IntermediateMustBePrivate__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__OutputMustBePublic__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__UndefinedDirectionIsPrivate__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__BitWidthMatchesUnsignedType__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__NameIsSet__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__ArrayElementTypeCannotBeArray__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(11);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSignal__SignalIsUsed__DiagnosticChain_Map() {
		return signalEClass.getEOperations().get(12);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCircuit() {
		return circuitEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCircuit_Signals() {
		return (EReference)circuitEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCircuit_ConstraintBlock() {
		return (EReference)circuitEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCircuit_Annotations() {
		return (EReference)circuitEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCircuit_SubCircuits() {
		return (EReference)circuitEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCircuit_Name() {
		return (EAttribute)circuitEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCircuit__HasConstraintBlock__DiagnosticChain_Map() {
		return circuitEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCircuit__UniqueSignalNames__DiagnosticChain_Map() {
		return circuitEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCircuit__NoSelfInclusion__DiagnosticChain_Map() {
		return circuitEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCircuit__CircuitNameIsSet__DiagnosticChain_Map() {
		return circuitEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCircuit__AtLeastOneCircuit__DiagnosticChain_Map() {
		return circuitEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCircuit__UniqueCircuitNames__DiagnosticChain_Map() {
		return circuitEClass.getEOperations().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCircuit__ValidCircuitName__DiagnosticChain_Map() {
		return circuitEClass.getEOperations().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getConstraintBlock() {
		return constraintBlockEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getConstraintBlock_Circuit() {
		return (EReference)constraintBlockEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getConstraintBlock_Ordered() {
		return (EAttribute)constraintBlockEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getConstraintBlock_Comparisons() {
		return (EReference)constraintBlockEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getConstraintBlock_MuxExpressions() {
		return (EReference)constraintBlockEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getConstraintBlock_LetBindings() {
		return (EReference)constraintBlockEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getConstraintBlock_UnsafeBlocks() {
		return (EReference)constraintBlockEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getConstraintBlock_SubCircuitCalls() {
		return (EReference)constraintBlockEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getConstraintBlock__MustHaveLogic__DiagnosticChain_Map() {
		return constraintBlockEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getConstraintBlock__UniqueLetBindingNames__DiagnosticChain_Map() {
		return constraintBlockEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getConstraintBlock__MaxOneUnsafeBlock__DiagnosticChain_Map() {
		return constraintBlockEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getComparison() {
		return comparisonEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComparison_Lhs() {
		return (EAttribute)comparisonEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComparison_Rhs() {
		return (EAttribute)comparisonEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComparison_Operation() {
		return (EAttribute)comparisonEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getComparison_ConstraintBlock() {
		return (EReference)comparisonEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparison__RhsMustBeValidSignalOrLiteral__DiagnosticChain_Map() {
		return comparisonEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparison__LhsMustBeSet__DiagnosticChain_Map() {
		return comparisonEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparison__LhsMustBeValidSignal__DiagnosticChain_Map() {
		return comparisonEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparison__NonEqualityRequiresTypedSignal__DiagnosticChain_Map() {
		return comparisonEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparison__RhsMustBeSet__DiagnosticChain_Map() {
		return comparisonEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparison__OperationMustBeSet__DiagnosticChain_Map() {
		return comparisonEClass.getEOperations().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparison__SameTypeComparison__DiagnosticChain_Map() {
		return comparisonEClass.getEOperations().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMuxExpression() {
		return muxExpressionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMuxExpression_Condition() {
		return (EAttribute)muxExpressionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMuxExpression_TrueBranch() {
		return (EAttribute)muxExpressionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMuxExpression_FalseBranch() {
		return (EAttribute)muxExpressionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMuxExpression_ConstraintBlock() {
		return (EReference)muxExpressionEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMuxExpression__MuxBranchesAreValid__DiagnosticChain_Map() {
		return muxExpressionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMuxExpression__MuxConditionMustBeBool__DiagnosticChain_Map() {
		return muxExpressionEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMuxExpression__MuxConditionMustBeSet__DiagnosticChain_Map() {
		return muxExpressionEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMuxExpression__UsefulMux__DiagnosticChain_Map() {
		return muxExpressionEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMuxExpression__MuxBranchesMustBeSet__DiagnosticChain_Map() {
		return muxExpressionEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getLetBinding() {
		return letBindingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLetBinding_Name() {
		return (EAttribute)letBindingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLetBinding_Value() {
		return (EAttribute)letBindingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getLetBinding_ConstraintBlock() {
		return (EReference)letBindingEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getLetBinding__LetNoReservedKeywords__DiagnosticChain_Map() {
		return letBindingEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getLetBinding__UniqueLetName__DiagnosticChain_Map() {
		return letBindingEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getLetBinding__LetNameMustBeSet__DiagnosticChain_Map() {
		return letBindingEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getLetBinding__LetValueMustBeSet__DiagnosticChain_Map() {
		return letBindingEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getUnsafeBlock() {
		return unsafeBlockEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getUnsafeBlock_Reason() {
		return (EAttribute)unsafeBlockEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getUnsafeBlock_ConstraintBlock() {
		return (EReference)unsafeBlockEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getUnsafeBlock__MustExplainUnsafe__DiagnosticChain_Map() {
		return unsafeBlockEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAnnotation() {
		return annotationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAnnotation_Circuit() {
		return (EReference)annotationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAnnotation_Curve() {
		return (EAttribute)annotationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAnnotation_HashFunction() {
		return (EAttribute)annotationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getAnnotation__AnnotationMustHaveContent__DiagnosticChain_Map() {
		return annotationEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getAnnotation__Bls12381IncompatibleWithSHA256__DiagnosticChain_Map() {
		return annotationEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSubCircuit() {
		return subCircuitEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSubCircuit__SubCircuitCannotContainSubCircuits__DiagnosticChain_Map() {
		return subCircuitEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSubCircuit__SubCircuitCannotCallItself__DiagnosticChain_Map() {
		return subCircuitEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSubCircuit__NoMutualRecursion__DiagnosticChain_Map() {
		return subCircuitEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSubCircuit__NoIndirectRecursion__DiagnosticChain_Map() {
		return subCircuitEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSubCircuitCall() {
		return subCircuitCallEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSubCircuitCall_TargetName() {
		return (EAttribute)subCircuitCallEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSubCircuitCall_ConstraintBlock() {
		return (EReference)subCircuitCallEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSubCircuitCall__TargetNameMustBeSet__DiagnosticChain_Map() {
		return subCircuitCallEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSubCircuitCall__TargetMustExist__DiagnosticChain_Map() {
		return subCircuitCallEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getEVisibility() {
		return eVisibilityEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getEDirection() {
		return eDirectionEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getESignalType() {
		return eSignalTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getEComparisonOperation() {
		return eComparisonOperationEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getECurve() {
		return eCurveEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getEHashFunction() {
		return eHashFunctionEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MymetamodelFactory getMymetamodelFactory() {
		return (MymetamodelFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		signalEClass = createEClass(SIGNAL);
		createEAttribute(signalEClass, SIGNAL__VISIBILITY);
		createEAttribute(signalEClass, SIGNAL__DIRECTION);
		createEAttribute(signalEClass, SIGNAL__TYPE);
		createEAttribute(signalEClass, SIGNAL__NAME);
		createEReference(signalEClass, SIGNAL__CIRCUIT);
		createEAttribute(signalEClass, SIGNAL__BIT_WIDTH);
		createEAttribute(signalEClass, SIGNAL__ARRAY_SIZE);
		createEAttribute(signalEClass, SIGNAL__ELEMENT_TYPE);
		createEOperation(signalEClass, SIGNAL___BIT_WIDTH_ONLY_FOR_BITS_OR_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___NO_RESERVED_KEYWORDS__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___BIT_WIDTH_REQUIRED_FOR_BITS__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___NO_NAMESPACE_COLLISION__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___ARRAY_REQUIRES_SIZE_AND_ELEMENT_TYPE__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___ARRAY_SIZE_ONLY_FOR_ARRAY_TYPE__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___INTERMEDIATE_MUST_BE_PRIVATE__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___OUTPUT_MUST_BE_PUBLIC__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___UNDEFINED_DIRECTION_IS_PRIVATE__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___BIT_WIDTH_MATCHES_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___NAME_IS_SET__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___ARRAY_ELEMENT_TYPE_CANNOT_BE_ARRAY__DIAGNOSTICCHAIN_MAP);
		createEOperation(signalEClass, SIGNAL___SIGNAL_IS_USED__DIAGNOSTICCHAIN_MAP);

		circuitEClass = createEClass(CIRCUIT);
		createEReference(circuitEClass, CIRCUIT__SIGNALS);
		createEReference(circuitEClass, CIRCUIT__CONSTRAINT_BLOCK);
		createEReference(circuitEClass, CIRCUIT__ANNOTATIONS);
		createEReference(circuitEClass, CIRCUIT__SUB_CIRCUITS);
		createEAttribute(circuitEClass, CIRCUIT__NAME);
		createEOperation(circuitEClass, CIRCUIT___HAS_CONSTRAINT_BLOCK__DIAGNOSTICCHAIN_MAP);
		createEOperation(circuitEClass, CIRCUIT___UNIQUE_SIGNAL_NAMES__DIAGNOSTICCHAIN_MAP);
		createEOperation(circuitEClass, CIRCUIT___NO_SELF_INCLUSION__DIAGNOSTICCHAIN_MAP);
		createEOperation(circuitEClass, CIRCUIT___CIRCUIT_NAME_IS_SET__DIAGNOSTICCHAIN_MAP);
		createEOperation(circuitEClass, CIRCUIT___AT_LEAST_ONE_CIRCUIT__DIAGNOSTICCHAIN_MAP);
		createEOperation(circuitEClass, CIRCUIT___UNIQUE_CIRCUIT_NAMES__DIAGNOSTICCHAIN_MAP);
		createEOperation(circuitEClass, CIRCUIT___VALID_CIRCUIT_NAME__DIAGNOSTICCHAIN_MAP);

		constraintBlockEClass = createEClass(CONSTRAINT_BLOCK);
		createEReference(constraintBlockEClass, CONSTRAINT_BLOCK__CIRCUIT);
		createEAttribute(constraintBlockEClass, CONSTRAINT_BLOCK__ORDERED);
		createEReference(constraintBlockEClass, CONSTRAINT_BLOCK__COMPARISONS);
		createEReference(constraintBlockEClass, CONSTRAINT_BLOCK__MUX_EXPRESSIONS);
		createEReference(constraintBlockEClass, CONSTRAINT_BLOCK__LET_BINDINGS);
		createEReference(constraintBlockEClass, CONSTRAINT_BLOCK__UNSAFE_BLOCKS);
		createEReference(constraintBlockEClass, CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS);
		createEOperation(constraintBlockEClass, CONSTRAINT_BLOCK___MUST_HAVE_LOGIC__DIAGNOSTICCHAIN_MAP);
		createEOperation(constraintBlockEClass, CONSTRAINT_BLOCK___UNIQUE_LET_BINDING_NAMES__DIAGNOSTICCHAIN_MAP);
		createEOperation(constraintBlockEClass, CONSTRAINT_BLOCK___MAX_ONE_UNSAFE_BLOCK__DIAGNOSTICCHAIN_MAP);

		comparisonEClass = createEClass(COMPARISON);
		createEAttribute(comparisonEClass, COMPARISON__LHS);
		createEAttribute(comparisonEClass, COMPARISON__RHS);
		createEAttribute(comparisonEClass, COMPARISON__OPERATION);
		createEReference(comparisonEClass, COMPARISON__CONSTRAINT_BLOCK);
		createEOperation(comparisonEClass, COMPARISON___RHS_MUST_BE_VALID_SIGNAL_OR_LITERAL__DIAGNOSTICCHAIN_MAP);
		createEOperation(comparisonEClass, COMPARISON___LHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
		createEOperation(comparisonEClass, COMPARISON___LHS_MUST_BE_VALID_SIGNAL__DIAGNOSTICCHAIN_MAP);
		createEOperation(comparisonEClass, COMPARISON___NON_EQUALITY_REQUIRES_TYPED_SIGNAL__DIAGNOSTICCHAIN_MAP);
		createEOperation(comparisonEClass, COMPARISON___RHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
		createEOperation(comparisonEClass, COMPARISON___OPERATION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
		createEOperation(comparisonEClass, COMPARISON___SAME_TYPE_COMPARISON__DIAGNOSTICCHAIN_MAP);

		muxExpressionEClass = createEClass(MUX_EXPRESSION);
		createEAttribute(muxExpressionEClass, MUX_EXPRESSION__CONDITION);
		createEAttribute(muxExpressionEClass, MUX_EXPRESSION__TRUE_BRANCH);
		createEAttribute(muxExpressionEClass, MUX_EXPRESSION__FALSE_BRANCH);
		createEReference(muxExpressionEClass, MUX_EXPRESSION__CONSTRAINT_BLOCK);
		createEOperation(muxExpressionEClass, MUX_EXPRESSION___MUX_BRANCHES_ARE_VALID__DIAGNOSTICCHAIN_MAP);
		createEOperation(muxExpressionEClass, MUX_EXPRESSION___MUX_CONDITION_MUST_BE_BOOL__DIAGNOSTICCHAIN_MAP);
		createEOperation(muxExpressionEClass, MUX_EXPRESSION___MUX_CONDITION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
		createEOperation(muxExpressionEClass, MUX_EXPRESSION___USEFUL_MUX__DIAGNOSTICCHAIN_MAP);
		createEOperation(muxExpressionEClass, MUX_EXPRESSION___MUX_BRANCHES_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);

		letBindingEClass = createEClass(LET_BINDING);
		createEAttribute(letBindingEClass, LET_BINDING__NAME);
		createEAttribute(letBindingEClass, LET_BINDING__VALUE);
		createEReference(letBindingEClass, LET_BINDING__CONSTRAINT_BLOCK);
		createEOperation(letBindingEClass, LET_BINDING___LET_NO_RESERVED_KEYWORDS__DIAGNOSTICCHAIN_MAP);
		createEOperation(letBindingEClass, LET_BINDING___UNIQUE_LET_NAME__DIAGNOSTICCHAIN_MAP);
		createEOperation(letBindingEClass, LET_BINDING___LET_NAME_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
		createEOperation(letBindingEClass, LET_BINDING___LET_VALUE_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);

		unsafeBlockEClass = createEClass(UNSAFE_BLOCK);
		createEAttribute(unsafeBlockEClass, UNSAFE_BLOCK__REASON);
		createEReference(unsafeBlockEClass, UNSAFE_BLOCK__CONSTRAINT_BLOCK);
		createEOperation(unsafeBlockEClass, UNSAFE_BLOCK___MUST_EXPLAIN_UNSAFE__DIAGNOSTICCHAIN_MAP);

		annotationEClass = createEClass(ANNOTATION);
		createEReference(annotationEClass, ANNOTATION__CIRCUIT);
		createEAttribute(annotationEClass, ANNOTATION__CURVE);
		createEAttribute(annotationEClass, ANNOTATION__HASH_FUNCTION);
		createEOperation(annotationEClass, ANNOTATION___ANNOTATION_MUST_HAVE_CONTENT__DIAGNOSTICCHAIN_MAP);
		createEOperation(annotationEClass, ANNOTATION___BLS12381_INCOMPATIBLE_WITH_SHA256__DIAGNOSTICCHAIN_MAP);

		subCircuitEClass = createEClass(SUB_CIRCUIT);
		createEOperation(subCircuitEClass, SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CONTAIN_SUB_CIRCUITS__DIAGNOSTICCHAIN_MAP);
		createEOperation(subCircuitEClass, SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CALL_ITSELF__DIAGNOSTICCHAIN_MAP);
		createEOperation(subCircuitEClass, SUB_CIRCUIT___NO_MUTUAL_RECURSION__DIAGNOSTICCHAIN_MAP);
		createEOperation(subCircuitEClass, SUB_CIRCUIT___NO_INDIRECT_RECURSION__DIAGNOSTICCHAIN_MAP);

		subCircuitCallEClass = createEClass(SUB_CIRCUIT_CALL);
		createEAttribute(subCircuitCallEClass, SUB_CIRCUIT_CALL__TARGET_NAME);
		createEReference(subCircuitCallEClass, SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK);
		createEOperation(subCircuitCallEClass, SUB_CIRCUIT_CALL___TARGET_NAME_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
		createEOperation(subCircuitCallEClass, SUB_CIRCUIT_CALL___TARGET_MUST_EXIST__DIAGNOSTICCHAIN_MAP);

		// Create enums
		eVisibilityEEnum = createEEnum(EVISIBILITY);
		eDirectionEEnum = createEEnum(EDIRECTION);
		eSignalTypeEEnum = createEEnum(ESIGNAL_TYPE);
		eComparisonOperationEEnum = createEEnum(ECOMPARISON_OPERATION);
		eCurveEEnum = createEEnum(ECURVE);
		eHashFunctionEEnum = createEEnum(EHASH_FUNCTION);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		subCircuitEClass.getESuperTypes().add(this.getCircuit());

		// Initialize classes, features, and operations; add parameters
		initEClass(signalEClass, Signal.class, "Signal", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSignal_Visibility(), this.getEVisibility(), "Visibility", "Private", 0, 1, Signal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSignal_Direction(), this.getEDirection(), "Direction", null, 0, 1, Signal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSignal_Type(), this.getESignalType(), "Type", null, 0, 1, Signal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSignal_Name(), ecorePackage.getEString(), "Name", null, 0, 1, Signal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSignal_Circuit(), this.getCircuit(), this.getCircuit_Signals(), "circuit", null, 1, 1, Signal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSignal_BitWidth(), ecorePackage.getEIntegerObject(), "BitWidth", null, 0, 1, Signal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSignal_ArraySize(), ecorePackage.getEIntegerObject(), "ArraySize", null, 0, 1, Signal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSignal_ElementType(), this.getESignalType(), "ElementType", null, 0, 1, Signal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getSignal__BitWidthOnlyForBitsOrUnsignedType__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "BitWidthOnlyForBitsOrUnsignedType", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__NoReservedKeywords__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NoReservedKeywords", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__BitWidthRequiredForBits__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "BitWidthRequiredForBits", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__NoNamespaceCollision__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NoNamespaceCollision", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__ArrayRequiresSizeAndElementType__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ArrayRequiresSizeAndElementType", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__ArraySizeOnlyForArrayType__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ArraySizeOnlyForArrayType", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__IntermediateMustBePrivate__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "IntermediateMustBePrivate", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__OutputMustBePublic__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "OutputMustBePublic", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__UndefinedDirectionIsPrivate__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "UndefinedDirectionIsPrivate", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__BitWidthMatchesUnsignedType__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "BitWidthMatchesUnsignedType", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__NameIsSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NameIsSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__ArrayElementTypeCannotBeArray__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ArrayElementTypeCannotBeArray", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSignal__SignalIsUsed__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "SignalIsUsed", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(circuitEClass, Circuit.class, "Circuit", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCircuit_Signals(), this.getSignal(), this.getSignal_Circuit(), "signals", null, 0, -1, Circuit.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCircuit_ConstraintBlock(), this.getConstraintBlock(), this.getConstraintBlock_Circuit(), "constraintBlock", null, 1, 1, Circuit.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCircuit_Annotations(), this.getAnnotation(), this.getAnnotation_Circuit(), "annotations", null, 0, -1, Circuit.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCircuit_SubCircuits(), this.getSubCircuit(), null, "subCircuits", null, 0, -1, Circuit.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCircuit_Name(), ecorePackage.getEString(), "Name", null, 0, 1, Circuit.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getCircuit__HasConstraintBlock__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "HasConstraintBlock", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCircuit__UniqueSignalNames__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "UniqueSignalNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCircuit__NoSelfInclusion__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NoSelfInclusion", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCircuit__CircuitNameIsSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "CircuitNameIsSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCircuit__AtLeastOneCircuit__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "AtLeastOneCircuit", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCircuit__UniqueCircuitNames__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "UniqueCircuitNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCircuit__ValidCircuitName__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ValidCircuitName", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(constraintBlockEClass, ConstraintBlock.class, "ConstraintBlock", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getConstraintBlock_Circuit(), this.getCircuit(), this.getCircuit_ConstraintBlock(), "circuit", null, 1, 1, ConstraintBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getConstraintBlock_Ordered(), ecorePackage.getEBoolean(), "Ordered", null, 1, 1, ConstraintBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getConstraintBlock_Comparisons(), this.getComparison(), this.getComparison_ConstraintBlock(), "comparisons", null, 0, -1, ConstraintBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getConstraintBlock_MuxExpressions(), this.getMuxExpression(), this.getMuxExpression_ConstraintBlock(), "muxExpressions", null, 0, -1, ConstraintBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getConstraintBlock_LetBindings(), this.getLetBinding(), this.getLetBinding_ConstraintBlock(), "letBindings", null, 0, -1, ConstraintBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getConstraintBlock_UnsafeBlocks(), this.getUnsafeBlock(), this.getUnsafeBlock_ConstraintBlock(), "unsafeBlocks", null, 0, -1, ConstraintBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getConstraintBlock_SubCircuitCalls(), this.getSubCircuitCall(), this.getSubCircuitCall_ConstraintBlock(), "subCircuitCalls", null, 0, -1, ConstraintBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getConstraintBlock__MustHaveLogic__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "MustHaveLogic", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getConstraintBlock__UniqueLetBindingNames__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "UniqueLetBindingNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getConstraintBlock__MaxOneUnsafeBlock__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "MaxOneUnsafeBlock", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(comparisonEClass, Comparison.class, "Comparison", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getComparison_Lhs(), ecorePackage.getEString(), "Lhs", null, 0, 1, Comparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComparison_Rhs(), ecorePackage.getEString(), "Rhs", null, 0, 1, Comparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComparison_Operation(), this.getEComparisonOperation(), "Operation", null, 0, 1, Comparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getComparison_ConstraintBlock(), this.getConstraintBlock(), this.getConstraintBlock_Comparisons(), "constraintBlock", null, 1, 1, Comparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getComparison__RhsMustBeValidSignalOrLiteral__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "RhsMustBeValidSignalOrLiteral", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getComparison__LhsMustBeSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "LhsMustBeSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getComparison__LhsMustBeValidSignal__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "LhsMustBeValidSignal", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getComparison__NonEqualityRequiresTypedSignal__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NonEqualityRequiresTypedSignal", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getComparison__RhsMustBeSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "RhsMustBeSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getComparison__OperationMustBeSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "OperationMustBeSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getComparison__SameTypeComparison__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "SameTypeComparison", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(muxExpressionEClass, MuxExpression.class, "MuxExpression", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getMuxExpression_Condition(), ecorePackage.getEString(), "Condition", null, 0, 1, MuxExpression.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMuxExpression_TrueBranch(), ecorePackage.getEString(), "TrueBranch", null, 0, 1, MuxExpression.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMuxExpression_FalseBranch(), ecorePackage.getEString(), "FalseBranch", null, 0, 1, MuxExpression.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMuxExpression_ConstraintBlock(), this.getConstraintBlock(), this.getConstraintBlock_MuxExpressions(), "constraintBlock", null, 1, 1, MuxExpression.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getMuxExpression__MuxBranchesAreValid__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "MuxBranchesAreValid", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMuxExpression__MuxConditionMustBeBool__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "MuxConditionMustBeBool", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMuxExpression__MuxConditionMustBeSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "MuxConditionMustBeSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMuxExpression__UsefulMux__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "UsefulMux", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMuxExpression__MuxBranchesMustBeSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "MuxBranchesMustBeSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(letBindingEClass, LetBinding.class, "LetBinding", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLetBinding_Name(), ecorePackage.getEString(), "Name", null, 0, 1, LetBinding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLetBinding_Value(), ecorePackage.getEString(), "Value", null, 0, 1, LetBinding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLetBinding_ConstraintBlock(), this.getConstraintBlock(), this.getConstraintBlock_LetBindings(), "constraintBlock", null, 1, 1, LetBinding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getLetBinding__LetNoReservedKeywords__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "LetNoReservedKeywords", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getLetBinding__UniqueLetName__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "UniqueLetName", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getLetBinding__LetNameMustBeSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "LetNameMustBeSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getLetBinding__LetValueMustBeSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "LetValueMustBeSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(unsafeBlockEClass, UnsafeBlock.class, "UnsafeBlock", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getUnsafeBlock_Reason(), ecorePackage.getEString(), "Reason", null, 0, 1, UnsafeBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getUnsafeBlock_ConstraintBlock(), this.getConstraintBlock(), this.getConstraintBlock_UnsafeBlocks(), "constraintBlock", null, 1, 1, UnsafeBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getUnsafeBlock__MustExplainUnsafe__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "MustExplainUnsafe", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(annotationEClass, Annotation.class, "Annotation", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAnnotation_Circuit(), this.getCircuit(), this.getCircuit_Annotations(), "circuit", null, 1, 1, Annotation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAnnotation_Curve(), this.getECurve(), "Curve", null, 0, 1, Annotation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAnnotation_HashFunction(), this.getEHashFunction(), "HashFunction", null, 0, 1, Annotation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getAnnotation__AnnotationMustHaveContent__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "AnnotationMustHaveContent", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getAnnotation__Bls12381IncompatibleWithSHA256__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "Bls12381IncompatibleWithSHA256", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(subCircuitEClass, SubCircuit.class, "SubCircuit", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		op = initEOperation(getSubCircuit__SubCircuitCannotContainSubCircuits__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "SubCircuitCannotContainSubCircuits", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSubCircuit__SubCircuitCannotCallItself__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "SubCircuitCannotCallItself", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSubCircuit__NoMutualRecursion__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NoMutualRecursion", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSubCircuit__NoIndirectRecursion__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NoIndirectRecursion", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(subCircuitCallEClass, SubCircuitCall.class, "SubCircuitCall", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSubCircuitCall_TargetName(), ecorePackage.getEString(), "TargetName", null, 0, 1, SubCircuitCall.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSubCircuitCall_ConstraintBlock(), this.getConstraintBlock(), this.getConstraintBlock_SubCircuitCalls(), "constraintBlock", null, 1, 1, SubCircuitCall.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getSubCircuitCall__TargetNameMustBeSet__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "TargetNameMustBeSet", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSubCircuitCall__TargetMustExist__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "TargetMustExist", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(eVisibilityEEnum, EVisibility.class, "EVisibility");
		addEEnumLiteral(eVisibilityEEnum, EVisibility.PRIVATE);
		addEEnumLiteral(eVisibilityEEnum, EVisibility.PUBLIC);

		initEEnum(eDirectionEEnum, EDirection.class, "EDirection");
		addEEnumLiteral(eDirectionEEnum, EDirection.INPUT);
		addEEnumLiteral(eDirectionEEnum, EDirection.OUTPUT);
		addEEnumLiteral(eDirectionEEnum, EDirection.INTERMEDIATE);

		initEEnum(eSignalTypeEEnum, ESignalType.class, "ESignalType");
		addEEnumLiteral(eSignalTypeEEnum, ESignalType.U8);
		addEEnumLiteral(eSignalTypeEEnum, ESignalType.U16);
		addEEnumLiteral(eSignalTypeEEnum, ESignalType.U32);
		addEEnumLiteral(eSignalTypeEEnum, ESignalType.U64);
		addEEnumLiteral(eSignalTypeEEnum, ESignalType.U128);
		addEEnumLiteral(eSignalTypeEEnum, ESignalType.BOOLEAN);
		addEEnumLiteral(eSignalTypeEEnum, ESignalType.FIELD);
		addEEnumLiteral(eSignalTypeEEnum, ESignalType.BITS);
		addEEnumLiteral(eSignalTypeEEnum, ESignalType.ARRAY);

		initEEnum(eComparisonOperationEEnum, EComparisonOperation.class, "EComparisonOperation");
		addEEnumLiteral(eComparisonOperationEEnum, EComparisonOperation.EQ);
		addEEnumLiteral(eComparisonOperationEEnum, EComparisonOperation.GT);
		addEEnumLiteral(eComparisonOperationEEnum, EComparisonOperation.GTE);
		addEEnumLiteral(eComparisonOperationEEnum, EComparisonOperation.LT);
		addEEnumLiteral(eComparisonOperationEEnum, EComparisonOperation.LTE);

		initEEnum(eCurveEEnum, ECurve.class, "ECurve");
		addEEnumLiteral(eCurveEEnum, ECurve.BN128);
		addEEnumLiteral(eCurveEEnum, ECurve.BLS12_381);

		initEEnum(eHashFunctionEEnum, EHashFunction.class, "EHashFunction");
		addEEnumLiteral(eHashFunctionEEnum, EHashFunction.POSEIDON);
		addEEnumLiteral(eHashFunctionEEnum, EHashFunction.MI_MC);
		addEEnumLiteral(eHashFunctionEEnum, EHashFunction.SHA256);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot
		createPivotAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation
		  (this,
		   source,
		   new String[] {
		   });
		addAnnotation
		  (signalEClass,
		   source,
		   new String[] {
			   "constraints", "SignalIsUsed"
		   });
		addAnnotation
		  (circuitEClass,
		   source,
		   new String[] {
			   "constraints", "ValidCircuitName"
		   });
		addAnnotation
		  (constraintBlockEClass,
		   source,
		   new String[] {
			   "constraints", "MaxOneUnsafeBlock"
		   });
		addAnnotation
		  (comparisonEClass,
		   source,
		   new String[] {
			   "constraints", "SameTypeComparison"
		   });
		addAnnotation
		  (muxExpressionEClass,
		   source,
		   new String[] {
			   "constraints", "MuxBranchesMustBeSet"
		   });
		addAnnotation
		  (letBindingEClass,
		   source,
		   new String[] {
			   "constraints", "LetValueMustBeSet"
		   });
		addAnnotation
		  (unsafeBlockEClass,
		   source,
		   new String[] {
			   "constraints", "MustExplainUnsafe"
		   });
		addAnnotation
		  (annotationEClass,
		   source,
		   new String[] {
			   "constraints", "Bls12381IncompatibleWithSHA256"
		   });
		addAnnotation
		  (subCircuitEClass,
		   source,
		   new String[] {
			   "constraints", "NoIndirectRecursion"
		   });
		addAnnotation
		  (subCircuitCallEClass,
		   source,
		   new String[] {
			   "constraints", "TargetMustExist"
		   });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation
		  (getSignal__BitWidthOnlyForBitsOrUnsignedType__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \n\t\t  \'BitWidth should only be set for Bits(n) or unsigned integer types.\',\n\tstatus : Boolean = \n\t\t    not self.BitWidth.oclIsUndefined() implies \n\t\t    (self.Type = ESignalType::Bits or\n\t\t     self.Type = ESignalType::u8  or self.Type = ESignalType::u16 or\n\t\t     self.Type = ESignalType::u32 or self.Type = ESignalType::u64 or\n\t\t     self.Type = ESignalType::u128)\n}.status"
		   });
		addAnnotation
		  (getSignal__NoReservedKeywords__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'This name is a Circom reserved keyword and cannot be used as a signal name.\',\n\tstatus : Boolean = \n\t        let reserved : Set(String) = Set{\n\t            \'signal\', \'input\', \'output\', \'public\', \'template\', \'component\', \n\t            \'parallel\', \'var\', \'if\', \'else\', \'for\', \'while\', \'return\', \n\t            \'include\', \'main\', \'assert\', \'log\'\n\t        } in reserved->excludes(self.Name)\n}.status"
		   });
		addAnnotation
		  (getSignal__BitWidthRequiredForBits__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Bits(n) type requires bitWidth to be specified and positive.\',\n\tstatus : Boolean = \n\t\t    (self.Type = ESignalType::Bits) implies (not self.BitWidth.oclIsUndefined() and self.BitWidth > 0)\n}.status"
		   });
		addAnnotation
		  (getSignal__NoNamespaceCollision__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'This signal name cannot be the same as the Circuit name.\',\n\tstatus : Boolean = \n\t        self.Name <> self.circuit.Name\n}.status"
		   });
		addAnnotation
		  (getSignal__ArrayRequiresSizeAndElementType__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Array(T,n) requires both size and element type.\',\n\tstatus : Boolean = \n\t\t    (self.Type = ESignalType::Array) implies (not self.ArraySize.oclIsUndefined() and \n\t\t     self.ArraySize > 0 and not self.ElementType.oclIsUndefined())\n}.status"
		   });
		addAnnotation
		  (getSignal__ArraySizeOnlyForArrayType__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'ArraySize should only be set for Array(T,n) type signals.\',\n\tstatus : Boolean = \n\t\t    (self.ArraySize.oclIsUndefined() = false) implies (self.Type = ESignalType::Array)\n}.status"
		   });
		addAnnotation
		  (getSignal__IntermediateMustBePrivate__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Intermediate signals are internal wires and must be private.\',\n\tstatus : Boolean = \n\t\t\t(self.Direction = EDirection::Intermediate) implies (self.Visibility = EVisibility::Private)\n}.status"
		   });
		addAnnotation
		  (getSignal__OutputMustBePublic__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Output signals must be public to be visible to the verifier.\',\n\tstatus : Boolean = \n\t\t\t(self.Direction = EDirection::Output) implies (self.Visibility = EVisibility::Public)\n}.status"
		   });
		addAnnotation
		  (getSignal__UndefinedDirectionIsPrivate__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Signals with no specified direction are treated as private witnesses.\',\n\tstatus : Boolean = \n    \t\tself.Direction.oclIsUndefined() implies self.Visibility = EVisibility::Private\n}.status"
		   });
		addAnnotation
		  (getSignal__BitWidthMatchesUnsignedType__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \n\t\t  \'BitWidth must match the declared type.\',\n\tstatus : Boolean = \n\t\t    (self.Type = ESignalType::u8   implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 8))   and\n\t\t    (self.Type = ESignalType::u16  implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 16))  and\n\t\t    (self.Type = ESignalType::u32  implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 32))  and\n\t\t    (self.Type = ESignalType::u64  implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 64))  and\n\t\t    (self.Type = ESignalType::u128 implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 128)) and\n\t\t    (self.Type = ESignalType::Bits implies (not self.BitWidth.oclIsUndefined() and self.BitWidth > 0))\n}.status"
		   });
		addAnnotation
		  (getSignal__NameIsSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Each signal must have a non-empty name to be valid.\',\n\tstatus : Boolean = \n    \t\tnot self.Name.oclIsUndefined() and self.Name.size() > 0\n}.status"
		   });
		addAnnotation
		  (getSignal__ArrayElementTypeCannotBeArray__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Nested arrays are not supported.\',\n\tstatus : Boolean = \n    \t\t(self.Type = ESignalType::Array) implies (not self.ElementType.oclIsUndefined() and self.ElementType <> ESignalType::Array)\n}.status"
		   });
		addAnnotation
		  (getSignal__SignalIsUsed__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Signal is declared but never referenced in any constraint.\',\n\tstatus : Boolean = \n\t\t    self.Direction = EDirection::Output or\n\t\t    (let inComparison = self.circuit.constraintBlock.comparisons\n\t\t        ->exists(c | c.Lhs = self.Name or c.Rhs = self.Name) in\n\t\t    let inLetBinding = self.circuit.constraintBlock.letBindings\n\t\t        ->exists(l | l.Value = self.Name or l.Name = self.Name) in\n\t\t    let inMux = self.circuit.constraintBlock.muxExpressions\n\t\t        ->exists(m | m.Condition = self.Name or \n\t\t                     m.TrueBranch = self.Name or \n\t\t                     m.FalseBranch = self.Name) in\n\t\t    inComparison or inLetBinding or inMux)\n}.status"
		   });
		addAnnotation
		  (getCircuit__HasConstraintBlock__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Every circuit must have a ConstraintBlock.\',\n\tstatus : Boolean = \n        \tnot self.constraintBlock.oclIsUndefined()\n}.status"
		   });
		addAnnotation
		  (getCircuit__UniqueSignalNames__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'This name has already been used by another signal in this circuit.\',\n\tstatus : Boolean = \n\t\t\tself.signals->isUnique(Name)\n}.status"
		   });
		addAnnotation
		  (getCircuit__NoSelfInclusion__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'A circuit/template cannot instantiate itself (recursion is forbidden).\',\n\tstatus : Boolean = \n\t\t\tself.subCircuits->forAll(s | s <> self)\n}.status"
		   });
		addAnnotation
		  (getCircuit__CircuitNameIsSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Circuit must have a non-empty name.\',\n\tstatus : Boolean = \n    \t\tnot self.Name.oclIsUndefined() and self.Name.size() > 0\n}.status"
		   });
		addAnnotation
		  (getCircuit__AtLeastOneCircuit__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'The model must contain at least one root circuit definition.\',\n\tstatus : Boolean = \n    \t\tCircuit.allInstances()->select(c | not c.oclIsKindOf(SubCircuit))->notEmpty()\n}.status"
		   });
		addAnnotation
		  (getCircuit__UniqueCircuitNames__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Two circuits cannot share the same name in the same model.\',\n\tstatus : Boolean = \n    \t\tCircuit.allInstances()->isUnique(Name)\n}.status"
		   });
		addAnnotation
		  (getCircuit__ValidCircuitName__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'The circuit name is a reserved Circom keyword.\',\n\tstatus : Boolean = \n\t        let reserved : Set(String) = Set{\'signal\', \'input\', \'output\', \'public\', \'template\', \'component\', \n\t            \'parallel\', \'var\', \'if\', \'else\', \'for\', \'while\', \'return\', \n\t            \'include\', \'main\', \'assert\', \'log\'} in\n\t        reserved->excludes(self.Name)\n}.status"
		   });
		addAnnotation
		  (getConstraintBlock__MustHaveLogic__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'ConstraintBlock must contain at least one statement.\',\n\tstatus : Boolean = \n\t\t    self.comparisons->notEmpty() or \n\t\t    self.muxExpressions->notEmpty() or \n\t\t    self.letBindings->notEmpty() or\n\t\t    self.subCircuitCalls->notEmpty()\n}.status"
		   });
		addAnnotation
		  (getConstraintBlock__UniqueLetBindingNames__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Two LetBindings cannot share the same name in the same block.\',\n\tstatus : Boolean = \n    \t\tself.letBindings->isUnique(Name)\n}.status"
		   });
		addAnnotation
		  (getConstraintBlock__MaxOneUnsafeBlock__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Only one UnsafeBlock is permitted per ConstraintBlock to enforce auditability.\',\n\tstatus : Boolean = \n    \t\tself.unsafeBlocks->size() <= 1\n}.status"
		   });
		addAnnotation
		  (getComparison__RhsMustBeValidSignalOrLiteral__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'The Right-Hand Side does not match any declared signal.\',\n\tstatus : Boolean = \n\t\t    self.constraintBlock.circuit.signals->exists(s | s.Name = self.Rhs) or\n\t\t    self.Rhs.matches(\'[0-9]+\')\n}.status"
		   });
		addAnnotation
		  (getComparison__LhsMustBeSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Comparison must have a left-hand side.\',\n\tstatus : Boolean = \n\t\t    not self.Lhs.oclIsUndefined() and self.Lhs.size() > 0\n}.status"
		   });
		addAnnotation
		  (getComparison__LhsMustBeValidSignal__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'The Left-Hand Side name does not match any declared signal.\',\n\tstatus : Boolean = \n\t\t    self.constraintBlock.circuit.signals->exists(s | s.Name = self.Lhs) or\n\t\t    self.Lhs.matches(\'[0-9]+\')\n}.status"
		   });
		addAnnotation
		  (getComparison__NonEqualityRequiresTypedSignal__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Ordering comparisons require non-Field type.\',\n\tstatus : Boolean = \n\t\t     (not self.Operation.oclIsUndefined() and \n\t\t     self.Operation <> EComparisonOperation::eq) implies\n\t\t     (let leftSig = self.constraintBlock.circuit.signals->any(s | s.Name = self.Lhs) in\n\t\t     let rightSig = self.constraintBlock.circuit.signals->any(s | s.Name = self.Rhs) in\n\t\t     (not leftSig.oclIsUndefined() implies leftSig.Type <> ESignalType::Field) and\n\t\t     (not rightSig.oclIsUndefined() implies rightSig.Type <> ESignalType::Field))\n}.status"
		   });
		addAnnotation
		  (getComparison__RhsMustBeSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Comparison must have a right-hand side.\',\n\tstatus : Boolean = \n\t\t    not self.Rhs.oclIsUndefined() and self.Rhs.size() > 0\n}.status"
		   });
		addAnnotation
		  (getComparison__OperationMustBeSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Comparison must have an operation specified.\',\n\tstatus : Boolean = not self.Operation.oclIsUndefined()\n}.status"
		   });
		addAnnotation
		  (getComparison__SameTypeComparison__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Incompatible types: cannot compare signals of different bit-widths or types.\',\n\tstatus : Boolean = \n\t\t    let leftSig = self.constraintBlock.circuit.signals->any(s | s.Name = self.Lhs) in\n\t\t    let rightSig = self.constraintBlock.circuit.signals->any(s | s.Name = self.Rhs) in\n\t\t    (not leftSig.oclIsUndefined() and not rightSig.oclIsUndefined()) implies leftSig.Type = rightSig.Type\n}.status"
		   });
		addAnnotation
		  (getMuxExpression__MuxBranchesAreValid__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'One or both Mux branches refer to non-existent signals.\',\n\tstatus : Boolean = \n\t\t    (not self.TrueBranch.oclIsUndefined() implies self.constraintBlock.circuit.signals->exists(s | s.Name = self.TrueBranch)) and\n\t\t    (not self.FalseBranch.oclIsUndefined() implies self.constraintBlock.circuit.signals->exists(s | s.Name = self.FalseBranch))\n}.status"
		   });
		addAnnotation
		  (getMuxExpression__MuxConditionMustBeBool__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Mux condition must reference a boolean-typed signal.\',\n\tstatus : Boolean = \n\t\t    let condSig = self.constraintBlock.circuit.signals->any(s | s.Name = self.Condition) in\n\t\t    not condSig.oclIsUndefined() and condSig.Type = ESignalType::_\'Boolean\'\n}.status"
		   });
		addAnnotation
		  (getMuxExpression__MuxConditionMustBeSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Mux condition must be specified.\',\n\tstatus : Boolean = \n    \t\tnot self.Condition.oclIsUndefined() and self.Condition.size() > 0\n}.status"
		   });
		addAnnotation
		  (getMuxExpression__UsefulMux__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Mux branches are identical, making the logic redundant.\',\n\tstatus : Boolean = \n    \t\tself.TrueBranch <> self.FalseBranch\n}.status"
		   });
		addAnnotation
		  (getMuxExpression__MuxBranchesMustBeSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Mux branches must be specified.\',\n\tstatus : Boolean = \n\t\t    not self.TrueBranch.oclIsUndefined() and self.TrueBranch.size() > 0 and\n\t\t    not self.FalseBranch.oclIsUndefined() and self.FalseBranch.size() > 0\n}.status"
		   });
		addAnnotation
		  (getLetBinding__LetNoReservedKeywords__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'The variable name is a reserved keyword.\',\n\tstatus : Boolean = \n\t        let reserved : Set(String) = Set{\'signal\', \'input\', \'output\', \'public\', \'template\', \'component\', \n\t            \'parallel\', \'var\', \'if\', \'else\', \'for\', \'while\', \'return\', \n\t            \'include\', \'main\', \'assert\', \'log\'} in reserved->excludes(self.Name)\n}.status"
		   });
		addAnnotation
		  (getLetBinding__UniqueLetName__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'The variable name is already used by a signal in this circuit.\',\n\tstatus : Boolean = \n        \tself.constraintBlock.circuit.signals->forAll(s | s.Name <> self.Name)\n}.status"
		   });
		addAnnotation
		  (getLetBinding__LetNameMustBeSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'LetBinding must have a non-empty name.\',\n\tstatus : Boolean = \n    \t\tnot self.Name.oclIsUndefined() and self.Name.size() > 0\n}.status"
		   });
		addAnnotation
		  (getLetBinding__LetValueMustBeSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'LetBinding must have a value expression.\',\n\tstatus : Boolean = \n    \t\tnot self.Value.oclIsUndefined() and self.Value.size() > 0\n}.status"
		   });
		addAnnotation
		  (getUnsafeBlock__MustExplainUnsafe__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'A reason must be provided for using an Unsafe block.\',\n\tstatus : Boolean = \n    \t\tnot self.Reason.oclIsUndefined() and self.Reason.size() > 0\n}.status"
		   });
		addAnnotation
		  (getAnnotation__AnnotationMustHaveContent__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'An annotation must specify at least a Curve or a HashFunction.\',\n\tstatus : Boolean = \n    \t\tnot self.Curve.oclIsUndefined() or not self.HashFunction.oclIsUndefined()\n}.status"
		   });
		addAnnotation
		  (getAnnotation__Bls12381IncompatibleWithSHA256__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'SHA256 is not compatible with bls12_381 curve due to circuit size constraints.\',\n\tstatus : Boolean = \n\t\t    (self.Curve = ECurve::bls12_381) implies (self.HashFunction <> EHashFunction::SHA256)\n}.status"
		   });
		addAnnotation
		  (getSubCircuit__SubCircuitCannotContainSubCircuits__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Sub-circuits cannot define nested sub-circuits.\',\n\tstatus : Boolean = \n\t\t\tself.subCircuits->isEmpty()\n}.status"
		   });
		addAnnotation
		  (getSubCircuit__SubCircuitCannotCallItself__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'A sub-circuit cannot call itself recursively.\',\n\tstatus : Boolean = \n\t\t    self.constraintBlock.subCircuitCalls->forAll(call | \n\t\t        call.TargetName <> self.Name)\n}.status"
		   });
		addAnnotation
		  (getSubCircuit__NoMutualRecursion__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Circular sub-circuit references are forbidden.\',\n\tstatus : Boolean = \n\t\t    self.subCircuits->forAll(s | s.subCircuits->forAll(ss | ss <> self))\n}.status"
		   });
		addAnnotation
		  (getSubCircuit__NoIndirectRecursion__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Indirect recursive sub-circuit calls are forbidden.\',\n\tstatus : Boolean = \n\t\t    self.constraintBlock.subCircuitCalls->forAll(call |\n\t\t        let target = Circuit.allInstances()\n\t\t            ->select(c | not c.oclIsKindOf(SubCircuit))\n\t\t            ->collect(root | root.subCircuits)\n\t\t            ->flatten()\n\t\t            ->any(s | s.Name = call.TargetName) in\n\t\t        not target.oclIsUndefined() implies\n\t\t        target.constraintBlock.subCircuitCalls->forAll(nestedCall |\n\t\t            nestedCall.TargetName <> self.Name))\n}.status"
		   });
		addAnnotation
		  (getSubCircuitCall__TargetNameMustBeSet__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'SubCircuitCall must specify a target name.\',\n\tstatus : Boolean = \n    \t\tnot self.TargetName.oclIsUndefined() and self.TargetName.size() > 0\n}.status"
		   });
		addAnnotation
		  (getSubCircuitCall__TargetMustExist__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "Tuple {\n\tmessage : String = \'Called sub-circuit does not exist in this circuit.\',\n\tstatus : Boolean = \n\t\t    not self.TargetName.oclIsUndefined() implies\n\t\t    Circuit.allInstances()->select(c | not c.oclIsKindOf(SubCircuit))\n\t\t        ->exists(root | root.subCircuits->exists(s | s.Name = self.TargetName))\n}.status"
		   });
	}

} //MymetamodelPackageImpl
