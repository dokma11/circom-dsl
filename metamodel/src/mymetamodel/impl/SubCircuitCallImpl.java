/**
 */
package mymetamodel.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import mymetamodel.Circuit;
import mymetamodel.ConstraintBlock;
import mymetamodel.MymetamodelPackage;
import mymetamodel.MymetamodelTables;
import mymetamodel.SubCircuit;
import mymetamodel.SubCircuitCall;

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

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.classifier.ClassifierAllInstancesOperation;

import org.eclipse.ocl.pivot.library.oclany.OclAnyOclIsKindOfOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringSizeOperation;

import org.eclipse.ocl.pivot.messages.PivotMessages;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;
import org.eclipse.ocl.pivot.values.SetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

import org.eclipse.ocl.pivot.values.TupleValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Sub Circuit Call</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.impl.SubCircuitCallImpl#getTargetName <em>Target Name</em>}</li>
 *   <li>{@link mymetamodel.impl.SubCircuitCallImpl#getConstraintBlock <em>Constraint Block</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SubCircuitCallImpl extends MinimalEObjectImpl.Container implements SubCircuitCall {
	/**
	 * The default value of the '{@link #getTargetName() <em>Target Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetName()
	 * @generated
	 * @ordered
	 */
	protected static final String TARGET_NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTargetName() <em>Target Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetName()
	 * @generated
	 * @ordered
	 */
	protected String targetName = TARGET_NAME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SubCircuitCallImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MymetamodelPackage.Literals.SUB_CIRCUIT_CALL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTargetName() {
		return targetName;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTargetName(String newTargetName) {
		String oldTargetName = targetName;
		targetName = newTargetName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SUB_CIRCUIT_CALL__TARGET_NAME, oldTargetName, targetName));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ConstraintBlock getConstraintBlock() {
		if (eContainerFeatureID() != MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK) return null;
		return (ConstraintBlock)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetConstraintBlock(ConstraintBlock newConstraintBlock, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newConstraintBlock, MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setConstraintBlock(ConstraintBlock newConstraintBlock) {
		if (newConstraintBlock != eInternalContainer() || (eContainerFeatureID() != MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK && newConstraintBlock != null)) {
			if (EcoreUtil.isAncestor(this, newConstraintBlock))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newConstraintBlock != null)
				msgs = ((InternalEObject)newConstraintBlock).eInverseAdd(this, MymetamodelPackage.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS, ConstraintBlock.class, msgs);
			msgs = basicSetConstraintBlock(newConstraintBlock, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK, newConstraintBlock, newConstraintBlock));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean TargetNameMustBeSet(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SubCircuitCall::TargetNameMustBeSet";
		try {
			/**
			 *
			 * inv TargetNameMustBeSet:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.TargetName.oclIsUndefined() and
			 *           self.TargetName.size() > 0
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'SubCircuitCall must specify a target name.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SUB_CIRCUIT_CALL___TARGET_NAME_MUST_BE_SET__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ String TargetName = this.getTargetName();
					final /*@NonInvalid*/ boolean oclIsUndefined = TargetName == null;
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
							if (TargetName == null) {
								throw new InvalidValueException("Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
							}
							final /*@Thrown*/ IntegerValue size = StringSizeOperation.INSTANCE.evaluate(TargetName);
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_SubCircuitCall_32_must_32_specify_32_a_32_target_32_name, status);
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
	public boolean TargetMustExist(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SubCircuitCall::TargetMustExist";
		try {
			/**
			 *
			 * inv TargetMustExist:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.TargetName.oclIsUndefined() implies
			 *           Circuit.allInstances()
			 *           ->select(c | not c.oclIsKindOf(SubCircuit))
			 *           ->exists(root |
			 *             root.subCircuits->exists(s | s.Name = self.TargetName))
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Called sub-circuit does not exist in this circuit.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SUB_CIRCUIT_CALL___TARGET_MUST_EXIST__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ String TargetName = this.getTargetName();
					final /*@NonInvalid*/ boolean oclIsUndefined = TargetName == null;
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
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_exists;
						try {
							final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_mymetamodel_c_c_Circuit_0 = idResolver.getClass(MymetamodelTables.CLSSid_Circuit, null);
							final /*@NonInvalid*/ SetValue allInstances = ClassifierAllInstancesOperation.INSTANCE.evaluate(executor, MymetamodelTables.SET_CLSSid_Circuit, TYP_mymetamodel_c_c_Circuit_0);
							/*@Thrown*/ Accumulator accumulator = ValueUtil.createSetAccumulatorValue(MymetamodelTables.SET_CLSSid_Circuit);
							Iterator<Object> ITERATOR_c = allInstances.iterator();
							/*@Thrown*/ SetValue select;
							while (true) {
								if (!ITERATOR_c.hasNext()) {
									select = accumulator;
									break;
								}
								/*@NonInvalid*/ Circuit c = (Circuit)ITERATOR_c.next();
								/**
								 * not c.oclIsKindOf(SubCircuit)
								 */
								final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_mymetamodel_c_c_SubCircuit_0 = idResolver.getClass(MymetamodelTables.CLSSid_SubCircuit, null);
								final /*@NonInvalid*/ boolean oclIsKindOf = OclAnyOclIsKindOfOperation.INSTANCE.evaluate(executor, c, TYP_mymetamodel_c_c_SubCircuit_0).booleanValue();
								final /*@NonInvalid*/ Boolean not_0;
								if (!oclIsKindOf) {
									not_0 = ValueUtil.TRUE_VALUE;
								}
								else {
									if (oclIsKindOf) {
										not_0 = ValueUtil.FALSE_VALUE;
									}
									else {
										not_0 = null;
									}
								}
								if (not_0 == null) {
									throw new InvalidValueException("Null body for \'Set(T).select(Set.T[?] | Lambda T() : Boolean[1]) : Set(T)\'");
								}
								//
								if (not_0 == ValueUtil.TRUE_VALUE) {
									accumulator.add(c);
								}
							}
							/*@Thrown*/ Object accumulator_0 = ValueUtil.FALSE_VALUE;
							Iterator<Object> ITERATOR_root = select.iterator();
							/*@Thrown*/ Boolean exists;
							while (true) {
								if (!ITERATOR_root.hasNext()) {
									if (accumulator_0 == null) {
										exists = null;
									}
									else if (accumulator_0 == ValueUtil.FALSE_VALUE) {
										exists = ValueUtil.FALSE_VALUE;
									}
									else {
										throw (InvalidValueException)accumulator_0;
									}
									break;
								}
								/*@NonInvalid*/ Circuit root = (Circuit)ITERATOR_root.next();
								/**
								 * root.subCircuits->exists(s | s.Name = self.TargetName)
								 */
								final /*@NonInvalid*/ List<SubCircuit> subCircuits = root.getSubCircuits();
								final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuits = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuit, subCircuits);
								/*@Thrown*/ Object accumulator_1 = ValueUtil.FALSE_VALUE;
								Iterator<Object> ITERATOR_s = BOXED_subCircuits.iterator();
								/*@NonInvalid*/ Boolean exists_0;
								while (true) {
									if (!ITERATOR_s.hasNext()) {
										if (accumulator_1 == ValueUtil.FALSE_VALUE) {
											exists_0 = ValueUtil.FALSE_VALUE;
										}
										else {
											throw (InvalidValueException)accumulator_1;
										}
										break;
									}
									/*@NonInvalid*/ SubCircuit s = (SubCircuit)ITERATOR_s.next();
									/**
									 * s.Name = self.TargetName
									 */
									final /*@NonInvalid*/ String Name = s.getName();
									final /*@NonInvalid*/ boolean eq = (Name != null) ? Name.equals(TargetName) : (TargetName == null);
									//
									if (eq) {					// Normal successful body evaluation result
										exists_0 = ValueUtil.TRUE_VALUE;
										break;														// Stop immediately
									}
									else if (!eq) {				// Normal unsuccessful body evaluation result
										;															// Carry on
									}
									else {															// Impossible badly typed result
										accumulator_1 = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
									}
								}
								//
								if (exists_0 == ValueUtil.TRUE_VALUE) {					// Normal successful body evaluation result
									exists = ValueUtil.TRUE_VALUE;
									break;														// Stop immediately
								}
								else if (exists_0 == ValueUtil.FALSE_VALUE) {				// Normal unsuccessful body evaluation result
									;															// Carry on
								}
								else if (exists_0 == null) {								// Abnormal null body evaluation result
									if (accumulator_0 == ValueUtil.FALSE_VALUE) {
										accumulator_0 = null;										// Cache a null failure
									}
								}
								else {															// Impossible badly typed result
									accumulator_0 = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
								}
							}
							CAUGHT_exists = exists;
						}
						catch (Exception e) {
							CAUGHT_exists = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_exists == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_exists instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_exists;
							}
							if ((not == null) || (CAUGHT_exists == null)) {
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Called_32_sub_m_circuit_32_does_32_not_32_exist_32_in_32_this_32_circuit, status);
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
			case MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK:
				return eInternalContainer().eInverseRemove(this, MymetamodelPackage.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS, ConstraintBlock.class, msgs);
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
			case MymetamodelPackage.SUB_CIRCUIT_CALL__TARGET_NAME:
				return getTargetName();
			case MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.SUB_CIRCUIT_CALL__TARGET_NAME:
				setTargetName((String)newValue);
				return;
			case MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.SUB_CIRCUIT_CALL__TARGET_NAME:
				setTargetName(TARGET_NAME_EDEFAULT);
				return;
			case MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.SUB_CIRCUIT_CALL__TARGET_NAME:
				return TARGET_NAME_EDEFAULT == null ? targetName != null : !TARGET_NAME_EDEFAULT.equals(targetName);
			case MymetamodelPackage.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK:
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
			case MymetamodelPackage.SUB_CIRCUIT_CALL___TARGET_NAME_MUST_BE_SET__DIAGNOSTICCHAIN_MAP:
				return TargetNameMustBeSet((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SUB_CIRCUIT_CALL___TARGET_MUST_EXIST__DIAGNOSTICCHAIN_MAP:
				return TargetMustExist((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(" (TargetName: ");
		result.append(targetName);
		result.append(')');
		return result.toString();
	}

} //SubCircuitCallImpl
