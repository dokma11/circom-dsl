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

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.classifier.ClassifierAllInstancesOperation;

import org.eclipse.ocl.pivot.library.collection.CollectionFlattenOperation;
import org.eclipse.ocl.pivot.library.collection.CollectionIsEmptyOperation;

import org.eclipse.ocl.pivot.library.oclany.OclAnyOclIsKindOfOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.messages.PivotMessages;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.BagValue;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;
import org.eclipse.ocl.pivot.values.SetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

import org.eclipse.ocl.pivot.values.TupleValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Sub Circuit</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class SubCircuitImpl extends CircuitImpl implements SubCircuit {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SubCircuitImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MymetamodelPackage.Literals.SUB_CIRCUIT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean SubCircuitCannotContainSubCircuits(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SubCircuit::SubCircuitCannotContainSubCircuits";
		try {
			/**
			 *
			 * inv SubCircuitCannotContainSubCircuits:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[1] = self.subCircuits->isEmpty()
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Sub-circuits cannot define nested sub-circuits.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CONTAIN_SUB_CIRCUITS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ List<SubCircuit> subCircuits = this.getSubCircuits();
				final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuits = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuit, subCircuits);
				final /*@NonInvalid*/ boolean status = CollectionIsEmptyOperation.INSTANCE.evaluate(BOXED_subCircuits).booleanValue();
				/*@NonInvalid*/ Object local_1;
				if (status) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Sub_m_circuits_32_cannot_32_define_32_nested_32_sub_m_circuits, status);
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
	public boolean SubCircuitCannotCallItself(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SubCircuit::SubCircuitCannotCallItself";
		try {
			/**
			 *
			 * inv SubCircuitCannotCallItself:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.constraintBlock.subCircuitCalls->forAll(call | call.TargetName <> self.Name)
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'A sub-circuit cannot call itself recursively.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CALL_ITSELF__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ ConstraintBlock constraintBlock = this.getConstraintBlock();
				final /*@NonInvalid*/ List<SubCircuitCall> subCircuitCalls = constraintBlock.getSubCircuitCalls();
				final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuitCalls = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuitCall, subCircuitCalls);
				/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
				Iterator<Object> ITERATOR_call = BOXED_subCircuitCalls.iterator();
				/*@NonInvalid*/ Boolean status;
				while (true) {
					if (!ITERATOR_call.hasNext()) {
						if (accumulator == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							throw (InvalidValueException)accumulator;
						}
						break;
					}
					/*@NonInvalid*/ SubCircuitCall call = (SubCircuitCall)ITERATOR_call.next();
					/**
					 * call.TargetName <> self.Name
					 */
					final /*@NonInvalid*/ String TargetName = call.getTargetName();
					final /*@NonInvalid*/ String Name = this.getName();
					final /*@NonInvalid*/ boolean ne = (TargetName != null) ? !TargetName.equals(Name) : (Name != null);
					//
					if (!ne) {					// Normal unsuccessful body evaluation result
						status = ValueUtil.FALSE_VALUE;
						break;														// Stop immediately
					}
					else if (ne) {				// Normal successful body evaluation result
						;															// Carry on
					}
					else {															// Impossible badly typed result
						accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
					}
				}
				final /*@NonInvalid*/ boolean eq = status == Boolean.TRUE;
				/*@NonInvalid*/ Object local_1;
				if (eq) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_A_32_sub_m_circuit_32_cannot_32_call_32_itself_32_recursively, status);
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
	public boolean NoMutualRecursion(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SubCircuit::NoMutualRecursion";
		try {
			/**
			 *
			 * inv NoMutualRecursion:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.subCircuits->forAll(s |
			 *             s.subCircuits->forAll(ss | ss <> self))
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Circular sub-circuit references are forbidden.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SUB_CIRCUIT___NO_MUTUAL_RECURSION__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ List<SubCircuit> subCircuits = this.getSubCircuits();
					final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuits = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuit, subCircuits);
					/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
					Iterator<Object> ITERATOR_s = BOXED_subCircuits.iterator();
					/*@Thrown*/ Boolean status;
					while (true) {
						if (!ITERATOR_s.hasNext()) {
							if (accumulator == null) {
								status = null;
							}
							else if (accumulator == ValueUtil.TRUE_VALUE) {
								status = ValueUtil.TRUE_VALUE;
							}
							else {
								throw (InvalidValueException)accumulator;
							}
							break;
						}
						/*@NonInvalid*/ SubCircuit s = (SubCircuit)ITERATOR_s.next();
						/**
						 * s.subCircuits->forAll(ss | ss <> self)
						 */
						final /*@NonInvalid*/ List<SubCircuit> subCircuits_0 = s.getSubCircuits();
						final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuits_0 = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuit, subCircuits_0);
						/*@Thrown*/ Object accumulator_0 = ValueUtil.TRUE_VALUE;
						Iterator<Object> ITERATOR_ss = BOXED_subCircuits_0.iterator();
						/*@NonInvalid*/ Boolean forAll;
						while (true) {
							if (!ITERATOR_ss.hasNext()) {
								if (accumulator_0 == ValueUtil.TRUE_VALUE) {
									forAll = ValueUtil.TRUE_VALUE;
								}
								else {
									throw (InvalidValueException)accumulator_0;
								}
								break;
							}
							/*@NonInvalid*/ SubCircuit ss = (SubCircuit)ITERATOR_ss.next();
							/**
							 * ss <> self
							 */
							final /*@NonInvalid*/ boolean ne = !ss.equals(this);
							//
							if (!ne) {					// Normal unsuccessful body evaluation result
								forAll = ValueUtil.FALSE_VALUE;
								break;														// Stop immediately
							}
							else if (ne) {				// Normal successful body evaluation result
								;															// Carry on
							}
							else {															// Impossible badly typed result
								accumulator_0 = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
							}
						}
						//
						if (forAll == ValueUtil.FALSE_VALUE) {					// Normal unsuccessful body evaluation result
							status = ValueUtil.FALSE_VALUE;
							break;														// Stop immediately
						}
						else if (forAll == ValueUtil.TRUE_VALUE) {				// Normal successful body evaluation result
							;															// Carry on
						}
						else if (forAll == null) {								// Abnormal null body evaluation result
							if (accumulator == ValueUtil.TRUE_VALUE) {
								accumulator = null;										// Cache a null failure
							}
						}
						else {															// Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
						}
					}
					final /*@Thrown*/ boolean eq = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Circular_32_sub_m_circuit_32_references_32_are_32_forbidden, status);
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
	public boolean NoIndirectRecursion(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SubCircuit::NoIndirectRecursion";
		try {
			/**
			 *
			 * inv NoIndirectRecursion:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.constraintBlock.subCircuitCalls->forAll(call |
			 *             let
			 *               target : SubCircuit[1] = Circuit.allInstances()
			 *               ->select(c | not c.oclIsKindOf(SubCircuit))
			 *               ->collect(root | root.subCircuits)
			 *               ->flatten()
			 *               ->any(s | s.Name = call.TargetName)
			 *             in
			 *               not target.oclIsUndefined() implies
			 *               target.constraintBlock.subCircuitCalls->forAll(nestedCall | nestedCall.TargetName <> self.Name))
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Indirect recursive sub-circuit calls are forbidden.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SUB_CIRCUIT___NO_INDIRECT_RECURSION__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ ConstraintBlock constraintBlock = this.getConstraintBlock();
					final /*@NonInvalid*/ List<SubCircuitCall> subCircuitCalls = constraintBlock.getSubCircuitCalls();
					final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuitCalls = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuitCall, subCircuitCalls);
					/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
					Iterator<Object> ITERATOR_call = BOXED_subCircuitCalls.iterator();
					/*@Thrown*/ Boolean status;
					while (true) {
						if (!ITERATOR_call.hasNext()) {
							if (accumulator == null) {
								status = null;
							}
							else if (accumulator == ValueUtil.TRUE_VALUE) {
								status = ValueUtil.TRUE_VALUE;
							}
							else {
								throw (InvalidValueException)accumulator;
							}
							break;
						}
						/*@NonInvalid*/ SubCircuitCall call = (SubCircuitCall)ITERATOR_call.next();
						/**
						 *
						 * let
						 *   target : SubCircuit[1] = Circuit.allInstances()
						 *   ->select(c | not c.oclIsKindOf(SubCircuit))
						 *   ->collect(root | root.subCircuits)
						 *   ->flatten()
						 *   ->any(s | s.Name = call.TargetName)
						 * in
						 *   not target.oclIsUndefined() implies
						 *   target.constraintBlock.subCircuitCalls->forAll(nestedCall | nestedCall.TargetName <> self.Name)
						 */
						/*@Caught*/ Object CAUGHT_implies;
						try {
							/*@Caught*/ Object CAUGHT_target;
							try {
								final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_mymetamodel_c_c_Circuit_0 = idResolver.getClass(MymetamodelTables.CLSSid_Circuit, null);
								final /*@NonInvalid*/ SetValue allInstances = ClassifierAllInstancesOperation.INSTANCE.evaluate(executor, MymetamodelTables.SET_CLSSid_Circuit, TYP_mymetamodel_c_c_Circuit_0);
								/*@Thrown*/ Accumulator accumulator_0 = ValueUtil.createSetAccumulatorValue(MymetamodelTables.SET_CLSSid_Circuit);
								Iterator<Object> ITERATOR_c = allInstances.iterator();
								/*@Thrown*/ SetValue select;
								while (true) {
									if (!ITERATOR_c.hasNext()) {
										select = accumulator_0;
										break;
									}
									/*@NonInvalid*/ Circuit c = (Circuit)ITERATOR_c.next();
									/**
									 * not c.oclIsKindOf(SubCircuit)
									 */
									final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_mymetamodel_c_c_SubCircuit_0 = idResolver.getClass(MymetamodelTables.CLSSid_SubCircuit, null);
									final /*@NonInvalid*/ boolean oclIsKindOf = OclAnyOclIsKindOfOperation.INSTANCE.evaluate(executor, c, TYP_mymetamodel_c_c_SubCircuit_0).booleanValue();
									final /*@NonInvalid*/ Boolean not;
									if (!oclIsKindOf) {
										not = ValueUtil.TRUE_VALUE;
									}
									else {
										if (oclIsKindOf) {
											not = ValueUtil.FALSE_VALUE;
										}
										else {
											not = null;
										}
									}
									if (not == null) {
										throw new InvalidValueException("Null body for \'Set(T).select(Set.T[?] | Lambda T() : Boolean[1]) : Set(T)\'");
									}
									//
									if (not == ValueUtil.TRUE_VALUE) {
										accumulator_0.add(c);
									}
								}
								/*@Thrown*/ org.eclipse.ocl.pivot.values.BagValue.Accumulator accumulator_1 = ValueUtil.createBagAccumulatorValue(MymetamodelTables.BAG_CLSSid_SubCircuit);
								Iterator<Object> ITERATOR_root = select.iterator();
								/*@Thrown*/ BagValue collect;
								while (true) {
									if (!ITERATOR_root.hasNext()) {
										collect = accumulator_1;
										break;
									}
									/*@NonInvalid*/ Circuit root = (Circuit)ITERATOR_root.next();
									/**
									 * root.subCircuits
									 */
									final /*@NonInvalid*/ List<SubCircuit> subCircuits = root.getSubCircuits();
									final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuits = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuit, subCircuits);
									//
									for (Object value : BOXED_subCircuits.flatten().getElements()) {
										accumulator_1.add(value);
									}
								}
								final /*@Thrown*/ BagValue flatten = (BagValue)CollectionFlattenOperation.INSTANCE.evaluate(collect);
								Iterator<Object> ITERATOR_s = flatten.iterator();
								/*@Thrown*/ SubCircuit target;
								while (true) {
									if (!ITERATOR_s.hasNext()) {
										throw new InvalidValueException("Nothing to return for ''any''");
									}
									/*@NonInvalid*/ SubCircuit s = (SubCircuit)ITERATOR_s.next();
									/**
									 * s.Name = call.TargetName
									 */
									final /*@NonInvalid*/ String Name = s.getName();
									final /*@NonInvalid*/ String TargetName = call.getTargetName();
									final /*@NonInvalid*/ boolean eq = (Name != null) ? Name.equals(TargetName) : (TargetName == null);
									//
									if (eq) {			// Carry on till something found
										target = s;
										break;
									}
								}
								CAUGHT_target = target;
							}
							catch (Exception e) {
								CAUGHT_target = ValueUtil.createInvalidValue(e);
							}
							final /*@NonInvalid*/ boolean oclIsUndefined = CAUGHT_target instanceof InvalidValueException;
							final /*@NonInvalid*/ Boolean not_0;
							if (!oclIsUndefined) {
								not_0 = ValueUtil.TRUE_VALUE;
							}
							else {
								if (oclIsUndefined) {
									not_0 = ValueUtil.FALSE_VALUE;
								}
								else {
									not_0 = null;
								}
							}
							final /*@Thrown*/ Boolean implies;
							if (not_0 == ValueUtil.FALSE_VALUE) {
								implies = ValueUtil.TRUE_VALUE;
							}
							else {
								/*@Caught*/ Object CAUGHT_forAll;
								try {
									if (CAUGHT_target instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_target;
									}
									final /*@Thrown*/ ConstraintBlock constraintBlock_0 = ((SubCircuit)CAUGHT_target).getConstraintBlock();
									final /*@Thrown*/ List<SubCircuitCall> subCircuitCalls_0 = constraintBlock_0.getSubCircuitCalls();
									final /*@Thrown*/ OrderedSetValue BOXED_subCircuitCalls_0 = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuitCall, subCircuitCalls_0);
									/*@Thrown*/ Object accumulator_2 = ValueUtil.TRUE_VALUE;
									Iterator<Object> ITERATOR_nestedCall = BOXED_subCircuitCalls_0.iterator();
									/*@Thrown*/ Boolean forAll;
									while (true) {
										if (!ITERATOR_nestedCall.hasNext()) {
											if (accumulator_2 == ValueUtil.TRUE_VALUE) {
												forAll = ValueUtil.TRUE_VALUE;
											}
											else {
												throw (InvalidValueException)accumulator_2;
											}
											break;
										}
										/*@NonInvalid*/ SubCircuitCall nestedCall = (SubCircuitCall)ITERATOR_nestedCall.next();
										/**
										 * nestedCall.TargetName <> self.Name
										 */
										final /*@NonInvalid*/ String TargetName_0 = nestedCall.getTargetName();
										final /*@NonInvalid*/ String Name_0 = this.getName();
										final /*@NonInvalid*/ boolean ne = (TargetName_0 != null) ? !TargetName_0.equals(Name_0) : (Name_0 != null);
										//
										if (!ne) {					// Normal unsuccessful body evaluation result
											forAll = ValueUtil.FALSE_VALUE;
											break;														// Stop immediately
										}
										else if (ne) {				// Normal successful body evaluation result
											;															// Carry on
										}
										else {															// Impossible badly typed result
											accumulator_2 = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
										}
									}
									CAUGHT_forAll = forAll;
								}
								catch (Exception e) {
									CAUGHT_forAll = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_forAll == ValueUtil.TRUE_VALUE) {
									implies = ValueUtil.TRUE_VALUE;
								}
								else {
									if (CAUGHT_forAll instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_forAll;
									}
									if ((not_0 == null) || (CAUGHT_forAll == null)) {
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
						//
						if (CAUGHT_implies == ValueUtil.FALSE_VALUE) {					// Normal unsuccessful body evaluation result
							status = ValueUtil.FALSE_VALUE;
							break;														// Stop immediately
						}
						else if (CAUGHT_implies == ValueUtil.TRUE_VALUE) {				// Normal successful body evaluation result
							;															// Carry on
						}
						else if (CAUGHT_implies == null) {								// Abnormal null body evaluation result
							if (accumulator == ValueUtil.TRUE_VALUE) {
								accumulator = null;										// Cache a null failure
							}
						}
						else if (CAUGHT_implies instanceof InvalidValueException) {		// Abnormal exception evaluation result
							accumulator = CAUGHT_implies;									// Cache an exception failure
						}
						else {															// Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
						}
					}
					final /*@Thrown*/ boolean eq_0 = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_0) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Indirect_32_recursive_32_sub_m_circuit_32_calls_32_are_32_forbidden, status);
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
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case MymetamodelPackage.SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CONTAIN_SUB_CIRCUITS__DIAGNOSTICCHAIN_MAP:
				return SubCircuitCannotContainSubCircuits((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SUB_CIRCUIT___SUB_CIRCUIT_CANNOT_CALL_ITSELF__DIAGNOSTICCHAIN_MAP:
				return SubCircuitCannotCallItself((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SUB_CIRCUIT___NO_MUTUAL_RECURSION__DIAGNOSTICCHAIN_MAP:
				return NoMutualRecursion((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SUB_CIRCUIT___NO_INDIRECT_RECURSION__DIAGNOSTICCHAIN_MAP:
				return NoIndirectRecursion((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

} //SubCircuitImpl
