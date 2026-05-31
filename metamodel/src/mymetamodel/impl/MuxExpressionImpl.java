/**
 */
package mymetamodel.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import mymetamodel.Circuit;
import mymetamodel.ConstraintBlock;
import mymetamodel.ESignalType;
import mymetamodel.MuxExpression;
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
 * An implementation of the model object '<em><b>Mux Expression</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.impl.MuxExpressionImpl#getCondition <em>Condition</em>}</li>
 *   <li>{@link mymetamodel.impl.MuxExpressionImpl#getTrueBranch <em>True Branch</em>}</li>
 *   <li>{@link mymetamodel.impl.MuxExpressionImpl#getFalseBranch <em>False Branch</em>}</li>
 *   <li>{@link mymetamodel.impl.MuxExpressionImpl#getConstraintBlock <em>Constraint Block</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MuxExpressionImpl extends MinimalEObjectImpl.Container implements MuxExpression {
	/**
	 * The default value of the '{@link #getCondition() <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCondition()
	 * @generated
	 * @ordered
	 */
	protected static final String CONDITION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCondition() <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCondition()
	 * @generated
	 * @ordered
	 */
	protected String condition = CONDITION_EDEFAULT;

	/**
	 * The default value of the '{@link #getTrueBranch() <em>True Branch</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTrueBranch()
	 * @generated
	 * @ordered
	 */
	protected static final String TRUE_BRANCH_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTrueBranch() <em>True Branch</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTrueBranch()
	 * @generated
	 * @ordered
	 */
	protected String trueBranch = TRUE_BRANCH_EDEFAULT;

	/**
	 * The default value of the '{@link #getFalseBranch() <em>False Branch</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFalseBranch()
	 * @generated
	 * @ordered
	 */
	protected static final String FALSE_BRANCH_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getFalseBranch() <em>False Branch</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFalseBranch()
	 * @generated
	 * @ordered
	 */
	protected String falseBranch = FALSE_BRANCH_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MuxExpressionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MymetamodelPackage.Literals.MUX_EXPRESSION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCondition() {
		return condition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCondition(String newCondition) {
		String oldCondition = condition;
		condition = newCondition;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.MUX_EXPRESSION__CONDITION, oldCondition, condition));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTrueBranch() {
		return trueBranch;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTrueBranch(String newTrueBranch) {
		String oldTrueBranch = trueBranch;
		trueBranch = newTrueBranch;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.MUX_EXPRESSION__TRUE_BRANCH, oldTrueBranch, trueBranch));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getFalseBranch() {
		return falseBranch;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFalseBranch(String newFalseBranch) {
		String oldFalseBranch = falseBranch;
		falseBranch = newFalseBranch;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.MUX_EXPRESSION__FALSE_BRANCH, oldFalseBranch, falseBranch));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ConstraintBlock getConstraintBlock() {
		if (eContainerFeatureID() != MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK) return null;
		return (ConstraintBlock)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetConstraintBlock(ConstraintBlock newConstraintBlock, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newConstraintBlock, MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setConstraintBlock(ConstraintBlock newConstraintBlock) {
		if (newConstraintBlock != eInternalContainer() || (eContainerFeatureID() != MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK && newConstraintBlock != null)) {
			if (EcoreUtil.isAncestor(this, newConstraintBlock))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newConstraintBlock != null)
				msgs = ((InternalEObject)newConstraintBlock).eInverseAdd(this, MymetamodelPackage.CONSTRAINT_BLOCK__MUX_EXPRESSIONS, ConstraintBlock.class, msgs);
			msgs = basicSetConstraintBlock(newConstraintBlock, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK, newConstraintBlock, newConstraintBlock));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean MuxBranchesAreValid(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MuxExpression::MuxBranchesAreValid";
		try {
			/**
			 *
			 * inv MuxBranchesAreValid:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = (
			 *             not self.TrueBranch.oclIsUndefined() implies
			 *             self.constraintBlock.circuit.signals->exists(s | s.Name = self.TrueBranch)
			 *           ) and
			 *           (
			 *             not self.FalseBranch.oclIsUndefined() implies
			 *             self.constraintBlock.circuit.signals->exists(s | s.Name = self.FalseBranch)
			 *           )
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'One or both Mux branches refer to non-existent signals.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.MUX_EXPRESSION___MUX_BRANCHES_ARE_VALID__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					/*@Caught*/ Object CAUGHT_implies;
					try {
						final /*@NonInvalid*/ String TrueBranch_0 = this.getTrueBranch();
						final /*@NonInvalid*/ boolean oclIsUndefined = TrueBranch_0 == null;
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
						final /*@Thrown*/ Boolean implies;
						if (not == ValueUtil.FALSE_VALUE) {
							implies = ValueUtil.TRUE_VALUE;
						}
						else {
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
								 * s.Name = self.TrueBranch
								 */
								final /*@NonInvalid*/ String Name = s.getName();
								final /*@NonInvalid*/ boolean eq = (Name != null) ? Name.equals(TrueBranch_0) : (TrueBranch_0 == null);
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
							if (exists == ValueUtil.TRUE_VALUE) {
								implies = ValueUtil.TRUE_VALUE;
							}
							else {
								if ((not == null) || (exists == null)) {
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
					final /*@Thrown*/ Boolean status;
					if (CAUGHT_implies == ValueUtil.FALSE_VALUE) {
						status = ValueUtil.FALSE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_implies_0;
						try {
							final /*@NonInvalid*/ String FalseBranch_0 = this.getFalseBranch();
							final /*@NonInvalid*/ boolean oclIsUndefined_0 = FalseBranch_0 == null;
							final /*@NonInvalid*/ Boolean not_0;
							if (!oclIsUndefined_0) {
								not_0 = ValueUtil.TRUE_VALUE;
							}
							else {
								if (oclIsUndefined_0) {
									not_0 = ValueUtil.FALSE_VALUE;
								}
								else {
									not_0 = null;
								}
							}
							final /*@Thrown*/ Boolean implies_0;
							if (not_0 == ValueUtil.FALSE_VALUE) {
								implies_0 = ValueUtil.TRUE_VALUE;
							}
							else {
								final /*@NonInvalid*/ ConstraintBlock constraintBlock_0 = this.getConstraintBlock();
								final /*@NonInvalid*/ Circuit circuit_0 = constraintBlock_0.getCircuit();
								final /*@NonInvalid*/ List<Signal> signals_0 = circuit_0.getSignals();
								final /*@NonInvalid*/ OrderedSetValue BOXED_signals_0 = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Signal, signals_0);
								/*@Thrown*/ Object accumulator_0 = ValueUtil.FALSE_VALUE;
								Iterator<Object> ITERATOR_s_0 = BOXED_signals_0.iterator();
								/*@NonInvalid*/ Boolean exists_0;
								while (true) {
									if (!ITERATOR_s_0.hasNext()) {
										if (accumulator_0 == ValueUtil.FALSE_VALUE) {
											exists_0 = ValueUtil.FALSE_VALUE;
										}
										else {
											throw (InvalidValueException)accumulator_0;
										}
										break;
									}
									/*@NonInvalid*/ Signal s_0 = (Signal)ITERATOR_s_0.next();
									/**
									 * s.Name = self.FalseBranch
									 */
									final /*@NonInvalid*/ String Name_0 = s_0.getName();
									final /*@NonInvalid*/ boolean eq_0 = (Name_0 != null) ? Name_0.equals(FalseBranch_0) : (FalseBranch_0 == null);
									//
									if (eq_0) {					// Normal successful body evaluation result
										exists_0 = ValueUtil.TRUE_VALUE;
										break;														// Stop immediately
									}
									else if (!eq_0) {				// Normal unsuccessful body evaluation result
										;															// Carry on
									}
									else {															// Impossible badly typed result
										accumulator_0 = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
									}
								}
								if (exists_0 == ValueUtil.TRUE_VALUE) {
									implies_0 = ValueUtil.TRUE_VALUE;
								}
								else {
									if ((not_0 == null) || (exists_0 == null)) {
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
							status = ValueUtil.FALSE_VALUE;
						}
						else {
							if (CAUGHT_implies instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_implies;
							}
							if (CAUGHT_implies_0 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_implies_0;
							}
							if ((CAUGHT_implies == null) || (CAUGHT_implies_0 == null)) {
								status = null;
							}
							else {
								status = ValueUtil.TRUE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq_1 = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_1) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_One_32_or_32_both_32_Mux_32_branches_32_refer_32_to_32_non_m_existent_32_signals, status);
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
	public boolean MuxConditionMustBeBool(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MuxExpression::MuxConditionMustBeBool";
		try {
			/**
			 *
			 * inv MuxConditionMustBeBool:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = let
			 *             condSig : Signal[1] = self.constraintBlock.circuit.signals->any(s | s.Name = self.Condition)
			 *           in
			 *             not condSig.oclIsUndefined() and condSig.Type = ESignalType::Boolean
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Mux condition must reference a boolean-typed signal.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.MUX_EXPRESSION___MUX_CONDITION_MUST_BE_BOOL__DIAGNOSTICCHAIN_MAP);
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
					/*@NonInvalid*/ Signal condSig;
					while (true) {
						if (!ITERATOR_s.hasNext()) {
							throw new InvalidValueException("Nothing to return for ''any''");
						}
						/*@NonInvalid*/ Signal s = (Signal)ITERATOR_s.next();
						/**
						 * s.Name = self.Condition
						 */
						final /*@NonInvalid*/ String Name = s.getName();
						final /*@NonInvalid*/ String Condition = this.getCondition();
						final /*@NonInvalid*/ boolean eq = (Name != null) ? Name.equals(Condition) : (Condition == null);
						//
						if (eq) {			// Carry on till something found
							condSig = s;
							break;
						}
					}
					final /*@NonInvalid*/ Boolean not = ValueUtil.TRUE_VALUE;
					final /*@Thrown*/ Boolean and;
					if (not == ValueUtil.FALSE_VALUE) {
						and = ValueUtil.FALSE_VALUE;
					}
					else {
						final /*@NonInvalid*/ ESignalType Type = condSig.getType();
						final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type = Type == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type.getName()));
						final /*@NonInvalid*/ boolean eq_0 = BOXED_Type == MymetamodelTables.ELITid_Boolean;
						if (!eq_0) {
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
					final /*@Thrown*/ boolean eq_1 = and == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_1) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Mux_32_condition_32_must_32_reference_32_a_32_boolean_m_typed_32_signal, and);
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
	public boolean MuxConditionMustBeSet(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MuxExpression::MuxConditionMustBeSet";
		try {
			/**
			 *
			 * inv MuxConditionMustBeSet:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.Condition.oclIsUndefined() and
			 *           self.Condition.size() > 0
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Mux condition must be specified.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.MUX_EXPRESSION___MUX_CONDITION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ String Condition = this.getCondition();
					final /*@NonInvalid*/ boolean oclIsUndefined = Condition == null;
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
							if (Condition == null) {
								throw new InvalidValueException("Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
							}
							final /*@Thrown*/ IntegerValue size = StringSizeOperation.INSTANCE.evaluate(Condition);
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Mux_32_condition_32_must_32_be_32_specified, status);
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
	public boolean UsefulMux(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MuxExpression::UsefulMux";
		try {
			/**
			 *
			 * inv UsefulMux:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let status : Boolean[1] = self.TrueBranch <> self.FalseBranch
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Mux branches are identical, making the logic redundant.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.MUX_EXPRESSION___USEFUL_MUX__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ String TrueBranch = this.getTrueBranch();
				final /*@NonInvalid*/ String FalseBranch = this.getFalseBranch();
				final /*@NonInvalid*/ boolean status = (TrueBranch != null) ? !TrueBranch.equals(FalseBranch) : (FalseBranch != null);
				/*@NonInvalid*/ Object local_1;
				if (status) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Mux_32_branches_32_are_32_identical_44_32_making_32_the_32_logic_32_redundant, status);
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
	public boolean MuxBranchesMustBeSet(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MuxExpression::MuxBranchesMustBeSet";
		try {
			/**
			 *
			 * inv MuxBranchesMustBeSet:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.TrueBranch.oclIsUndefined() and
			 *           self.TrueBranch.size() > 0 and
			 *           not self.FalseBranch.oclIsUndefined() and
			 *           self.FalseBranch.size() > 0
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Mux branches must be specified.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.MUX_EXPRESSION___MUX_BRANCHES_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					/*@Caught*/ Object CAUGHT_and_0;
					try {
						/*@Caught*/ Object CAUGHT_and;
						try {
							final /*@NonInvalid*/ String TrueBranch = this.getTrueBranch();
							final /*@NonInvalid*/ boolean oclIsUndefined = TrueBranch == null;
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
								/*@Caught*/ Object CAUGHT_gt;
								try {
									if (TrueBranch == null) {
										throw new InvalidValueException("Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
									}
									final /*@Thrown*/ IntegerValue size = StringSizeOperation.INSTANCE.evaluate(TrueBranch);
									final /*@Thrown*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, size, MymetamodelTables.INT_0).booleanValue();
									CAUGHT_gt = gt;
								}
								catch (Exception e) {
									CAUGHT_gt = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_gt == ValueUtil.FALSE_VALUE) {
									and = ValueUtil.FALSE_VALUE;
								}
								else {
									if (CAUGHT_gt instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_gt;
									}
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
						final /*@Thrown*/ Boolean and_0;
						if (CAUGHT_and == ValueUtil.FALSE_VALUE) {
							and_0 = ValueUtil.FALSE_VALUE;
						}
						else {
							final /*@NonInvalid*/ String FalseBranch = this.getFalseBranch();
							final /*@NonInvalid*/ boolean oclIsUndefined_0 = FalseBranch == null;
							final /*@NonInvalid*/ Boolean not_0;
							if (!oclIsUndefined_0) {
								not_0 = ValueUtil.TRUE_VALUE;
							}
							else {
								if (oclIsUndefined_0) {
									not_0 = ValueUtil.FALSE_VALUE;
								}
								else {
									not_0 = null;
								}
							}
							if (not_0 == ValueUtil.FALSE_VALUE) {
								and_0 = ValueUtil.FALSE_VALUE;
							}
							else {
								if (CAUGHT_and instanceof InvalidValueException) {
									throw (InvalidValueException)CAUGHT_and;
								}
								if ((CAUGHT_and == null) || (not_0 == null)) {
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
					final /*@Thrown*/ Boolean status;
					if (CAUGHT_and_0 == ValueUtil.FALSE_VALUE) {
						status = ValueUtil.FALSE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_gt_0;
						try {
							final /*@NonInvalid*/ String FalseBranch_0 = this.getFalseBranch();
							if (FalseBranch_0 == null) {
								throw new InvalidValueException("Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
							}
							final /*@Thrown*/ IntegerValue size_0 = StringSizeOperation.INSTANCE.evaluate(FalseBranch_0);
							final /*@Thrown*/ boolean gt_0 = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, size_0, MymetamodelTables.INT_0).booleanValue();
							CAUGHT_gt_0 = gt_0;
						}
						catch (Exception e) {
							CAUGHT_gt_0 = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_gt_0 == ValueUtil.FALSE_VALUE) {
							status = ValueUtil.FALSE_VALUE;
						}
						else {
							if (CAUGHT_and_0 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_and_0;
							}
							if (CAUGHT_gt_0 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_gt_0;
							}
							if (CAUGHT_and_0 == null) {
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Mux_32_branches_32_must_32_be_32_specified, status);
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
			case MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK:
				return eInternalContainer().eInverseRemove(this, MymetamodelPackage.CONSTRAINT_BLOCK__MUX_EXPRESSIONS, ConstraintBlock.class, msgs);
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
			case MymetamodelPackage.MUX_EXPRESSION__CONDITION:
				return getCondition();
			case MymetamodelPackage.MUX_EXPRESSION__TRUE_BRANCH:
				return getTrueBranch();
			case MymetamodelPackage.MUX_EXPRESSION__FALSE_BRANCH:
				return getFalseBranch();
			case MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.MUX_EXPRESSION__CONDITION:
				setCondition((String)newValue);
				return;
			case MymetamodelPackage.MUX_EXPRESSION__TRUE_BRANCH:
				setTrueBranch((String)newValue);
				return;
			case MymetamodelPackage.MUX_EXPRESSION__FALSE_BRANCH:
				setFalseBranch((String)newValue);
				return;
			case MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.MUX_EXPRESSION__CONDITION:
				setCondition(CONDITION_EDEFAULT);
				return;
			case MymetamodelPackage.MUX_EXPRESSION__TRUE_BRANCH:
				setTrueBranch(TRUE_BRANCH_EDEFAULT);
				return;
			case MymetamodelPackage.MUX_EXPRESSION__FALSE_BRANCH:
				setFalseBranch(FALSE_BRANCH_EDEFAULT);
				return;
			case MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.MUX_EXPRESSION__CONDITION:
				return CONDITION_EDEFAULT == null ? condition != null : !CONDITION_EDEFAULT.equals(condition);
			case MymetamodelPackage.MUX_EXPRESSION__TRUE_BRANCH:
				return TRUE_BRANCH_EDEFAULT == null ? trueBranch != null : !TRUE_BRANCH_EDEFAULT.equals(trueBranch);
			case MymetamodelPackage.MUX_EXPRESSION__FALSE_BRANCH:
				return FALSE_BRANCH_EDEFAULT == null ? falseBranch != null : !FALSE_BRANCH_EDEFAULT.equals(falseBranch);
			case MymetamodelPackage.MUX_EXPRESSION__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.MUX_EXPRESSION___MUX_BRANCHES_ARE_VALID__DIAGNOSTICCHAIN_MAP:
				return MuxBranchesAreValid((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.MUX_EXPRESSION___MUX_CONDITION_MUST_BE_BOOL__DIAGNOSTICCHAIN_MAP:
				return MuxConditionMustBeBool((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.MUX_EXPRESSION___MUX_CONDITION_MUST_BE_SET__DIAGNOSTICCHAIN_MAP:
				return MuxConditionMustBeSet((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.MUX_EXPRESSION___USEFUL_MUX__DIAGNOSTICCHAIN_MAP:
				return UsefulMux((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.MUX_EXPRESSION___MUX_BRANCHES_MUST_BE_SET__DIAGNOSTICCHAIN_MAP:
				return MuxBranchesMustBeSet((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(" (Condition: ");
		result.append(condition);
		result.append(", TrueBranch: ");
		result.append(trueBranch);
		result.append(", FalseBranch: ");
		result.append(falseBranch);
		result.append(')');
		return result.toString();
	}

} //MuxExpressionImpl
