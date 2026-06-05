/**
 */
package mymetamodel.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import mymetamodel.Annotation;
import mymetamodel.Circuit;
import mymetamodel.ConstraintBlock;
import mymetamodel.ECurve;
import mymetamodel.EHashFunction;
import mymetamodel.MymetamodelPackage;
import mymetamodel.MymetamodelTables;
import mymetamodel.Signal;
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

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.EnumerationLiteralId;
import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.classifier.ClassifierAllInstancesOperation;

import org.eclipse.ocl.pivot.library.collection.CollectionExcludesOperation;
import org.eclipse.ocl.pivot.library.collection.CollectionNotEmptyOperation;

import org.eclipse.ocl.pivot.library.oclany.OclAnyOclIsKindOfOperation;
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
import org.eclipse.ocl.pivot.values.SequenceValue;
import org.eclipse.ocl.pivot.values.SetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

import org.eclipse.ocl.pivot.values.TupleValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Circuit</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.impl.CircuitImpl#getSignals <em>Signals</em>}</li>
 *   <li>{@link mymetamodel.impl.CircuitImpl#getConstraintBlock <em>Constraint Block</em>}</li>
 *   <li>{@link mymetamodel.impl.CircuitImpl#getAnnotations <em>Annotations</em>}</li>
 *   <li>{@link mymetamodel.impl.CircuitImpl#getSubCircuits <em>Sub Circuits</em>}</li>
 *   <li>{@link mymetamodel.impl.CircuitImpl#getName <em>Name</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CircuitImpl extends MinimalEObjectImpl.Container implements Circuit {
	/**
	 * The cached value of the '{@link #getSignals() <em>Signals</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSignals()
	 * @generated
	 * @ordered
	 */
	protected EList<Signal> signals;

	/**
	 * The cached value of the '{@link #getConstraintBlock() <em>Constraint Block</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConstraintBlock()
	 * @generated
	 * @ordered
	 */
	protected ConstraintBlock constraintBlock;

	/**
	 * The cached value of the '{@link #getAnnotations() <em>Annotations</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAnnotations()
	 * @generated
	 * @ordered
	 */
	protected EList<Annotation> annotations;

	/**
	 * The cached value of the '{@link #getSubCircuits() <em>Sub Circuits</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSubCircuits()
	 * @generated
	 * @ordered
	 */
	protected EList<SubCircuit> subCircuits;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CircuitImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MymetamodelPackage.Literals.CIRCUIT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Signal> getSignals() {
		if (signals == null) {
			signals = new EObjectContainmentWithInverseEList<Signal>(Signal.class, this, MymetamodelPackage.CIRCUIT__SIGNALS, MymetamodelPackage.SIGNAL__CIRCUIT);
		}
		return signals;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ConstraintBlock getConstraintBlock() {
		return constraintBlock;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetConstraintBlock(ConstraintBlock newConstraintBlock, NotificationChain msgs) {
		ConstraintBlock oldConstraintBlock = constraintBlock;
		constraintBlock = newConstraintBlock;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK, oldConstraintBlock, newConstraintBlock);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setConstraintBlock(ConstraintBlock newConstraintBlock) {
		if (newConstraintBlock != constraintBlock) {
			NotificationChain msgs = null;
			if (constraintBlock != null)
				msgs = ((InternalEObject)constraintBlock).eInverseRemove(this, MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT, ConstraintBlock.class, msgs);
			if (newConstraintBlock != null)
				msgs = ((InternalEObject)newConstraintBlock).eInverseAdd(this, MymetamodelPackage.CONSTRAINT_BLOCK__CIRCUIT, ConstraintBlock.class, msgs);
			msgs = basicSetConstraintBlock(newConstraintBlock, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK, newConstraintBlock, newConstraintBlock));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Annotation> getAnnotations() {
		if (annotations == null) {
			annotations = new EObjectContainmentWithInverseEList<Annotation>(Annotation.class, this, MymetamodelPackage.CIRCUIT__ANNOTATIONS, MymetamodelPackage.ANNOTATION__CIRCUIT);
		}
		return annotations;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<SubCircuit> getSubCircuits() {
		if (subCircuits == null) {
			subCircuits = new EObjectContainmentEList<SubCircuit>(SubCircuit.class, this, MymetamodelPackage.CIRCUIT__SUB_CIRCUITS);
		}
		return subCircuits;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.CIRCUIT__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean HasConstraintBlock(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Circuit::HasConstraintBlock";
		try {
			/**
			 *
			 * inv HasConstraintBlock:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.constraintBlock.oclIsUndefined()
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Every circuit must have a ConstraintBlock.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CIRCUIT___HAS_CONSTRAINT_BLOCK__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ Boolean status = ValueUtil.TRUE_VALUE;
				final /*@NonInvalid*/ boolean eq = status == Boolean.TRUE;
				/*@NonInvalid*/ Object local_1;
				if (eq) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Every_32_circuit_32_must_32_have_32_a_32_ConstraintBlock, status);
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
	public boolean Bls12381IncompatibleWithSHA256(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Circuit::Bls12381IncompatibleWithSHA256";
		try {
			/**
			 *
			 * inv Bls12381IncompatibleWithSHA256:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let status : Boolean[?] = self.annotations.Curve = ECurve::bls12_381 implies self.annotations.HashFunction <> EHashFunction::SHA256
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'SHA256 is not compatible with bls12_381 curve due to circuit size constraints.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CIRCUIT___BLS12381_INCOMPATIBLE_WITH_SHA256__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					/*@Caught*/ Object CAUGHT_eq;
					try {
						final /*@NonInvalid*/ List<Annotation> annotations = this.getAnnotations();
						final /*@NonInvalid*/ OrderedSetValue BOXED_annotations = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Annotation, annotations);
						/*@Thrown*/ org.eclipse.ocl.pivot.values.SequenceValue.Accumulator accumulator = ValueUtil.createSequenceAccumulatorValue(MymetamodelTables.SEQ_ENUMid_ECurve);
						Iterator<Object> ITERATOR__1 = BOXED_annotations.iterator();
						/*@Thrown*/ SequenceValue collect;
						while (true) {
							if (!ITERATOR__1.hasNext()) {
								collect = accumulator;
								break;
							}
							/*@NonInvalid*/ Annotation _1 = (Annotation)ITERATOR__1.next();
							/**
							 * Curve
							 */
							final /*@NonInvalid*/ ECurve Curve = _1.getCurve();
							final /*@NonInvalid*/ EnumerationLiteralId BOXED_Curve = Curve == null ? null : MymetamodelTables.ENUMid_ECurve.getEnumerationLiteralId(ClassUtil.nonNullState(Curve.getName()));
							//
							accumulator.add(BOXED_Curve);
						}
						final /*@Thrown*/ boolean eq = collect.equals(MymetamodelTables.ELITid_bls12_381);
						CAUGHT_eq = eq;
					}
					catch (Exception e) {
						CAUGHT_eq = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean status;
					if (CAUGHT_eq == ValueUtil.FALSE_VALUE) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_ne;
						try {
							final /*@NonInvalid*/ List<Annotation> annotations_0 = this.getAnnotations();
							final /*@NonInvalid*/ OrderedSetValue BOXED_annotations_0 = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Annotation, annotations_0);
							/*@Thrown*/ org.eclipse.ocl.pivot.values.SequenceValue.Accumulator accumulator_0 = ValueUtil.createSequenceAccumulatorValue(MymetamodelTables.SEQ_ENUMid_EHashFunction);
							Iterator<Object> ITERATOR__1_0 = BOXED_annotations_0.iterator();
							/*@Thrown*/ SequenceValue collect_0;
							while (true) {
								if (!ITERATOR__1_0.hasNext()) {
									collect_0 = accumulator_0;
									break;
								}
								/*@NonInvalid*/ Annotation _1_0 = (Annotation)ITERATOR__1_0.next();
								/**
								 * HashFunction
								 */
								final /*@NonInvalid*/ EHashFunction HashFunction = _1_0.getHashFunction();
								final /*@NonInvalid*/ EnumerationLiteralId BOXED_HashFunction = HashFunction == null ? null : MymetamodelTables.ENUMid_EHashFunction.getEnumerationLiteralId(ClassUtil.nonNullState(HashFunction.getName()));
								//
								accumulator_0.add(BOXED_HashFunction);
							}
							final /*@Thrown*/ boolean ne = !collect_0.equals(MymetamodelTables.ELITid_SHA256);
							CAUGHT_ne = ne;
						}
						catch (Exception e) {
							CAUGHT_ne = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_ne == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_eq instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_eq;
							}
							if (CAUGHT_ne instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_ne;
							}
							status = ValueUtil.FALSE_VALUE;
						}
					}
					final /*@Thrown*/ boolean eq_0 = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_0) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_SHA256_32_is_32_not_32_compatible_32_with_32_bls12_381_32_curve_32_due_32_to_32_circuit_32_siz, status);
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
	public boolean UniqueSignalNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Circuit::UniqueSignalNames";
		try {
			/**
			 *
			 * inv UniqueSignalNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[1] = self.signals->isUnique(Name)
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'This name has already been used by another signal in this circuit.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CIRCUIT___UNIQUE_SIGNAL_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ List<Signal> signals = this.getSignals();
					final /*@NonInvalid*/ OrderedSetValue BOXED_signals = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Signal, signals);
					/*@Thrown*/ Accumulator accumulator = ValueUtil.createSetAccumulatorValue(MymetamodelTables.ORD_CLSSid_Signal);
					Iterator<Object> ITERATOR__1 = BOXED_signals.iterator();
					/*@Thrown*/ boolean status;
					while (true) {
						if (!ITERATOR__1.hasNext()) {
							status = true;
							break;
						}
						/*@NonInvalid*/ Signal _1 = (Signal)ITERATOR__1.next();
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_This_32_name_32_has_32_already_32_been_32_used_32_by_32_another_32_signal_32_in_32_this_32_circui, status);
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
	public boolean NoSelfInclusion(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Circuit::NoSelfInclusion";
		try {
			/**
			 *
			 * inv NoSelfInclusion:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.subCircuits->forAll(s | s <> self)
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'A circuit/template cannot instantiate itself (recursion is forbidden).', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CIRCUIT___NO_SELF_INCLUSION__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ List<SubCircuit> subCircuits = this.getSubCircuits();
				final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuits = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuit, subCircuits);
				/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
				Iterator<Object> ITERATOR_s = BOXED_subCircuits.iterator();
				/*@NonInvalid*/ Boolean status;
				while (true) {
					if (!ITERATOR_s.hasNext()) {
						if (accumulator == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							throw (InvalidValueException)accumulator;
						}
						break;
					}
					/*@NonInvalid*/ SubCircuit s = (SubCircuit)ITERATOR_s.next();
					/**
					 * s <> self
					 */
					final /*@NonInvalid*/ boolean ne = !s.equals(this);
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
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_A_32_circuit_s_template_32_cannot_32_instantiate_32_itself_32_o_recursion_32_is_32_forbi, status);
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
	public boolean CircuitNameIsSet(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Circuit::CircuitNameIsSet";
		try {
			/**
			 *
			 * inv CircuitNameIsSet:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.Name.oclIsUndefined() and
			 *           self.Name.size() > 0
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Circuit must have a non-empty name.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CIRCUIT___CIRCUIT_NAME_IS_SET__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ String Name = this.getName();
					final /*@NonInvalid*/ boolean oclIsUndefined = Name == null;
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
							if (Name == null) {
								throw new InvalidValueException("Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
							}
							final /*@Thrown*/ IntegerValue size = StringSizeOperation.INSTANCE.evaluate(Name);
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Circuit_32_must_32_have_32_a_32_non_m_empty_32_name, status);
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
	public boolean AtLeastOneCircuit(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Circuit::AtLeastOneCircuit";
		try {
			/**
			 *
			 * inv AtLeastOneCircuit:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[1] = Circuit.allInstances()
			 *           ->select(c | not c.oclIsKindOf(SubCircuit))
			 *           ->notEmpty()
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'The model must contain at least one root circuit definition.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CIRCUIT___AT_LEAST_ONE_CIRCUIT__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_mymetamodel_c_c_Circuit = idResolver.getClass(MymetamodelTables.CLSSid_Circuit, null);
					final /*@NonInvalid*/ SetValue allInstances = ClassifierAllInstancesOperation.INSTANCE.evaluate(executor, MymetamodelTables.SET_CLSSid_Circuit, TYP_mymetamodel_c_c_Circuit);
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
						final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_mymetamodel_c_c_SubCircuit = idResolver.getClass(MymetamodelTables.CLSSid_SubCircuit, null);
						final /*@NonInvalid*/ boolean oclIsKindOf = OclAnyOclIsKindOfOperation.INSTANCE.evaluate(executor, c, TYP_mymetamodel_c_c_SubCircuit).booleanValue();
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
							accumulator.add(c);
						}
					}
					final /*@Thrown*/ boolean status = CollectionNotEmptyOperation.INSTANCE.evaluate(select).booleanValue();
					/*@Thrown*/ Object local_1;
					if (status) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_The_32_model_32_must_32_contain_32_at_32_least_32_one_32_root_32_circuit_32_definition, status);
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
	public boolean UniqueCircuitNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Circuit::UniqueCircuitNames";
		try {
			/**
			 *
			 * inv UniqueCircuitNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[1] = Circuit.allInstances()
			 *           ->isUnique(Name)
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Two circuits cannot share the same name in the same model.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CIRCUIT___UNIQUE_CIRCUIT_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_mymetamodel_c_c_Circuit_0 = idResolver.getClass(MymetamodelTables.CLSSid_Circuit, null);
					final /*@NonInvalid*/ SetValue allInstances = ClassifierAllInstancesOperation.INSTANCE.evaluate(executor, MymetamodelTables.SET_CLSSid_Circuit, TYP_mymetamodel_c_c_Circuit_0);
					/*@Thrown*/ Accumulator accumulator = ValueUtil.createSetAccumulatorValue(MymetamodelTables.SET_CLSSid_Circuit);
					Iterator<Object> ITERATOR__1 = allInstances.iterator();
					/*@Thrown*/ boolean status;
					while (true) {
						if (!ITERATOR__1.hasNext()) {
							status = true;
							break;
						}
						/*@NonInvalid*/ Circuit _1 = (Circuit)ITERATOR__1.next();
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Two_32_circuits_32_cannot_32_share_32_the_32_same_32_name_32_in_32_the_32_same_32_model, status);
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
	public boolean TargetSubCircuitMustExist(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Circuit::TargetSubCircuitMustExist";
		try {
			/**
			 *
			 * inv TargetSubCircuitMustExist:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.constraintBlock.subCircuitCalls->forAll(call |
			 *             not call.TargetName.oclIsUndefined() implies
			 *             self.subCircuits->exists(s | s.Name = call.TargetName))
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Called sub-circuit does not exist.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CIRCUIT___TARGET_SUB_CIRCUIT_MUST_EXIST__DIAGNOSTICCHAIN_MAP);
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
						 * not call.TargetName.oclIsUndefined() implies
						 * self.subCircuits->exists(s | s.Name = call.TargetName)
						 */
						/*@Caught*/ Object CAUGHT_implies;
						try {
							final /*@NonInvalid*/ String TargetName_0 = call.getTargetName();
							final /*@NonInvalid*/ boolean oclIsUndefined = TargetName_0 == null;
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
								final /*@NonInvalid*/ List<SubCircuit> subCircuits = this.getSubCircuits();
								final /*@NonInvalid*/ OrderedSetValue BOXED_subCircuits = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_SubCircuit, subCircuits);
								/*@Thrown*/ Object accumulator_0 = ValueUtil.FALSE_VALUE;
								Iterator<Object> ITERATOR_s = BOXED_subCircuits.iterator();
								/*@NonInvalid*/ Boolean exists;
								while (true) {
									if (!ITERATOR_s.hasNext()) {
										if (accumulator_0 == ValueUtil.FALSE_VALUE) {
											exists = ValueUtil.FALSE_VALUE;
										}
										else {
											throw (InvalidValueException)accumulator_0;
										}
										break;
									}
									/*@NonInvalid*/ SubCircuit s = (SubCircuit)ITERATOR_s.next();
									/**
									 * s.Name = call.TargetName
									 */
									final /*@NonInvalid*/ String Name = s.getName();
									final /*@NonInvalid*/ boolean eq = (Name != null) ? Name.equals(TargetName_0) : (TargetName_0 == null);
									//
									if (eq) {					// Normal successful body evaluation result
										exists = ValueUtil.TRUE_VALUE;
										break;														// Stop immediately
									}
									else if (!eq) {				// Normal unsuccessful body evaluation result
										;															// Carry on
									}
									else {															// Impossible badly typed result
										accumulator_0 = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Called_32_sub_m_circuit_32_does_32_not_32_exist, status);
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
	public boolean ValidCircuitName(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Circuit::ValidCircuitName";
		try {
			/**
			 *
			 * inv ValidCircuitName:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[1] = let
			 *             reserved : Set(String) = Set{'signal', 'input', 'output', 'public', 'template', 'component', 'parallel', 'var', 'if', 'else', 'for', 'while', 'return', 'include', 'main', 'assert', 'log'
			 *             }
			 *           in reserved->excludes(self.Name)
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'The circuit name is a reserved Circom keyword.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.CIRCUIT___VALID_CIRCUIT_NAME__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ String Name = this.getName();
					final /*@Thrown*/ boolean excludes = CollectionExcludesOperation.INSTANCE.evaluate(MymetamodelTables.reserved_0, Name).booleanValue();
					/*@Thrown*/ Object local_1;
					if (excludes) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_The_32_circuit_32_name_32_is_32_a_32_reserved_32_Circom_32_keyword, excludes);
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
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MymetamodelPackage.CIRCUIT__SIGNALS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getSignals()).basicAdd(otherEnd, msgs);
			case MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK:
				if (constraintBlock != null)
					msgs = ((InternalEObject)constraintBlock).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK, null, msgs);
				return basicSetConstraintBlock((ConstraintBlock)otherEnd, msgs);
			case MymetamodelPackage.CIRCUIT__ANNOTATIONS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getAnnotations()).basicAdd(otherEnd, msgs);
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
			case MymetamodelPackage.CIRCUIT__SIGNALS:
				return ((InternalEList<?>)getSignals()).basicRemove(otherEnd, msgs);
			case MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK:
				return basicSetConstraintBlock(null, msgs);
			case MymetamodelPackage.CIRCUIT__ANNOTATIONS:
				return ((InternalEList<?>)getAnnotations()).basicRemove(otherEnd, msgs);
			case MymetamodelPackage.CIRCUIT__SUB_CIRCUITS:
				return ((InternalEList<?>)getSubCircuits()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MymetamodelPackage.CIRCUIT__SIGNALS:
				return getSignals();
			case MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK:
				return getConstraintBlock();
			case MymetamodelPackage.CIRCUIT__ANNOTATIONS:
				return getAnnotations();
			case MymetamodelPackage.CIRCUIT__SUB_CIRCUITS:
				return getSubCircuits();
			case MymetamodelPackage.CIRCUIT__NAME:
				return getName();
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
			case MymetamodelPackage.CIRCUIT__SIGNALS:
				getSignals().clear();
				getSignals().addAll((Collection<? extends Signal>)newValue);
				return;
			case MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK:
				setConstraintBlock((ConstraintBlock)newValue);
				return;
			case MymetamodelPackage.CIRCUIT__ANNOTATIONS:
				getAnnotations().clear();
				getAnnotations().addAll((Collection<? extends Annotation>)newValue);
				return;
			case MymetamodelPackage.CIRCUIT__SUB_CIRCUITS:
				getSubCircuits().clear();
				getSubCircuits().addAll((Collection<? extends SubCircuit>)newValue);
				return;
			case MymetamodelPackage.CIRCUIT__NAME:
				setName((String)newValue);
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
			case MymetamodelPackage.CIRCUIT__SIGNALS:
				getSignals().clear();
				return;
			case MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK:
				setConstraintBlock((ConstraintBlock)null);
				return;
			case MymetamodelPackage.CIRCUIT__ANNOTATIONS:
				getAnnotations().clear();
				return;
			case MymetamodelPackage.CIRCUIT__SUB_CIRCUITS:
				getSubCircuits().clear();
				return;
			case MymetamodelPackage.CIRCUIT__NAME:
				setName(NAME_EDEFAULT);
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
			case MymetamodelPackage.CIRCUIT__SIGNALS:
				return signals != null && !signals.isEmpty();
			case MymetamodelPackage.CIRCUIT__CONSTRAINT_BLOCK:
				return constraintBlock != null;
			case MymetamodelPackage.CIRCUIT__ANNOTATIONS:
				return annotations != null && !annotations.isEmpty();
			case MymetamodelPackage.CIRCUIT__SUB_CIRCUITS:
				return subCircuits != null && !subCircuits.isEmpty();
			case MymetamodelPackage.CIRCUIT__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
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
			case MymetamodelPackage.CIRCUIT___AT_LEAST_ONE_CIRCUIT__DIAGNOSTICCHAIN_MAP:
				return AtLeastOneCircuit((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CIRCUIT___CIRCUIT_NAME_IS_SET__DIAGNOSTICCHAIN_MAP:
				return CircuitNameIsSet((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CIRCUIT___UNIQUE_SIGNAL_NAMES__DIAGNOSTICCHAIN_MAP:
				return UniqueSignalNames((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CIRCUIT___NO_SELF_INCLUSION__DIAGNOSTICCHAIN_MAP:
				return NoSelfInclusion((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CIRCUIT___BLS12381_INCOMPATIBLE_WITH_SHA256__DIAGNOSTICCHAIN_MAP:
				return Bls12381IncompatibleWithSHA256((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CIRCUIT___HAS_CONSTRAINT_BLOCK__DIAGNOSTICCHAIN_MAP:
				return HasConstraintBlock((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CIRCUIT___VALID_CIRCUIT_NAME__DIAGNOSTICCHAIN_MAP:
				return ValidCircuitName((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CIRCUIT___UNIQUE_CIRCUIT_NAMES__DIAGNOSTICCHAIN_MAP:
				return UniqueCircuitNames((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.CIRCUIT___TARGET_SUB_CIRCUIT_MUST_EXIST__DIAGNOSTICCHAIN_MAP:
				return TargetSubCircuitMustExist((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(" (Name: ");
		result.append(name);
		result.append(')');
		return result.toString();
	}

} //CircuitImpl
