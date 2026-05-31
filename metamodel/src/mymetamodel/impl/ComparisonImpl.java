/**
 */
package mymetamodel.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import mymetamodel.Circuit;
import mymetamodel.Comparison;
import mymetamodel.ConstraintBlock;
import mymetamodel.EComparisonOperation;
import mymetamodel.ESignalType;
import mymetamodel.MymetamodelPackage;
import mymetamodel.MymetamodelTables;
import mymetamodel.Signal;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EcoreUtil;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.EnumerationLiteralId;
import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringMatchesOperation;
import org.eclipse.ocl.pivot.library.string.StringSizeOperation;

import org.eclipse.ocl.pivot.messages.PivotMessages;

import org.eclipse.ocl.pivot.utilities.ClassUtil;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;
import org.eclipse.ocl.pivot.values.TupleValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Comparison</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.impl.ComparisonImpl#getLhs <em>Lhs</em>}</li>
 *   <li>{@link mymetamodel.impl.ComparisonImpl#getRhs <em>Rhs</em>}</li>
 *   <li>{@link mymetamodel.impl.ComparisonImpl#getOperation <em>Operation</em>}</li>
 *   <li>{@link mymetamodel.impl.ComparisonImpl#getConstraintBlock <em>Constraint Block</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComparisonImpl extends MinimalEObjectImpl.Container implements Comparison {
	/**
	 * The default value of the '{@link #getLhs() <em>Lhs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLhs()
	 * @generated
	 * @ordered
	 */
	protected static final String LHS_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getLhs() <em>Lhs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLhs()
	 * @generated
	 * @ordered
	 */
	protected String lhs = LHS_EDEFAULT;

	/**
	 * The default value of the '{@link #getRhs() <em>Rhs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRhs()
	 * @generated
	 * @ordered
	 */
	protected static final String RHS_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getRhs() <em>Rhs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRhs()
	 * @generated
	 * @ordered
	 */
	protected String rhs = RHS_EDEFAULT;

	/**
	 * The default value of the '{@link #getOperation() <em>Operation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperation()
	 * @generated
	 * @ordered
	 */
	protected static final EComparisonOperation OPERATION_EDEFAULT = EComparisonOperation.EQ;

	/**
	 * The cached value of the '{@link #getOperation() <em>Operation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperation()
	 * @generated
	 * @ordered
	 */
	protected EComparisonOperation operation = OPERATION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComparisonImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MymetamodelPackage.Literals.COMPARISON;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLhs() {
		return lhs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLhs(String newLhs) {
		String oldLhs = lhs;
		lhs = newLhs;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.COMPARISON__LHS, oldLhs, lhs));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRhs() {
		return rhs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRhs(String newRhs) {
		String oldRhs = rhs;
		rhs = newRhs;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.COMPARISON__RHS, oldRhs, rhs));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EComparisonOperation getOperation() {
		return operation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOperation(EComparisonOperation newOperation) {
		EComparisonOperation oldOperation = operation;
		operation = newOperation == null ? OPERATION_EDEFAULT : newOperation;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.COMPARISON__OPERATION, oldOperation, operation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ConstraintBlock getConstraintBlock() {
		if (eContainerFeatureID() != MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK) return null;
		return (ConstraintBlock)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetConstraintBlock(ConstraintBlock newConstraintBlock, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newConstraintBlock, MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setConstraintBlock(ConstraintBlock newConstraintBlock) {
		if (newConstraintBlock != eInternalContainer() || (eContainerFeatureID() != MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK && newConstraintBlock != null)) {
			if (EcoreUtil.isAncestor(this, newConstraintBlock))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newConstraintBlock != null)
				msgs = ((InternalEObject)newConstraintBlock).eInverseAdd(this, MymetamodelPackage.CONSTRAINT_BLOCK__COMPARISONS, ConstraintBlock.class, msgs);
			msgs = basicSetConstraintBlock(newConstraintBlock, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK, newConstraintBlock, newConstraintBlock));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean RhsMustBeValidSignalOrLiteral(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Comparison::RhsMustBeValidSignalOrLiteral";
		try {
			/**
			 *
			 * inv RhsMustBeValidSignalOrLiteral:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.constraintBlock.circuit.signals->exists(s | s.Name = self.Rhs) or
			 *           self.Rhs.matches('[0-9]+')
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'The Right-Hand Side does not match any declared signal.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.COMPARISON___RHS_MUST_BE_VALID_SIGNAL_OR_LITERAL__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ ConstraintBlock constraintBlock = this.getConstraintBlock();
					final /*@NonInvalid*/ Circuit circuit = constraintBlock.getCircuit();
					final /*@NonInvalid*/ List<Signal> signals = circuit.getSignals();
					final /*@NonInvalid*/ OrderedSetValue BOXED_signals = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Signal, signals);
					/*@Thrown*/ Object accumulator = ValueUtil.FALSE_VALUE;
					Iterator<Object> ITERATOR_s = BOXED_signals.iterator();
					/*@NonInvalid*/ Boolean exists;
					while (true) {
						if (!ITERATOR_s.hasNext()) {
							if (accumulator == ValueUtil.FALSE_VALUE) {
								exists = ValueUtil.FALSE_VALUE;
							}
							else {
								throw (InvalidValueException)accumulator;
							}
							break;
						}
						/*@NonInvalid*/ Signal s = (Signal)ITERATOR_s.next();
						/**
						 * s.Name = self.Rhs
						 */
						final /*@NonInvalid*/ String Name = s.getName();
						final /*@NonInvalid*/ String Rhs = this.getRhs();
						final /*@NonInvalid*/ boolean eq = (Name != null) ? Name.equals(Rhs) : (Rhs == null);
						//
						if (eq) {					// Normal successful body evaluation result
							exists = ValueUtil.TRUE_VALUE;
							break;														// Stop immediately
						}
						else if (!eq) {				// Normal unsuccessful body evaluation result
							;															// Carry on
						}
						else {															// Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
						}
					}
					final /*@Thrown*/ Boolean status;
					if (exists == ValueUtil.TRUE_VALUE) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_matches;
						try {
							final /*@NonInvalid*/ String Rhs_0 = this.getRhs();
							if (Rhs_0 == null) {
								throw new InvalidValueException("Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
							}
							final /*@Thrown*/ boolean matches = StringMatchesOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, Rhs_0, MymetamodelTables.STR__91_0_m_9_93_p).booleanValue();
							CAUGHT_matches = matches;
						}
						catch (Exception e) {
							CAUGHT_matches = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_matches == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_matches instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_matches;
							}
							if (exists == null) {
								status = null;
							}
							else {
								status = ValueUtil.FALSE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq_0 = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_0) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_The_32_Right_m_Hand_32_Side_32_does_32_not_32_match_32_any_32_declared_32_signal, status);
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
	public boolean LhsMustBeSet(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Comparison::LhsMustBeSet";
		try {
			/**
			 *
			 * inv LhsMustBeSet:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.Lhs.oclIsUndefined() and
			 *           self.Lhs.size() > 0
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Comparison must have a left-hand side.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.COMPARISON___LHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ String Lhs = this.getLhs();
					final /*@NonInvalid*/ boolean oclIsUndefined = Lhs == null;
					final /*@NonInvalid*/ Boolean not;
					if (!oclIsUndefined) {
						not = ValueUtil.TRUE_VALUE;
					}
					else {
						if (oclIsUndefined) {
							not = ValueUtil.FALSE_VALUE;
						}
						else {
							not = null;
						}
					}
					final /*@Thrown*/ Boolean status;
					if (not == ValueUtil.FALSE_VALUE) {
						status = ValueUtil.FALSE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_gt;
						try {
							if (Lhs == null) {
								throw new InvalidValueException("Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
							}
							final /*@Thrown*/ IntegerValue size = StringSizeOperation.INSTANCE.evaluate(Lhs);
							final /*@Thrown*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, size, MymetamodelTables.INT_0).booleanValue();
							CAUGHT_gt = gt;
						}
						catch (Exception e) {
							CAUGHT_gt = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_gt == ValueUtil.FALSE_VALUE) {
							status = ValueUtil.FALSE_VALUE;
						}
						else {
							if (CAUGHT_gt instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_gt;
							}
							if (not == null) {
								status = null;
							}
							else {
								status = ValueUtil.TRUE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Comparison_32_must_32_have_32_a_32_left_m_hand_32_side, status);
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
	public boolean LhsMustBeValidSignal(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Comparison::LhsMustBeValidSignal";
		try {
			/**
			 *
			 * inv LhsMustBeValidSignal:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.constraintBlock.circuit.signals->exists(s | s.Name = self.Lhs) or
			 *           self.Lhs.matches('[0-9]+')
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'The Left-Hand Side name does not match any declared signal.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.COMPARISON___LHS_MUST_BE_VALID_SIGNAL__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ ConstraintBlock constraintBlock = this.getConstraintBlock();
					final /*@NonInvalid*/ Circuit circuit = constraintBlock.getCircuit();
					final /*@NonInvalid*/ List<Signal> signals = circuit.getSignals();
					final /*@NonInvalid*/ OrderedSetValue BOXED_signals = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Signal, signals);
					/*@Thrown*/ Object accumulator = ValueUtil.FALSE_VALUE;
					Iterator<Object> ITERATOR_s = BOXED_signals.iterator();
					/*@NonInvalid*/ Boolean exists;
					while (true) {
						if (!ITERATOR_s.hasNext()) {
							if (accumulator == ValueUtil.FALSE_VALUE) {
								exists = ValueUtil.FALSE_VALUE;
							}
							else {
								throw (InvalidValueException)accumulator;
							}
							break;
						}
						/*@NonInvalid*/ Signal s = (Signal)ITERATOR_s.next();
						/**
						 * s.Name = self.Lhs
						 */
						final /*@NonInvalid*/ String Name = s.getName();
						final /*@NonInvalid*/ String Lhs = this.getLhs();
						final /*@NonInvalid*/ boolean eq = (Name != null) ? Name.equals(Lhs) : (Lhs == null);
						//
						if (eq) {					// Normal successful body evaluation result
							exists = ValueUtil.TRUE_VALUE;
							break;														// Stop immediately
						}
						else if (!eq) {				// Normal unsuccessful body evaluation result
							;															// Carry on
						}
						else {															// Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
						}
					}
					final /*@Thrown*/ Boolean status;
					if (exists == ValueUtil.TRUE_VALUE) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_matches;
						try {
							final /*@NonInvalid*/ String Lhs_0 = this.getLhs();
							if (Lhs_0 == null) {
								throw new InvalidValueException("Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
							}
							final /*@Thrown*/ boolean matches = StringMatchesOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, Lhs_0, MymetamodelTables.STR__91_0_m_9_93_p).booleanValue();
							CAUGHT_matches = matches;
						}
						catch (Exception e) {
							CAUGHT_matches = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_matches == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_matches instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_matches;
							}
							if (exists == null) {
								status = null;
							}
							else {
								status = ValueUtil.FALSE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq_0 = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_0) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_The_32_Left_m_Hand_32_Side_32_name_32_does_32_not_32_match_32_any_32_declared_32_signal, status);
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
	public boolean NonEqualityRequiresTypedSignal(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Comparison::NonEqualityRequiresTypedSignal";
		try {
			/**
			 *
			 * inv NonEqualityRequiresTypedSignal:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.Operation.oclIsUndefined() and self.Operation <> EComparisonOperation::eq implies
			 *           let
			 *             leftSig : Signal[1] = self.constraintBlock.circuit.signals->any(s | s.Name = self.Lhs)
			 *           in
			 *             let
			 *               rightSig : Signal[1] = self.constraintBlock.circuit.signals->any(s | s.Name = self.Rhs)
			 *             in
			 *               (
			 *                 not leftSig.oclIsUndefined() implies leftSig.Type <> ESignalType::Field
			 *               ) and
			 *               (
			 *                 not rightSig.oclIsUndefined() implies rightSig.Type <> ESignalType::Field
			 *               )
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Ordering comparisons require non-Field type.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.COMPARISON___NON_EQUALITY_REQUIRES_TYPED_SIGNAL__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					/*@Caught*/ Object CAUGHT_and;
					try {
						final /*@NonInvalid*/ EComparisonOperation Operation_0 = this.getOperation();
						final /*@NonInvalid*/ boolean oclIsUndefined = Operation_0 == null;
						final /*@NonInvalid*/ Boolean not;
						if (!oclIsUndefined) {
							not = ValueUtil.TRUE_VALUE;
						}
						else {
							if (oclIsUndefined) {
								not = ValueUtil.FALSE_VALUE;
							}
							else {
								not = null;
							}
						}
						final /*@Thrown*/ Boolean and;
						if (not == ValueUtil.FALSE_VALUE) {
							and = ValueUtil.FALSE_VALUE;
						}
						else {
							final /*@NonInvalid*/ EnumerationLiteralId BOXED_Operation_0 = Operation_0 == null ? null : MymetamodelTables.ENUMid_EComparisonOperation.getEnumerationLiteralId(ClassUtil.nonNullState(Operation_0.getName()));
							final /*@NonInvalid*/ boolean ne = BOXED_Operation_0 != MymetamodelTables.ELITid_eq;
							if (!ne) {
								and = ValueUtil.FALSE_VALUE;
							}
							else {
								if (not == null) {
									and = null;
								}
								else {
									and = ValueUtil.TRUE_VALUE;
								}
							}
						}
						CAUGHT_and = and;
					}
					catch (Exception e) {
						CAUGHT_and = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean status;
					if (CAUGHT_and == ValueUtil.FALSE_VALUE) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_and_0;
						try {
							final /*@NonInvalid*/ ConstraintBlock constraintBlock = this.getConstraintBlock();
							final /*@NonInvalid*/ Circuit circuit = constraintBlock.getCircuit();
							final /*@NonInvalid*/ List<Signal> signals = circuit.getSignals();
							final /*@NonInvalid*/ OrderedSetValue BOXED_signals = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Signal, signals);
							Iterator<Object> ITERATOR_s = BOXED_signals.iterator();
							/*@NonInvalid*/ Signal leftSig;
							while (true) {
								if (!ITERATOR_s.hasNext()) {
									throw new InvalidValueException("Nothing to return for ''any''");
								}
								/*@NonInvalid*/ Signal s = (Signal)ITERATOR_s.next();
								/**
								 * s.Name = self.Lhs
								 */
								final /*@NonInvalid*/ String Name = s.getName();
								final /*@NonInvalid*/ String Lhs = this.getLhs();
								final /*@NonInvalid*/ boolean eq = (Name != null) ? Name.equals(Lhs) : (Lhs == null);
								//
								if (eq) {			// Carry on till something found
									leftSig = s;
									break;
								}
							}
							Iterator<Object> ITERATOR_s_0 = BOXED_signals.iterator();
							/*@NonInvalid*/ Signal rightSig;
							while (true) {
								if (!ITERATOR_s_0.hasNext()) {
									throw new InvalidValueException("Nothing to return for ''any''");
								}
								/*@NonInvalid*/ Signal s_0 = (Signal)ITERATOR_s_0.next();
								/**
								 * s.Name = self.Rhs
								 */
								final /*@NonInvalid*/ String Name_0 = s_0.getName();
								final /*@NonInvalid*/ String Rhs = this.getRhs();
								final /*@NonInvalid*/ boolean eq_0 = (Name_0 != null) ? Name_0.equals(Rhs) : (Rhs == null);
								//
								if (eq_0) {			// Carry on till something found
									rightSig = s_0;
									break;
								}
							}
							/*@Caught*/ Object CAUGHT_implies;
							try {
								final /*@NonInvalid*/ Boolean not_0 = ValueUtil.TRUE_VALUE;
								final /*@Thrown*/ Boolean implies;
								if (not_0 == ValueUtil.FALSE_VALUE) {
									implies = ValueUtil.TRUE_VALUE;
								}
								else {
									final /*@NonInvalid*/ ESignalType Type = leftSig.getType();
									final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type = Type == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type.getName()));
									final /*@NonInvalid*/ boolean ne_0 = BOXED_Type != MymetamodelTables.ELITid_Field;
									if (ne_0) {
										implies = ValueUtil.TRUE_VALUE;
									}
									else {
										if (not_0 == null) {
											implies = null;
										}
										else {
											implies = ValueUtil.FALSE_VALUE;
										}
									}
								}
								CAUGHT_implies = implies;
							}
							catch (Exception e) {
								CAUGHT_implies = ValueUtil.createInvalidValue(e);
							}
							final /*@Thrown*/ Boolean and_0;
							if (CAUGHT_implies == ValueUtil.FALSE_VALUE) {
								and_0 = ValueUtil.FALSE_VALUE;
							}
							else {
								/*@Caught*/ Object CAUGHT_implies_0;
								try {
									final /*@NonInvalid*/ Boolean not_1 = ValueUtil.TRUE_VALUE;
									final /*@Thrown*/ Boolean implies_0;
									if (not_1 == ValueUtil.FALSE_VALUE) {
										implies_0 = ValueUtil.TRUE_VALUE;
									}
									else {
										final /*@NonInvalid*/ ESignalType Type_0 = rightSig.getType();
										final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type_0 = Type_0 == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type_0.getName()));
										final /*@NonInvalid*/ boolean ne_1 = BOXED_Type_0 != MymetamodelTables.ELITid_Field;
										if (ne_1) {
											implies_0 = ValueUtil.TRUE_VALUE;
										}
										else {
											if (not_1 == null) {
												implies_0 = null;
											}
											else {
												implies_0 = ValueUtil.FALSE_VALUE;
											}
										}
									}
									CAUGHT_implies_0 = implies_0;
								}
								catch (Exception e) {
									CAUGHT_implies_0 = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_implies_0 == ValueUtil.FALSE_VALUE) {
									and_0 = ValueUtil.FALSE_VALUE;
								}
								else {
									if (CAUGHT_implies instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_implies;
									}
									if (CAUGHT_implies_0 instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_implies_0;
									}
									if ((CAUGHT_implies == null) || (CAUGHT_implies_0 == null)) {
										and_0 = null;
									}
									else {
										and_0 = ValueUtil.TRUE_VALUE;
									}
								}
							}
							CAUGHT_and_0 = and_0;
						}
						catch (Exception e) {
							CAUGHT_and_0 = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_and_0 == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_and instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_and;
							}
							if (CAUGHT_and_0 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_and_0;
							}
							if ((CAUGHT_and == null) || (CAUGHT_and_0 == null)) {
								status = null;
							}
							else {
								status = ValueUtil.FALSE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq_1 = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_1) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Ordering_32_comparisons_32_require_32_non_m_Field_32_type, status);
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
	public boolean RhsMustBeSet(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Comparison::RhsMustBeSet";
		try {
			/**
			 *
			 * inv RhsMustBeSet:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.Rhs.oclIsUndefined() and
			 *           self.Rhs.size() > 0
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Comparison must have a right-hand side.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.COMPARISON___RHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ String Rhs = this.getRhs();
					final /*@NonInvalid*/ boolean oclIsUndefined = Rhs == null;
					final /*@NonInvalid*/ Boolean not;
					if (!oclIsUndefined) {
						not = ValueUtil.TRUE_VALUE;
					}
					else {
						if (oclIsUndefined) {
							not = ValueUtil.FALSE_VALUE;
						}
						else {
							not = null;
						}
					}
					final /*@Thrown*/ Boolean status;
					if (not == ValueUtil.FALSE_VALUE) {
						status = ValueUtil.FALSE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_gt;
						try {
							if (Rhs == null) {
								throw new InvalidValueException("Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
							}
							final /*@Thrown*/ IntegerValue size = StringSizeOperation.INSTANCE.evaluate(Rhs);
							final /*@Thrown*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, size, MymetamodelTables.INT_0).booleanValue();
							CAUGHT_gt = gt;
						}
						catch (Exception e) {
							CAUGHT_gt = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_gt == ValueUtil.FALSE_VALUE) {
							status = ValueUtil.FALSE_VALUE;
						}
						else {
							if (CAUGHT_gt instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_gt;
							}
							if (not == null) {
								status = null;
							}
							else {
								status = ValueUtil.TRUE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Comparison_32_must_32_have_32_a_32_right_m_hand_32_side, status);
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
	public boolean OperationMustBeSet(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Comparison::OperationMustBeSet";
		try {
			/**
			 *
			 * inv OperationMustBeSet:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.Operation.oclIsUndefined()
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Comparison must have an operation specified.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.COMPARISON___OPERATION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ EComparisonOperation Operation = this.getOperation();
				final /*@NonInvalid*/ boolean oclIsUndefined = Operation == null;
				final /*@NonInvalid*/ Boolean status;
				if (!oclIsUndefined) {
					status = ValueUtil.TRUE_VALUE;
				}
				else {
					if (oclIsUndefined) {
						status = ValueUtil.FALSE_VALUE;
					}
					else {
						status = null;
					}
				}
				final /*@NonInvalid*/ boolean eq = status == Boolean.TRUE;
				/*@NonInvalid*/ Object local_1;
				if (eq) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Comparison_32_must_32_have_32_an_32_operation_32_specified, status);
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
	@Override
	public boolean SameTypeComparison(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Comparison::SameTypeComparison";
		try {
			/**
			 *
			 * inv SameTypeComparison:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = let
			 *             leftSig : Signal[1] = self.constraintBlock.circuit.signals->any(s | s.Name = self.Lhs)
			 *           in
			 *             let
			 *               rightSig : Signal[1] = self.constraintBlock.circuit.signals->any(s | s.Name = self.Rhs)
			 *             in
			 *               not leftSig.oclIsUndefined() and
			 *               not rightSig.oclIsUndefined() implies leftSig.Type = rightSig.Type
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Incompatible types: cannot compare signals of different bit-widths or types.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.COMPARISON___SAME_TYPE_COMPARISON__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ ConstraintBlock constraintBlock = this.getConstraintBlock();
					final /*@NonInvalid*/ Circuit circuit = constraintBlock.getCircuit();
					final /*@NonInvalid*/ List<Signal> signals = circuit.getSignals();
					final /*@NonInvalid*/ OrderedSetValue BOXED_signals = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Signal, signals);
					Iterator<Object> ITERATOR_s = BOXED_signals.iterator();
					/*@NonInvalid*/ Signal leftSig;
					while (true) {
						if (!ITERATOR_s.hasNext()) {
							throw new InvalidValueException("Nothing to return for ''any''");
						}
						/*@NonInvalid*/ Signal s = (Signal)ITERATOR_s.next();
						/**
						 * s.Name = self.Lhs
						 */
						final /*@NonInvalid*/ String Name = s.getName();
						final /*@NonInvalid*/ String Lhs = this.getLhs();
						final /*@NonInvalid*/ boolean eq = (Name != null) ? Name.equals(Lhs) : (Lhs == null);
						//
						if (eq) {			// Carry on till something found
							leftSig = s;
							break;
						}
					}
					Iterator<Object> ITERATOR_s_0 = BOXED_signals.iterator();
					/*@NonInvalid*/ Signal rightSig;
					while (true) {
						if (!ITERATOR_s_0.hasNext()) {
							throw new InvalidValueException("Nothing to return for ''any''");
						}
						/*@NonInvalid*/ Signal s_0 = (Signal)ITERATOR_s_0.next();
						/**
						 * s.Name = self.Rhs
						 */
						final /*@NonInvalid*/ String Name_0 = s_0.getName();
						final /*@NonInvalid*/ String Rhs = this.getRhs();
						final /*@NonInvalid*/ boolean eq_0 = (Name_0 != null) ? Name_0.equals(Rhs) : (Rhs == null);
						//
						if (eq_0) {			// Carry on till something found
							rightSig = s_0;
							break;
						}
					}
					/*@Caught*/ Object CAUGHT_and;
					try {
						final /*@NonInvalid*/ Boolean not_0 = ValueUtil.TRUE_VALUE;
						final /*@Thrown*/ Boolean and;
						if (not_0 == ValueUtil.FALSE_VALUE) {
							and = ValueUtil.FALSE_VALUE;
						}
						else {
							if (not_0 == ValueUtil.FALSE_VALUE) {
								and = ValueUtil.FALSE_VALUE;
							}
							else {
								if ((not_0 == null) || (not_0 == null)) {
									and = null;
								}
								else {
									and = ValueUtil.TRUE_VALUE;
								}
							}
						}
						CAUGHT_and = and;
					}
					catch (Exception e) {
						CAUGHT_and = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean implies;
					if (CAUGHT_and == ValueUtil.FALSE_VALUE) {
						implies = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@NonInvalid*/ ESignalType Type = leftSig.getType();
						final /*@NonInvalid*/ ESignalType Type_0 = rightSig.getType();
						final /*@NonInvalid*/ boolean eq_1 = (Type != null) ? Type.equals(Type_0) : (Type_0 == null);
						if (eq_1) {
							implies = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_and instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_and;
							}
							if (CAUGHT_and == null) {
								implies = null;
							}
							else {
								implies = ValueUtil.FALSE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq_2 = implies == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_2) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Incompatible_32_types_c_32_cannot_32_compare_32_signals_32_of_32_different_32_bit_m_widt, implies);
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
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetConstraintBlock((ConstraintBlock)otherEnd, msgs);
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
			case MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK:
				return basicSetConstraintBlock(null, msgs);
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
			case MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK:
				return eInternalContainer().eInverseRemove(this, MymetamodelPackage.CONSTRAINT_BLOCK__COMPARISONS, ConstraintBlock.class, msgs);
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
			case MymetamodelPackage.COMPARISON__LHS:
				return getLhs();
			case MymetamodelPackage.COMPARISON__RHS:
				return getRhs();
			case MymetamodelPackage.COMPARISON__OPERATION:
				return getOperation();
			case MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK:
				return getConstraintBlock();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case MymetamodelPackage.COMPARISON__LHS:
				setLhs((String)newValue);
				return;
			case MymetamodelPackage.COMPARISON__RHS:
				setRhs((String)newValue);
				return;
			case MymetamodelPackage.COMPARISON__OPERATION:
				setOperation((EComparisonOperation)newValue);
				return;
			case MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK:
				setConstraintBlock((ConstraintBlock)newValue);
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
			case MymetamodelPackage.COMPARISON__LHS:
				setLhs(LHS_EDEFAULT);
				return;
			case MymetamodelPackage.COMPARISON__RHS:
				setRhs(RHS_EDEFAULT);
				return;
			case MymetamodelPackage.COMPARISON__OPERATION:
				setOperation(OPERATION_EDEFAULT);
				return;
			case MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK:
				setConstraintBlock((ConstraintBlock)null);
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
			case MymetamodelPackage.COMPARISON__LHS:
				return LHS_EDEFAULT == null ? lhs != null : !LHS_EDEFAULT.equals(lhs);
			case MymetamodelPackage.COMPARISON__RHS:
				return RHS_EDEFAULT == null ? rhs != null : !RHS_EDEFAULT.equals(rhs);
			case MymetamodelPackage.COMPARISON__OPERATION:
				return operation != OPERATION_EDEFAULT;
			case MymetamodelPackage.COMPARISON__CONSTRAINT_BLOCK:
				return getConstraintBlock() != null;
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
			case MymetamodelPackage.COMPARISON___RHS_MUST_BE_VALID_SIGNAL_OR_LITERAL__DIAGNOSTICCHAIN_MAP:
				return RhsMustBeValidSignalOrLiteral((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.COMPARISON___LHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP:
				return LhsMustBeSet((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.COMPARISON___LHS_MUST_BE_VALID_SIGNAL__DIAGNOSTICCHAIN_MAP:
				return LhsMustBeValidSignal((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.COMPARISON___NON_EQUALITY_REQUIRES_TYPED_SIGNAL__DIAGNOSTICCHAIN_MAP:
				return NonEqualityRequiresTypedSignal((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.COMPARISON___RHS_MUST_BE_SET__DIAGNOSTICCHAIN_MAP:
				return RhsMustBeSet((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.COMPARISON___OPERATION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP:
				return OperationMustBeSet((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.COMPARISON___SAME_TYPE_COMPARISON__DIAGNOSTICCHAIN_MAP:
				return SameTypeComparison((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(" (Lhs: ");
		result.append(lhs);
		result.append(", Rhs: ");
		result.append(rhs);
		result.append(", Operation: ");
		result.append(operation);
		result.append(')');
		return result.toString();
	}

} //ComparisonImpl
