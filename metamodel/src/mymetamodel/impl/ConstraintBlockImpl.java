/**
 */
package mymetamodel.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import mymetamodel.Circuit;
import mymetamodel.Comparison;
import mymetamodel.ConstraintBlock;
import mymetamodel.LetBinding;
import mymetamodel.MuxExpression;
import mymetamodel.MymetamodelPackage;
import mymetamodel.MymetamodelTables;
import mymetamodel.SubCircuitCall;
import mymetamodel.UnsafeBlock;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.collection.CollectionNotEmptyOperation;
import org.eclipse.ocl.pivot.library.collection.CollectionSizeOperation;

import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

import org.eclipse.ocl.pivot.values.TupleValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Constraint Block</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.impl.ConstraintBlockImpl#getCircuit <em>Circuit</em>}</li>
 *   <li>{@link mymetamodel.impl.ConstraintBlockImpl#isOrdered <em>Ordered</em>}</li>
 *   <li>{@link mymetamodel.impl.ConstraintBlockImpl#getComparisons <em>Comparisons</em>}</li>
 *   <li>{@link mymetamodel.impl.ConstraintBlockImpl#getMuxExpressions <em>Mux Expressions</em>}</li>
 *   <li>{@link mymetamodel.impl.ConstraintBlockImpl#getLetBindings <em>Let Bindings</em>}</li>
 *   <li>{@link mymetamodel.impl.ConstraintBlockImpl#getUnsafeBlocks <em>Unsafe Blocks</em>}</li>
 *   <li>{@link mymetamodel.impl.ConstraintBlockImpl#getSubCircuitCalls <em>Sub Circuit Calls</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ConstraintBlockImpl extends MinimalEObjectImpl.Container implements ConstraintBlock {
	/**
	 * The default value of the '{@link #isOrdered() <em>Ordered</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isOrdered()
	 * @generated
	 * @ordered
	 */
	protected static final boolean ORDERED_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isOrdered() <em>Ordered</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isOrdered()
	 * @generated
	 * @ordered
	 */
	protected boolean ordered = ORDERED_EDEFAULT;

	/**
	 * The cached value of the '{@link #getComparisons() <em>Comparisons</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComparisons()
	 * @generated
	 * @ordered
	 */
	protected EList<Comparison> comparisons;

	/**
	 * The cached value of the '{@link #getMuxExpressions() <em>Mux Expressions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMuxExpressions()
	 * @generated
	 * @ordered
	 */
	protected EList<MuxExpression> muxExpressions;

	/**
	 * The cached value of the '{@link #getLetBindings() <em>Let Bindings</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLetBindings()
	 * @generated
	 * @ordered
	 */
	protected EList<LetBinding> letBindings;

	/**
	 * The cached value of the '{@link #getUnsafeBlocks() <em>Unsafe Blocks</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUnsafeBlocks()
	 * @generated
	 * @ordered
	 */
	protected EList<UnsafeBlock> unsafeBlocks;

	/**
	 * The cached value of the '{@link #getSubCircuitCalls() <em>Sub Circuit Calls</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSubCircuitCalls()
	 * @generated
	 * @ordered
	 */
	protected EList<SubCircuitCall> subCircuitCalls;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ConstraintBlockImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MymetamodelPackage.Literals.CONSTRAINT_BLOCK;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Circuit getCircuit() {
		if (eContainerFeatureID() != MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT) return null;
		return (Circuit)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCircuit(Circuit newCircuit, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCircuit, MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCircuit(Circuit newCircuit) {
		if (newCircuit != eInternalContainer() || (eContainerFeatureID() != MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT && newCircuit != null)) {
			if (EcoreUtil.isAncestor(this, newCircuit))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newCircuit != null)
				msgs = ((InternalEObject)newCircuit).eInverseAdd(this, MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK, Circuit.class, msgs);
			msgs = basicSetCircuit(newCircuit, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT, newCircuit, newCircuit));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isOrdered() {
		return ordered;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOrdered(boolean newOrdered) {
		boolean oldOrdered = ordered;
		ordered = newOrdered;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.CONSTRAINT_BLOCK__ORDERED, oldOrdered, ordered));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Comparison> getComparisons() {
		if (comparisons == null) {
			comparisons = new EObjectContainmentWithInverseEList<Comparison>(Comparison.class, this, MymetamodelPackage.CONSTRAINT_BLOCK__COMPARISONS, MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK);
		}
		return comparisons;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<MuxExpression> getMuxExpressions() {
		if (muxExpressions == null) {
			muxExpressions = new EObjectContainmentWithInverseEList<MuxExpression>(MuxExpression.class, this, MymetamodelPackage.CONSTRAINT_BLOCK__MUX_EXPRESSIONS, MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK);
		}
		return muxExpressions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<LetBinding> getLetBindings() {
		if (letBindings == null) {
			letBindings = new EObjectContainmentWithInverseEList<LetBinding>(LetBinding.class, this, MymetamodelPackage.CONSTRAINT_BLOCK__LET_BINDINGS, MymetamodelPackage.LET_BINDING__CONSTRAINT_BLOCK);
		}
		return letBindings;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<UnsafeBlock> getUnsafeBlocks() {
		if (unsafeBlocks == null) {
			unsafeBlocks = new EObjectContainmentWithInverseEList<UnsafeBlock>(UnsafeBlock.class, this, MymetamodelPackage.CONSTRAINT_BLOCK__UNSAFE_BLOCKS, MymetamodelPackage.UNSAFE_BLOCK__CONSTRAINT_BLOCK);
		}
		return unsafeBlocks;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<SubCircuitCall> getSubCircuitCalls() {
		if (subCircuitCalls == null) {
			subCircuitCalls = new EObjectContainmentWithInverseEList<SubCircuitCall>(SubCircuitCall.class, this, MymetamodelPackage.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS, MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK);
		}
		return subCircuitCalls;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean MustHaveLogic(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "ConstraintBlock::MustHaveLogic";
		try {
			/**
			 *
			 * inv MustHaveLogic:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.comparisons->notEmpty() or
			 *           self.muxExpressions->notEmpty() or
			 *           self.letBindings->notEmpty() or
			 *           self.subCircuitCalls->notEmpty()
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'ConstraintBlock must contain at least one statement.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CONSTRAINT_BLOCK___MUST_HAVE_LOGIC__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					/*@Caught*/ Object CAUGHT_or_0;
					try {
						final /*@NonInvalid*/ List<Comparison> comparisons = this.getComparisons();
						final /*@NonInvalid*/ OrderedSetValue BOXED_comparisons = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Comparison, comparisons);
						final /*@NonInvalid*/ boolean notEmpty = CollectionNotEmptyOperation.INSTANCE.evaluate(BOXED_comparisons).booleanValue();
						final /*@NonInvalid*/ Boolean or;
						if (notEmpty) {
							or = ValueUtil.TRUE_VALUE;
						}
						else {
							final /*@NonInvalid*/ List<MuxExpression> muxExpressions = this.getMuxExpressions();
							final /*@NonInvalid*/ OrderedSetValue BOXED_muxExpressions = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_MuxExpression, muxExpressions);
							final /*@NonInvalid*/ boolean notEmpty_0 = CollectionNotEmptyOperation.INSTANCE.evaluate(BOXED_muxExpressions).booleanValue();
							if (notEmpty_0) {
								or = ValueUtil.TRUE_VALUE;
							}
							else {
								or = ValueUtil.FALSE_VALUE;
							}
						}
						final /*@Thrown*/ Boolean or_0;
						if (or == ValueUtil.TRUE_VALUE) {
							or_0 = ValueUtil.TRUE_VALUE;
						}
						else {
							final /*@NonInvalid*/ List<LetBinding> letBindings = this.getLetBindings();
							final /*@NonInvalid*/ OrderedSetValue BOXED_letBindings = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_LetBinding, letBindings);
							final /*@NonInvalid*/ boolean notEmpty_1 = CollectionNotEmptyOperation.INSTANCE.evaluate(BOXED_letBindings).booleanValue();
							if (notEmpty_1) {
								or_0 = ValueUtil.TRUE_VALUE;
							}
							else {
								if (or == null) {
									or_0 = null;
								}
								else {
									or_0 = ValueUtil.FALSE_VALUE;
								}
							}
						}
						CAUGHT_or_0 = or_0;
					}
					catch (Exception e) {
						CAUGHT_or_0 = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean status;
					if (CAUGHT_or_0 == ValueUtil.TRUE_VALUE) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@NonInvalid*/ List<SubCircuitCall> subCircuitCalls = this.getSubCircuitCalls();
						final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuitCalls = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuitCall, subCircuitCalls);
						final /*@NonInvalid*/ boolean notEmpty_2 = CollectionNotEmptyOperation.INSTANCE.evaluate(BOXED_subCircuitCalls).booleanValue();
						if (notEmpty_2) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_or_0 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_or_0;
							}
							if (CAUGHT_or_0 == null) {
								status = null;
							}
							else {
								status = ValueUtil.FALSE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_ConstraintBlock_32_must_32_contain_32_at_32_least_32_one_32_statement, status);
						local_1 = local_0;
					}
					CAUGHT_local_1 = local_1;
				}
				catch (Exception e) {
					CAUGHT_local_1 = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, CAUGHT_local_1, MymetamodelTables.INT_0).booleanValue();
				local_2 = logDiagnostic;
			}
			return local_2;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueLetBindingNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "ConstraintBlock::UniqueLetBindingNames";
		try {
			/**
			 *
			 * inv UniqueLetBindingNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[1] = self.letBindings->isUnique(Name)
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Two LetBindings cannot share the same name in the same block.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CONSTRAINT_BLOCK___UNIQUE_LET_BINDING_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ List<LetBinding> letBindings = this.getLetBindings();
					final /*@NonInvalid*/ OrderedSetValue BOXED_letBindings = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_LetBinding, letBindings);
					/*@Thrown*/ Accumulator accumulator = ValueUtil.createSetAccumulatorValue(MymetamodelTables.ORD_CLSSid_LetBinding);
					Iterator<Object> ITERATOR__1 = BOXED_letBindings.iterator();
					/*@Thrown*/ boolean status;
					while (true) {
						if (!ITERATOR__1.hasNext()) {
							status = true;
							break;
						}
						/*@NonInvalid*/ LetBinding _1 = (LetBinding)ITERATOR__1.next();
						/**
						 * Name
						 */
						final /*@NonInvalid*/ String Name = _1.getName();
						//
						if (accumulator.includes(Name) == ValueUtil.TRUE_VALUE) {
							status = false;
							break;			// Abort after second find
						}
						else {
							accumulator.add(Name);
						}
					}
					/*@Thrown*/ Object local_1;
					if (status) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Two_32_LetBindings_32_cannot_32_share_32_the_32_same_32_name_32_in_32_the_32_same_32_block, status);
						local_1 = local_0;
					}
					CAUGHT_local_1 = local_1;
				}
				catch (Exception e) {
					CAUGHT_local_1 = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, CAUGHT_local_1, MymetamodelTables.INT_0).booleanValue();
				local_2 = logDiagnostic;
			}
			return local_2;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean MaxOneUnsafeBlock(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "ConstraintBlock::MaxOneUnsafeBlock";
		try {
			/**
			 *
			 * inv MaxOneUnsafeBlock:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[1] = self.unsafeBlocks->size() <= 1
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Only one UnsafeBlock is permitted per ConstraintBlock to enforce auditability.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CONSTRAINT_BLOCK___MAX_ONE_UNSAFE_BLOCK__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ List<UnsafeBlock> unsafeBlocks = this.getUnsafeBlocks();
				final /*@NonInvalid*/ OrderedSetValue BOXED_unsafeBlocks = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_UnsafeBlock, unsafeBlocks);
				final /*@NonInvalid*/ IntegerValue size = CollectionSizeOperation.INSTANCE.evaluate(BOXED_unsafeBlocks);
				final /*@NonInvalid*/ boolean status = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, size, MymetamodelTables.INT_1).booleanValue();
				/*@NonInvalid*/ Object local_1;
				if (status) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Only_32_one_32_UnsafeBlock_32_is_32_permitted_32_per_32_ConstraintBlock_32_to_32_enforce, status);
					local_1 = local_0;
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, local_1, MymetamodelTables.INT_0).booleanValue();
				local_2 = logDiagnostic;
			}
			return local_2;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetCircuit((Circuit)otherEnd, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__COMPARISONS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getComparisons()).basicAdd(otherEnd, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__MUX_EXPRESSIONS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getMuxExpressions()).basicAdd(otherEnd, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__LET_BINDINGS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getLetBindings()).basicAdd(otherEnd, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__UNSAFE_BLOCKS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getUnsafeBlocks()).basicAdd(otherEnd, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getSubCircuitCalls()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT:
				return basicSetCircuit(null, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__COMPARISONS:
				return ((InternalEList<?>)getComparisons()).basicRemove(otherEnd, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__MUX_EXPRESSIONS:
				return ((InternalEList<?>)getMuxExpressions()).basicRemove(otherEnd, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__LET_BINDINGS:
				return ((InternalEList<?>)getLetBindings()).basicRemove(otherEnd, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__UNSAFE_BLOCKS:
				return ((InternalEList<?>)getUnsafeBlocks()).basicRemove(otherEnd, msgs);
			case MymetamodelPackage.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS:
				return ((InternalEList<?>)getSubCircuitCalls()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT:
				return eInternalContainer().eInverseRemove(this, MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK, Circuit.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT:
				return getCircuit();
			case MymetamodelPackage.CONSTRAINT_BLOCK__ORDERED:
				return isOrdered();
			case MymetamodelPackage.CONSTRAINT_BLOCK__COMPARISONS:
				return getComparisons();
			case MymetamodelPackage.CONSTRAINT_BLOCK__MUX_EXPRESSIONS:
				return getMuxExpressions();
			case MymetamodelPackage.CONSTRAINT_BLOCK__LET_BINDINGS:
				return getLetBindings();
			case MymetamodelPackage.CONSTRAINT_BLOCK__UNSAFE_BLOCKS:
				return getUnsafeBlocks();
			case MymetamodelPackage.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS:
				return getSubCircuitCalls();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT:
				setCircuit((Circuit)newValue);
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__ORDERED:
				setOrdered((Boolean)newValue);
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__COMPARISONS:
				getComparisons().clear();
				getComparisons().addAll((Collection<? extends Comparison>)newValue);
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__MUX_EXPRESSIONS:
				getMuxExpressions().clear();
				getMuxExpressions().addAll((Collection<? extends MuxExpression>)newValue);
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__LET_BINDINGS:
				getLetBindings().clear();
				getLetBindings().addAll((Collection<? extends LetBinding>)newValue);
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__UNSAFE_BLOCKS:
				getUnsafeBlocks().clear();
				getUnsafeBlocks().addAll((Collection<? extends UnsafeBlock>)newValue);
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS:
				getSubCircuitCalls().clear();
				getSubCircuitCalls().addAll((Collection<? extends SubCircuitCall>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT:
				setCircuit((Circuit)null);
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__ORDERED:
				setOrdered(ORDERED_EDEFAULT);
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__COMPARISONS:
				getComparisons().clear();
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__MUX_EXPRESSIONS:
				getMuxExpressions().clear();
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__LET_BINDINGS:
				getLetBindings().clear();
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__UNSAFE_BLOCKS:
				getUnsafeBlocks().clear();
				return;
			case MymetamodelPackage.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS:
				getSubCircuitCalls().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT:
				return getCircuit() != null;
			case MymetamodelPackage.CONSTRAINT_BLOCK__ORDERED:
				return ordered != ORDERED_EDEFAULT;
			case MymetamodelPackage.CONSTRAINT_BLOCK__COMPARISONS:
				return comparisons != null && !comparisons.isEmpty();
			case MymetamodelPackage.CONSTRAINT_BLOCK__MUX_EXPRESSIONS:
				return muxExpressions != null && !muxExpressions.isEmpty();
			case MymetamodelPackage.CONSTRAINT_BLOCK__LET_BINDINGS:
				return letBindings != null && !letBindings.isEmpty();
			case MymetamodelPackage.CONSTRAINT_BLOCK__UNSAFE_BLOCKS:
				return unsafeBlocks != null && !unsafeBlocks.isEmpty();
			case MymetamodelPackage.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS:
				return subCircuitCalls != null && !subCircuitCalls.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case MymetamodelPackage.CONSTRAINT_BLOCK___MUST_HAVE_LOGIC__DIAGNOSTICCHAIN_MAP:
				return MustHaveLogic((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CONSTRAINT_BLOCK___UNIQUE_LET_BINDING_NAMES__DIAGNOSTICCHAIN_MAP:
				return UniqueLetBindingNames((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CONSTRAINT_BLOCK___MAX_ONE_UNSAFE_BLOCK__DIAGNOSTICCHAIN_MAP:
				return MaxOneUnsafeBlock((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (Ordered: ");
		result.append(ordered);
		result.append(')');
		return result.toString();
	}

} //ConstraintBlockImpl
