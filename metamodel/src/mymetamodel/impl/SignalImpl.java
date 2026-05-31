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
import mymetamodel.EDirection;
import mymetamodel.ESignalType;
import mymetamodel.EVisibility;
import mymetamodel.LetBinding;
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

import org.eclipse.ocl.pivot.library.collection.CollectionExcludesOperation;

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
 * An implementation of the model object '<em><b>Signal</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.impl.SignalImpl#getVisibility <em>Visibility</em>}</li>
 *   <li>{@link mymetamodel.impl.SignalImpl#getDirection <em>Direction</em>}</li>
 *   <li>{@link mymetamodel.impl.SignalImpl#getType <em>Type</em>}</li>
 *   <li>{@link mymetamodel.impl.SignalImpl#getName <em>Name</em>}</li>
 *   <li>{@link mymetamodel.impl.SignalImpl#getCircuit <em>Circuit</em>}</li>
 *   <li>{@link mymetamodel.impl.SignalImpl#getBitWidth <em>Bit Width</em>}</li>
 *   <li>{@link mymetamodel.impl.SignalImpl#getArraySize <em>Array Size</em>}</li>
 *   <li>{@link mymetamodel.impl.SignalImpl#getElementType <em>Element Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SignalImpl extends MinimalEObjectImpl.Container implements Signal {
	/**
	 * The default value of the '{@link #getVisibility() <em>Visibility</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVisibility()
	 * @generated
	 * @ordered
	 */
	protected static final EVisibility VISIBILITY_EDEFAULT = EVisibility.PRIVATE;

	/**
	 * The cached value of the '{@link #getVisibility() <em>Visibility</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVisibility()
	 * @generated
	 * @ordered
	 */
	protected EVisibility visibility = VISIBILITY_EDEFAULT;

	/**
	 * The default value of the '{@link #getDirection() <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDirection()
	 * @generated
	 * @ordered
	 */
	protected static final EDirection DIRECTION_EDEFAULT = EDirection.INPUT;

	/**
	 * The cached value of the '{@link #getDirection() <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDirection()
	 * @generated
	 * @ordered
	 */
	protected EDirection direction = DIRECTION_EDEFAULT;

	/**
	 * The default value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected static final ESignalType TYPE_EDEFAULT = ESignalType.U8;

	/**
	 * The cached value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected ESignalType type = TYPE_EDEFAULT;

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
	 * The default value of the '{@link #getBitWidth() <em>Bit Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBitWidth()
	 * @generated
	 * @ordered
	 */
	protected static final Integer BIT_WIDTH_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getBitWidth() <em>Bit Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBitWidth()
	 * @generated
	 * @ordered
	 */
	protected Integer bitWidth = BIT_WIDTH_EDEFAULT;

	/**
	 * The default value of the '{@link #getArraySize() <em>Array Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getArraySize()
	 * @generated
	 * @ordered
	 */
	protected static final Integer ARRAY_SIZE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getArraySize() <em>Array Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getArraySize()
	 * @generated
	 * @ordered
	 */
	protected Integer arraySize = ARRAY_SIZE_EDEFAULT;

	/**
	 * The default value of the '{@link #getElementType() <em>Element Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getElementType()
	 * @generated
	 * @ordered
	 */
	protected static final ESignalType ELEMENT_TYPE_EDEFAULT = ESignalType.U8;

	/**
	 * The cached value of the '{@link #getElementType() <em>Element Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getElementType()
	 * @generated
	 * @ordered
	 */
	protected ESignalType elementType = ELEMENT_TYPE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SignalImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MymetamodelPackage.Literals.SIGNAL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EVisibility getVisibility() {
		return visibility;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVisibility(EVisibility newVisibility) {
		EVisibility oldVisibility = visibility;
		visibility = newVisibility == null ? VISIBILITY_EDEFAULT : newVisibility;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SIGNAL__VISIBILITY, oldVisibility, visibility));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EDirection getDirection() {
		return direction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDirection(EDirection newDirection) {
		EDirection oldDirection = direction;
		direction = newDirection == null ? DIRECTION_EDEFAULT : newDirection;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SIGNAL__DIRECTION, oldDirection, direction));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ESignalType getType() {
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType(ESignalType newType) {
		ESignalType oldType = type;
		type = newType == null ? TYPE_EDEFAULT : newType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SIGNAL__TYPE, oldType, type));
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
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SIGNAL__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Circuit getCircuit() {
		if (eContainerFeatureID() != MymetamodelPackage.SIGNAL__CIRCUIT) return null;
		return (Circuit)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCircuit(Circuit newCircuit, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCircuit, MymetamodelPackage.SIGNAL__CIRCUIT, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCircuit(Circuit newCircuit) {
		if (newCircuit != eInternalContainer() || (eContainerFeatureID() != MymetamodelPackage.SIGNAL__CIRCUIT && newCircuit != null)) {
			if (EcoreUtil.isAncestor(this, newCircuit))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newCircuit != null)
				msgs = ((InternalEObject)newCircuit).eInverseAdd(this, MymetamodelPackage.CIRCUIT__SIGNALS, Circuit.class, msgs);
			msgs = basicSetCircuit(newCircuit, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SIGNAL__CIRCUIT, newCircuit, newCircuit));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Integer getBitWidth() {
		return bitWidth;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBitWidth(Integer newBitWidth) {
		Integer oldBitWidth = bitWidth;
		bitWidth = newBitWidth;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SIGNAL__BIT_WIDTH, oldBitWidth, bitWidth));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Integer getArraySize() {
		return arraySize;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setArraySize(Integer newArraySize) {
		Integer oldArraySize = arraySize;
		arraySize = newArraySize;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SIGNAL__ARRAY_SIZE, oldArraySize, arraySize));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ESignalType getElementType() {
		return elementType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setElementType(ESignalType newElementType) {
		ESignalType oldElementType = elementType;
		elementType = newElementType == null ? ELEMENT_TYPE_EDEFAULT : newElementType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.SIGNAL__ELEMENT_TYPE, oldElementType, elementType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean BitWidthOnlyForBitsOrUnsignedType(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::BitWidthOnlyForBitsOrUnsignedType";
		try {
			/**
			 *
			 * inv BitWidthOnlyForBitsOrUnsignedType:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.BitWidth.oclIsUndefined() implies self.Type = ESignalType::Bits or self.Type = ESignalType::u8 or self.Type = ESignalType::u16 or self.Type = ESignalType::u32 or self.Type = ESignalType::u64 or self.Type = ESignalType::u128
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'BitWidth should only be set for Bits(n) or unsigned integer types.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___BIT_WIDTH_ONLY_FOR_BITS_OR_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ Integer BitWidth = this.getBitWidth();
					final /*@NonInvalid*/ boolean oclIsUndefined = BitWidth == null;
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
						/*@Caught*/ Object CAUGHT_or_3;
						try {
							final /*@NonInvalid*/ ESignalType Type_4 = this.getType();
							final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type_4 = Type_4 == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type_4.getName()));
							/*@Caught*/ Object CAUGHT_or_2;
							try {
								/*@Caught*/ Object CAUGHT_or_1;
								try {
									/*@Caught*/ Object CAUGHT_or_0;
									try {
										final /*@NonInvalid*/ boolean eq = BOXED_Type_4 == MymetamodelTables.ELITid_Bits;
										final /*@NonInvalid*/ Boolean or;
										if (eq) {
											or = ValueUtil.TRUE_VALUE;
										}
										else {
											final /*@NonInvalid*/ boolean eq_0 = BOXED_Type_4 == MymetamodelTables.ELITid_u8;
											if (eq_0) {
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
											final /*@NonInvalid*/ boolean eq_1 = BOXED_Type_4 == MymetamodelTables.ELITid_u16;
											if (eq_1) {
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
									final /*@Thrown*/ Boolean or_1;
									if (CAUGHT_or_0 == ValueUtil.TRUE_VALUE) {
										or_1 = ValueUtil.TRUE_VALUE;
									}
									else {
										final /*@NonInvalid*/ boolean eq_2 = BOXED_Type_4 == MymetamodelTables.ELITid_u32;
										if (eq_2) {
											or_1 = ValueUtil.TRUE_VALUE;
										}
										else {
											if (CAUGHT_or_0 instanceof InvalidValueException) {
												throw (InvalidValueException)CAUGHT_or_0;
											}
											if (CAUGHT_or_0 == null) {
												or_1 = null;
											}
											else {
												or_1 = ValueUtil.FALSE_VALUE;
											}
										}
									}
									CAUGHT_or_1 = or_1;
								}
								catch (Exception e) {
									CAUGHT_or_1 = ValueUtil.createInvalidValue(e);
								}
								final /*@Thrown*/ Boolean or_2;
								if (CAUGHT_or_1 == ValueUtil.TRUE_VALUE) {
									or_2 = ValueUtil.TRUE_VALUE;
								}
								else {
									final /*@NonInvalid*/ boolean eq_3 = BOXED_Type_4 == MymetamodelTables.ELITid_u64;
									if (eq_3) {
										or_2 = ValueUtil.TRUE_VALUE;
									}
									else {
										if (CAUGHT_or_1 instanceof InvalidValueException) {
											throw (InvalidValueException)CAUGHT_or_1;
										}
										if (CAUGHT_or_1 == null) {
											or_2 = null;
										}
										else {
											or_2 = ValueUtil.FALSE_VALUE;
										}
									}
								}
								CAUGHT_or_2 = or_2;
							}
							catch (Exception e) {
								CAUGHT_or_2 = ValueUtil.createInvalidValue(e);
							}
							final /*@Thrown*/ Boolean or_3;
							if (CAUGHT_or_2 == ValueUtil.TRUE_VALUE) {
								or_3 = ValueUtil.TRUE_VALUE;
							}
							else {
								final /*@NonInvalid*/ boolean eq_4 = BOXED_Type_4 == MymetamodelTables.ELITid_u128;
								if (eq_4) {
									or_3 = ValueUtil.TRUE_VALUE;
								}
								else {
									if (CAUGHT_or_2 instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_or_2;
									}
									if (CAUGHT_or_2 == null) {
										or_3 = null;
									}
									else {
										or_3 = ValueUtil.FALSE_VALUE;
									}
								}
							}
							CAUGHT_or_3 = or_3;
						}
						catch (Exception e) {
							CAUGHT_or_3 = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_or_3 == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_or_3 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_or_3;
							}
							if ((not == null) || (CAUGHT_or_3 == null)) {
								status = null;
							}
							else {
								status = ValueUtil.FALSE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq_5 = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_5) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_BitWidth_32_should_32_only_32_be_32_set_32_for_32_Bits_o_n_e_32_or_32_unsigned_32_integer_32_type, status);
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
	public boolean NoReservedKeywords(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::NoReservedKeywords";
		try {
			/**
			 *
			 * inv NoReservedKeywords:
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
			 *             Tuple{message = 'This name is a Circom reserved keyword and cannot be used as a signal name.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___NO_RESERVED_KEYWORDS__DIAGNOSTICCHAIN_MAP);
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_This_32_name_32_is_32_a_32_Circom_32_reserved_32_keyword_32_and_32_cannot_32_be_32_used_32_as_32_a_32_s, excludes);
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
	public boolean BitWidthRequiredForBits(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::BitWidthRequiredForBits";
		try {
			/**
			 *
			 * inv BitWidthRequiredForBits:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let status : Boolean[?] = self.Type = ESignalType::Bits implies
			 *           not self.BitWidth.oclIsUndefined() and self.BitWidth > 0
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Bits(n) type requires bitWidth to be specified and positive.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___BIT_WIDTH_REQUIRED_FOR_BITS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ ESignalType Type = this.getType();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type = Type == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type.getName()));
					final /*@NonInvalid*/ boolean eq = BOXED_Type == MymetamodelTables.ELITid_Bits;
					final /*@Thrown*/ Boolean status;
					if (!eq) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_and;
						try {
							final /*@NonInvalid*/ Integer BitWidth = this.getBitWidth();
							final /*@NonInvalid*/ boolean oclIsUndefined = BitWidth == null;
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
									if (BitWidth == null) {
										throw new InvalidValueException("Null \'\'OclComparable\'\' rather than \'\'OclVoid\'\' value required");
									}
									final /*@Thrown*/ IntegerValue BOXED_BitWidth_0 = ValueUtil.integerValueOf(BitWidth);
									final /*@Thrown*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, BOXED_BitWidth_0, MymetamodelTables.INT_0).booleanValue();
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
						if (CAUGHT_and == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_and instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_and;
							}
							if (CAUGHT_and == null) {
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Bits_o_n_e_32_type_32_requires_32_bitWidth_32_to_32_be_32_specified_32_and_32_positive, status);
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
	public boolean NoNamespaceCollision(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::NoNamespaceCollision";
		try {
			/**
			 *
			 * inv NoNamespaceCollision:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let status : Boolean[1] = self.Name <> self.circuit.Name
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'This signal name cannot be the same as the Circuit name.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___NO_NAMESPACE_COLLISION__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ String Name = this.getName();
				final /*@NonInvalid*/ Circuit circuit = this.getCircuit();
				final /*@NonInvalid*/ String Name_0 = circuit.getName();
				final /*@NonInvalid*/ boolean status = (Name != null) ? !Name.equals(Name_0) : (Name_0 != null);
				/*@NonInvalid*/ Object local_1;
				if (status) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_This_32_signal_32_name_32_cannot_32_be_32_the_32_same_32_as_32_the_32_Circuit_32_name, status);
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
	public boolean ArrayRequiresSizeAndElementType(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::ArrayRequiresSizeAndElementType";
		try {
			/**
			 *
			 * inv ArrayRequiresSizeAndElementType:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let status : Boolean[?] = self.Type = ESignalType::Array implies
			 *           not self.ArraySize.oclIsUndefined() and self.ArraySize > 0 and
			 *           not self.ElementType.oclIsUndefined()
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Array(T,n) requires both size and element type.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___ARRAY_REQUIRES_SIZE_AND_ELEMENT_TYPE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ ESignalType Type = this.getType();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type = Type == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type.getName()));
					final /*@NonInvalid*/ boolean eq = BOXED_Type == MymetamodelTables.ELITid_Array;
					final /*@Thrown*/ Boolean status;
					if (!eq) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_and_0;
						try {
							/*@Caught*/ Object CAUGHT_and;
							try {
								final /*@NonInvalid*/ Integer ArraySize = this.getArraySize();
								final /*@NonInvalid*/ boolean oclIsUndefined = ArraySize == null;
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
										if (ArraySize == null) {
											throw new InvalidValueException("Null \'\'OclComparable\'\' rather than \'\'OclVoid\'\' value required");
										}
										final /*@Thrown*/ IntegerValue BOXED_ArraySize_0 = ValueUtil.integerValueOf(ArraySize);
										final /*@Thrown*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, BOXED_ArraySize_0, MymetamodelTables.INT_0).booleanValue();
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
								final /*@NonInvalid*/ ESignalType ElementType = this.getElementType();
								final /*@NonInvalid*/ boolean oclIsUndefined_0 = ElementType == null;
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
						if (CAUGHT_and_0 == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_and_0 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_and_0;
							}
							if (CAUGHT_and_0 == null) {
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Array_o_T_44_n_e_32_requires_32_both_32_size_32_and_32_element_32_type, status);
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
	public boolean ArraySizeOnlyForArrayType(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::ArraySizeOnlyForArrayType";
		try {
			/**
			 *
			 * inv ArraySizeOnlyForArrayType:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.ArraySize.oclIsUndefined() = false implies self.Type = ESignalType::Array
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'ArraySize should only be set for Array(T,n) type signals.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___ARRAY_SIZE_ONLY_FOR_ARRAY_TYPE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ Integer ArraySize = this.getArraySize();
				final /*@NonInvalid*/ boolean oclIsUndefined = ArraySize == null;
				final /*@NonInvalid*/ boolean eq = !oclIsUndefined;
				final /*@NonInvalid*/ Boolean status;
				if (!eq) {
					status = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ ESignalType Type = this.getType();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type = Type == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type.getName()));
					final /*@NonInvalid*/ boolean eq_0 = BOXED_Type == MymetamodelTables.ELITid_Array;
					if (eq_0) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						status = ValueUtil.FALSE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean eq_1 = status == Boolean.TRUE;
				/*@NonInvalid*/ Object local_1;
				if (eq_1) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_ArraySize_32_should_32_only_32_be_32_set_32_for_32_Array_o_T_44_n_e_32_type_32_signals, status);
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
	public boolean IntermediateMustBePrivate(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::IntermediateMustBePrivate";
		try {
			/**
			 *
			 * inv IntermediateMustBePrivate:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let status : Boolean[?] = self.Direction = EDirection::Intermediate implies self.Visibility = EVisibility::Private
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Intermediate signals are internal wires and must be private.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___INTERMEDIATE_MUST_BE_PRIVATE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ EDirection Direction = this.getDirection();
				final /*@NonInvalid*/ EnumerationLiteralId BOXED_Direction = Direction == null ? null : MymetamodelTables.ENUMid_EDirection.getEnumerationLiteralId(ClassUtil.nonNullState(Direction.getName()));
				final /*@NonInvalid*/ boolean eq = BOXED_Direction == MymetamodelTables.ELITid_Intermediate;
				final /*@NonInvalid*/ Boolean status;
				if (!eq) {
					status = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ EVisibility Visibility = this.getVisibility();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_Visibility = Visibility == null ? null : MymetamodelTables.ENUMid_EVisibility.getEnumerationLiteralId(ClassUtil.nonNullState(Visibility.getName()));
					final /*@NonInvalid*/ boolean eq_0 = BOXED_Visibility == MymetamodelTables.ELITid_Private;
					if (eq_0) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						status = ValueUtil.FALSE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean eq_1 = status == Boolean.TRUE;
				/*@NonInvalid*/ Object local_1;
				if (eq_1) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Intermediate_32_signals_32_are_32_internal_32_wires_32_and_32_must_32_be_32_private, status);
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
	public boolean OutputMustBePublic(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::OutputMustBePublic";
		try {
			/**
			 *
			 * inv OutputMustBePublic:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let status : Boolean[?] = self.Direction = EDirection::Output implies self.Visibility = EVisibility::Public
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Output signals must be public to be visible to the verifier.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___OUTPUT_MUST_BE_PUBLIC__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ EDirection Direction = this.getDirection();
				final /*@NonInvalid*/ EnumerationLiteralId BOXED_Direction = Direction == null ? null : MymetamodelTables.ENUMid_EDirection.getEnumerationLiteralId(ClassUtil.nonNullState(Direction.getName()));
				final /*@NonInvalid*/ boolean eq = BOXED_Direction == MymetamodelTables.ELITid_Output;
				final /*@NonInvalid*/ Boolean status;
				if (!eq) {
					status = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ EVisibility Visibility = this.getVisibility();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_Visibility = Visibility == null ? null : MymetamodelTables.ENUMid_EVisibility.getEnumerationLiteralId(ClassUtil.nonNullState(Visibility.getName()));
					final /*@NonInvalid*/ boolean eq_0 = BOXED_Visibility == MymetamodelTables.ELITid_Public;
					if (eq_0) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						status = ValueUtil.FALSE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean eq_1 = status == Boolean.TRUE;
				/*@NonInvalid*/ Object local_1;
				if (eq_1) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Output_32_signals_32_must_32_be_32_public_32_to_32_be_32_visible_32_to_32_the_32_verifier, status);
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
	public boolean UndefinedDirectionIsPrivate(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::UndefinedDirectionIsPrivate";
		try {
			/**
			 *
			 * inv UndefinedDirectionIsPrivate:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = self.Direction.oclIsUndefined() implies self.Visibility = EVisibility::Private
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Signals with no specified direction are treated as private witnesses.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___UNDEFINED_DIRECTION_IS_PRIVATE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ EDirection Direction = this.getDirection();
				final /*@NonInvalid*/ boolean oclIsUndefined = Direction == null;
				final /*@NonInvalid*/ Boolean status;
				if (!oclIsUndefined) {
					status = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ EVisibility Visibility = this.getVisibility();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_Visibility = Visibility == null ? null : MymetamodelTables.ENUMid_EVisibility.getEnumerationLiteralId(ClassUtil.nonNullState(Visibility.getName()));
					final /*@NonInvalid*/ boolean eq = BOXED_Visibility == MymetamodelTables.ELITid_Private;
					if (eq) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						status = ValueUtil.FALSE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean eq_0 = status == Boolean.TRUE;
				/*@NonInvalid*/ Object local_1;
				if (eq_0) {
					local_1 = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Signals_32_with_32_no_32_specified_32_direction_32_are_32_treated_32_as_32_private_32_witne, status);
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
	public boolean BitWidthMatchesUnsignedType(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::BitWidthMatchesUnsignedType";
		try {
			/**
			 *
			 * inv BitWidthMatchesUnsignedType:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = (self.Type = ESignalType::u8 implies
			 *             not self.BitWidth.oclIsUndefined() and self.BitWidth = 8
			 *           ) and
			 *           (self.Type = ESignalType::u16 implies
			 *             not self.BitWidth.oclIsUndefined() and self.BitWidth = 16
			 *           ) and
			 *           (self.Type = ESignalType::u32 implies
			 *             not self.BitWidth.oclIsUndefined() and self.BitWidth = 32
			 *           ) and
			 *           (self.Type = ESignalType::u64 implies
			 *             not self.BitWidth.oclIsUndefined() and self.BitWidth = 64
			 *           ) and
			 *           (self.Type = ESignalType::u128 implies
			 *             not self.BitWidth.oclIsUndefined() and self.BitWidth = 128
			 *           ) and
			 *           (self.Type = ESignalType::Bits implies
			 *             not self.BitWidth.oclIsUndefined() and self.BitWidth > 0
			 *           )
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'BitWidth must match the declared type.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___BIT_WIDTH_MATCHES_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					/*@Caught*/ Object CAUGHT_and_7;
					try {
						/*@Caught*/ Object CAUGHT_and_5;
						try {
							/*@Caught*/ Object CAUGHT_and_3;
							try {
								/*@Caught*/ Object CAUGHT_and_1;
								try {
									/*@Caught*/ Object CAUGHT_implies;
									try {
										final /*@NonInvalid*/ ESignalType Type = this.getType();
										final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type = Type == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type.getName()));
										final /*@NonInvalid*/ boolean eq = BOXED_Type == MymetamodelTables.ELITid_u8;
										final /*@Thrown*/ Boolean implies;
										if (!eq) {
											implies = ValueUtil.TRUE_VALUE;
										}
										else {
											/*@Caught*/ Object CAUGHT_and;
											try {
												final /*@NonInvalid*/ Integer BitWidth_0 = this.getBitWidth();
												final /*@NonInvalid*/ boolean oclIsUndefined = BitWidth_0 == null;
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
													final /*@NonInvalid*/ IntegerValue BOXED_BitWidth_0 = BitWidth_0 == null ? null : ValueUtil.integerValueOf(BitWidth_0);
													final /*@NonInvalid*/ boolean eq_0 = MymetamodelTables.INT_8.equals(BOXED_BitWidth_0);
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
												CAUGHT_and = and;
											}
											catch (Exception e) {
												CAUGHT_and = ValueUtil.createInvalidValue(e);
											}
											if (CAUGHT_and == ValueUtil.TRUE_VALUE) {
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
										CAUGHT_implies = implies;
									}
									catch (Exception e) {
										CAUGHT_implies = ValueUtil.createInvalidValue(e);
									}
									final /*@Thrown*/ Boolean and_1;
									if (CAUGHT_implies == ValueUtil.FALSE_VALUE) {
										and_1 = ValueUtil.FALSE_VALUE;
									}
									else {
										/*@Caught*/ Object CAUGHT_implies_0;
										try {
											final /*@NonInvalid*/ ESignalType Type_0 = this.getType();
											final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type_0 = Type_0 == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type_0.getName()));
											final /*@NonInvalid*/ boolean eq_1 = BOXED_Type_0 == MymetamodelTables.ELITid_u16;
											final /*@Thrown*/ Boolean implies_0;
											if (!eq_1) {
												implies_0 = ValueUtil.TRUE_VALUE;
											}
											else {
												/*@Caught*/ Object CAUGHT_and_0;
												try {
													final /*@NonInvalid*/ Integer BitWidth_2 = this.getBitWidth();
													final /*@NonInvalid*/ boolean oclIsUndefined_0 = BitWidth_2 == null;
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
													final /*@Thrown*/ Boolean and_0;
													if (not_0 == ValueUtil.FALSE_VALUE) {
														and_0 = ValueUtil.FALSE_VALUE;
													}
													else {
														final /*@NonInvalid*/ IntegerValue BOXED_BitWidth_2 = BitWidth_2 == null ? null : ValueUtil.integerValueOf(BitWidth_2);
														final /*@NonInvalid*/ boolean eq_2 = MymetamodelTables.INT_16.equals(BOXED_BitWidth_2);
														if (!eq_2) {
															and_0 = ValueUtil.FALSE_VALUE;
														}
														else {
															if (not_0 == null) {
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
													implies_0 = ValueUtil.TRUE_VALUE;
												}
												else {
													if (CAUGHT_and_0 instanceof InvalidValueException) {
														throw (InvalidValueException)CAUGHT_and_0;
													}
													if (CAUGHT_and_0 == null) {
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
											and_1 = ValueUtil.FALSE_VALUE;
										}
										else {
											if (CAUGHT_implies instanceof InvalidValueException) {
												throw (InvalidValueException)CAUGHT_implies;
											}
											if (CAUGHT_implies_0 instanceof InvalidValueException) {
												throw (InvalidValueException)CAUGHT_implies_0;
											}
											if ((CAUGHT_implies == null) || (CAUGHT_implies_0 == null)) {
												and_1 = null;
											}
											else {
												and_1 = ValueUtil.TRUE_VALUE;
											}
										}
									}
									CAUGHT_and_1 = and_1;
								}
								catch (Exception e) {
									CAUGHT_and_1 = ValueUtil.createInvalidValue(e);
								}
								final /*@Thrown*/ Boolean and_3;
								if (CAUGHT_and_1 == ValueUtil.FALSE_VALUE) {
									and_3 = ValueUtil.FALSE_VALUE;
								}
								else {
									/*@Caught*/ Object CAUGHT_implies_1;
									try {
										final /*@NonInvalid*/ ESignalType Type_1 = this.getType();
										final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type_1 = Type_1 == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type_1.getName()));
										final /*@NonInvalid*/ boolean eq_3 = BOXED_Type_1 == MymetamodelTables.ELITid_u32;
										final /*@Thrown*/ Boolean implies_1;
										if (!eq_3) {
											implies_1 = ValueUtil.TRUE_VALUE;
										}
										else {
											/*@Caught*/ Object CAUGHT_and_2;
											try {
												final /*@NonInvalid*/ Integer BitWidth_4 = this.getBitWidth();
												final /*@NonInvalid*/ boolean oclIsUndefined_1 = BitWidth_4 == null;
												final /*@NonInvalid*/ Boolean not_1;
												if (!oclIsUndefined_1) {
													not_1 = ValueUtil.TRUE_VALUE;
												}
												else {
													if (oclIsUndefined_1) {
														not_1 = ValueUtil.FALSE_VALUE;
													}
													else {
														not_1 = null;
													}
												}
												final /*@Thrown*/ Boolean and_2;
												if (not_1 == ValueUtil.FALSE_VALUE) {
													and_2 = ValueUtil.FALSE_VALUE;
												}
												else {
													final /*@NonInvalid*/ IntegerValue BOXED_BitWidth_4 = BitWidth_4 == null ? null : ValueUtil.integerValueOf(BitWidth_4);
													final /*@NonInvalid*/ boolean eq_4 = MymetamodelTables.INT_32.equals(BOXED_BitWidth_4);
													if (!eq_4) {
														and_2 = ValueUtil.FALSE_VALUE;
													}
													else {
														if (not_1 == null) {
															and_2 = null;
														}
														else {
															and_2 = ValueUtil.TRUE_VALUE;
														}
													}
												}
												CAUGHT_and_2 = and_2;
											}
											catch (Exception e) {
												CAUGHT_and_2 = ValueUtil.createInvalidValue(e);
											}
											if (CAUGHT_and_2 == ValueUtil.TRUE_VALUE) {
												implies_1 = ValueUtil.TRUE_VALUE;
											}
											else {
												if (CAUGHT_and_2 instanceof InvalidValueException) {
													throw (InvalidValueException)CAUGHT_and_2;
												}
												if (CAUGHT_and_2 == null) {
													implies_1 = null;
												}
												else {
													implies_1 = ValueUtil.FALSE_VALUE;
												}
											}
										}
										CAUGHT_implies_1 = implies_1;
									}
									catch (Exception e) {
										CAUGHT_implies_1 = ValueUtil.createInvalidValue(e);
									}
									if (CAUGHT_implies_1 == ValueUtil.FALSE_VALUE) {
										and_3 = ValueUtil.FALSE_VALUE;
									}
									else {
										if (CAUGHT_and_1 instanceof InvalidValueException) {
											throw (InvalidValueException)CAUGHT_and_1;
										}
										if (CAUGHT_implies_1 instanceof InvalidValueException) {
											throw (InvalidValueException)CAUGHT_implies_1;
										}
										if ((CAUGHT_and_1 == null) || (CAUGHT_implies_1 == null)) {
											and_3 = null;
										}
										else {
											and_3 = ValueUtil.TRUE_VALUE;
										}
									}
								}
								CAUGHT_and_3 = and_3;
							}
							catch (Exception e) {
								CAUGHT_and_3 = ValueUtil.createInvalidValue(e);
							}
							final /*@Thrown*/ Boolean and_5;
							if (CAUGHT_and_3 == ValueUtil.FALSE_VALUE) {
								and_5 = ValueUtil.FALSE_VALUE;
							}
							else {
								/*@Caught*/ Object CAUGHT_implies_2;
								try {
									final /*@NonInvalid*/ ESignalType Type_2 = this.getType();
									final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type_2 = Type_2 == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type_2.getName()));
									final /*@NonInvalid*/ boolean eq_5 = BOXED_Type_2 == MymetamodelTables.ELITid_u64;
									final /*@Thrown*/ Boolean implies_2;
									if (!eq_5) {
										implies_2 = ValueUtil.TRUE_VALUE;
									}
									else {
										/*@Caught*/ Object CAUGHT_and_4;
										try {
											final /*@NonInvalid*/ Integer BitWidth_6 = this.getBitWidth();
											final /*@NonInvalid*/ boolean oclIsUndefined_2 = BitWidth_6 == null;
											final /*@NonInvalid*/ Boolean not_2;
											if (!oclIsUndefined_2) {
												not_2 = ValueUtil.TRUE_VALUE;
											}
											else {
												if (oclIsUndefined_2) {
													not_2 = ValueUtil.FALSE_VALUE;
												}
												else {
													not_2 = null;
												}
											}
											final /*@Thrown*/ Boolean and_4;
											if (not_2 == ValueUtil.FALSE_VALUE) {
												and_4 = ValueUtil.FALSE_VALUE;
											}
											else {
												final /*@NonInvalid*/ IntegerValue BOXED_BitWidth_6 = BitWidth_6 == null ? null : ValueUtil.integerValueOf(BitWidth_6);
												final /*@NonInvalid*/ boolean eq_6 = MymetamodelTables.INT_64.equals(BOXED_BitWidth_6);
												if (!eq_6) {
													and_4 = ValueUtil.FALSE_VALUE;
												}
												else {
													if (not_2 == null) {
														and_4 = null;
													}
													else {
														and_4 = ValueUtil.TRUE_VALUE;
													}
												}
											}
											CAUGHT_and_4 = and_4;
										}
										catch (Exception e) {
											CAUGHT_and_4 = ValueUtil.createInvalidValue(e);
										}
										if (CAUGHT_and_4 == ValueUtil.TRUE_VALUE) {
											implies_2 = ValueUtil.TRUE_VALUE;
										}
										else {
											if (CAUGHT_and_4 instanceof InvalidValueException) {
												throw (InvalidValueException)CAUGHT_and_4;
											}
											if (CAUGHT_and_4 == null) {
												implies_2 = null;
											}
											else {
												implies_2 = ValueUtil.FALSE_VALUE;
											}
										}
									}
									CAUGHT_implies_2 = implies_2;
								}
								catch (Exception e) {
									CAUGHT_implies_2 = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_implies_2 == ValueUtil.FALSE_VALUE) {
									and_5 = ValueUtil.FALSE_VALUE;
								}
								else {
									if (CAUGHT_and_3 instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_and_3;
									}
									if (CAUGHT_implies_2 instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_implies_2;
									}
									if ((CAUGHT_and_3 == null) || (CAUGHT_implies_2 == null)) {
										and_5 = null;
									}
									else {
										and_5 = ValueUtil.TRUE_VALUE;
									}
								}
							}
							CAUGHT_and_5 = and_5;
						}
						catch (Exception e) {
							CAUGHT_and_5 = ValueUtil.createInvalidValue(e);
						}
						final /*@Thrown*/ Boolean and_7;
						if (CAUGHT_and_5 == ValueUtil.FALSE_VALUE) {
							and_7 = ValueUtil.FALSE_VALUE;
						}
						else {
							/*@Caught*/ Object CAUGHT_implies_3;
							try {
								final /*@NonInvalid*/ ESignalType Type_3 = this.getType();
								final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type_3 = Type_3 == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type_3.getName()));
								final /*@NonInvalid*/ boolean eq_7 = BOXED_Type_3 == MymetamodelTables.ELITid_u128;
								final /*@Thrown*/ Boolean implies_3;
								if (!eq_7) {
									implies_3 = ValueUtil.TRUE_VALUE;
								}
								else {
									/*@Caught*/ Object CAUGHT_and_6;
									try {
										final /*@NonInvalid*/ Integer BitWidth_8 = this.getBitWidth();
										final /*@NonInvalid*/ boolean oclIsUndefined_3 = BitWidth_8 == null;
										final /*@NonInvalid*/ Boolean not_3;
										if (!oclIsUndefined_3) {
											not_3 = ValueUtil.TRUE_VALUE;
										}
										else {
											if (oclIsUndefined_3) {
												not_3 = ValueUtil.FALSE_VALUE;
											}
											else {
												not_3 = null;
											}
										}
										final /*@Thrown*/ Boolean and_6;
										if (not_3 == ValueUtil.FALSE_VALUE) {
											and_6 = ValueUtil.FALSE_VALUE;
										}
										else {
											final /*@NonInvalid*/ IntegerValue BOXED_BitWidth_8 = BitWidth_8 == null ? null : ValueUtil.integerValueOf(BitWidth_8);
											final /*@NonInvalid*/ boolean eq_8 = MymetamodelTables.INT_128.equals(BOXED_BitWidth_8);
											if (!eq_8) {
												and_6 = ValueUtil.FALSE_VALUE;
											}
											else {
												if (not_3 == null) {
													and_6 = null;
												}
												else {
													and_6 = ValueUtil.TRUE_VALUE;
												}
											}
										}
										CAUGHT_and_6 = and_6;
									}
									catch (Exception e) {
										CAUGHT_and_6 = ValueUtil.createInvalidValue(e);
									}
									if (CAUGHT_and_6 == ValueUtil.TRUE_VALUE) {
										implies_3 = ValueUtil.TRUE_VALUE;
									}
									else {
										if (CAUGHT_and_6 instanceof InvalidValueException) {
											throw (InvalidValueException)CAUGHT_and_6;
										}
										if (CAUGHT_and_6 == null) {
											implies_3 = null;
										}
										else {
											implies_3 = ValueUtil.FALSE_VALUE;
										}
									}
								}
								CAUGHT_implies_3 = implies_3;
							}
							catch (Exception e) {
								CAUGHT_implies_3 = ValueUtil.createInvalidValue(e);
							}
							if (CAUGHT_implies_3 == ValueUtil.FALSE_VALUE) {
								and_7 = ValueUtil.FALSE_VALUE;
							}
							else {
								if (CAUGHT_and_5 instanceof InvalidValueException) {
									throw (InvalidValueException)CAUGHT_and_5;
								}
								if (CAUGHT_implies_3 instanceof InvalidValueException) {
									throw (InvalidValueException)CAUGHT_implies_3;
								}
								if ((CAUGHT_and_5 == null) || (CAUGHT_implies_3 == null)) {
									and_7 = null;
								}
								else {
									and_7 = ValueUtil.TRUE_VALUE;
								}
							}
						}
						CAUGHT_and_7 = and_7;
					}
					catch (Exception e) {
						CAUGHT_and_7 = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean status;
					if (CAUGHT_and_7 == ValueUtil.FALSE_VALUE) {
						status = ValueUtil.FALSE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_implies_4;
						try {
							final /*@NonInvalid*/ ESignalType Type_4 = this.getType();
							final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type_4 = Type_4 == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type_4.getName()));
							final /*@NonInvalid*/ boolean eq_9 = BOXED_Type_4 == MymetamodelTables.ELITid_Bits;
							final /*@Thrown*/ Boolean implies_4;
							if (!eq_9) {
								implies_4 = ValueUtil.TRUE_VALUE;
							}
							else {
								/*@Caught*/ Object CAUGHT_and_8;
								try {
									final /*@NonInvalid*/ Integer BitWidth_9 = this.getBitWidth();
									final /*@NonInvalid*/ boolean oclIsUndefined_4 = BitWidth_9 == null;
									final /*@NonInvalid*/ Boolean not_4;
									if (!oclIsUndefined_4) {
										not_4 = ValueUtil.TRUE_VALUE;
									}
									else {
										if (oclIsUndefined_4) {
											not_4 = ValueUtil.FALSE_VALUE;
										}
										else {
											not_4 = null;
										}
									}
									final /*@Thrown*/ Boolean and_8;
									if (not_4 == ValueUtil.FALSE_VALUE) {
										and_8 = ValueUtil.FALSE_VALUE;
									}
									else {
										/*@Caught*/ Object CAUGHT_gt;
										try {
											if (BitWidth_9 == null) {
												throw new InvalidValueException("Null \'\'OclComparable\'\' rather than \'\'OclVoid\'\' value required");
											}
											final /*@Thrown*/ IntegerValue BOXED_BitWidth_10 = ValueUtil.integerValueOf(BitWidth_9);
											final /*@Thrown*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, BOXED_BitWidth_10, MymetamodelTables.INT_0).booleanValue();
											CAUGHT_gt = gt;
										}
										catch (Exception e) {
											CAUGHT_gt = ValueUtil.createInvalidValue(e);
										}
										if (CAUGHT_gt == ValueUtil.FALSE_VALUE) {
											and_8 = ValueUtil.FALSE_VALUE;
										}
										else {
											if (CAUGHT_gt instanceof InvalidValueException) {
												throw (InvalidValueException)CAUGHT_gt;
											}
											if (not_4 == null) {
												and_8 = null;
											}
											else {
												and_8 = ValueUtil.TRUE_VALUE;
											}
										}
									}
									CAUGHT_and_8 = and_8;
								}
								catch (Exception e) {
									CAUGHT_and_8 = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_and_8 == ValueUtil.TRUE_VALUE) {
									implies_4 = ValueUtil.TRUE_VALUE;
								}
								else {
									if (CAUGHT_and_8 instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_and_8;
									}
									if (CAUGHT_and_8 == null) {
										implies_4 = null;
									}
									else {
										implies_4 = ValueUtil.FALSE_VALUE;
									}
								}
							}
							CAUGHT_implies_4 = implies_4;
						}
						catch (Exception e) {
							CAUGHT_implies_4 = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_implies_4 == ValueUtil.FALSE_VALUE) {
							status = ValueUtil.FALSE_VALUE;
						}
						else {
							if (CAUGHT_and_7 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_and_7;
							}
							if (CAUGHT_implies_4 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_implies_4;
							}
							if ((CAUGHT_and_7 == null) || (CAUGHT_implies_4 == null)) {
								status = null;
							}
							else {
								status = ValueUtil.TRUE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq_10 = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_10) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_BitWidth_32_must_32_match_32_the_32_declared_32_type, status);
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
	public boolean NameIsSet(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::NameIsSet";
		try {
			/**
			 *
			 * inv NameIsSet:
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
			 *             Tuple{message = 'Each signal must have a non-empty name to be valid.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___NAME_IS_SET__DIAGNOSTICCHAIN_MAP);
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Each_32_signal_32_must_32_have_32_a_32_non_m_empty_32_name_32_to_32_be_32_valid, status);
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
	public boolean ArrayElementTypeCannotBeArray(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::ArrayElementTypeCannotBeArray";
		try {
			/**
			 *
			 * inv ArrayElementTypeCannotBeArray:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let status : Boolean[?] = self.Type = ESignalType::Array implies
			 *           not self.ElementType.oclIsUndefined() and self.ElementType <> ESignalType::Array
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Nested arrays are not supported.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___ARRAY_ELEMENT_TYPE_CANNOT_BE_ARRAY__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ ESignalType Type = this.getType();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_Type = Type == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(Type.getName()));
					final /*@NonInvalid*/ boolean eq = BOXED_Type == MymetamodelTables.ELITid_Array;
					final /*@Thrown*/ Boolean status;
					if (!eq) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_and;
						try {
							final /*@NonInvalid*/ ESignalType ElementType_0 = this.getElementType();
							final /*@NonInvalid*/ boolean oclIsUndefined = ElementType_0 == null;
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
								final /*@NonInvalid*/ EnumerationLiteralId BOXED_ElementType_0 = ElementType_0 == null ? null : MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId(ClassUtil.nonNullState(ElementType_0.getName()));
								final /*@NonInvalid*/ boolean ne = BOXED_ElementType_0 != MymetamodelTables.ELITid_Array;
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
						if (CAUGHT_and == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_and instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_and;
							}
							if (CAUGHT_and == null) {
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Nested_32_arrays_32_are_32_not_32_supported, status);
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
	public boolean SignalIsUsed(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Signal::SignalIsUsed";
		try {
			/**
			 *
			 * inv SignalIsUsed:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let status : Boolean[?] = self.Direction = EDirection::Output or
			 *           let
			 *             inComparison : Boolean[?] = self.circuit.constraintBlock.comparisons->exists(c | c.Lhs = self.Name or c.Rhs = self.Name)
			 *           in
			 *             let
			 *               inLetBinding : Boolean[?] = self.circuit.constraintBlock.letBindings->exists(l | l.Value = self.Name or l.Name = self.Name)
			 *             in
			 *               let
			 *                 inMux : Boolean[?] = self.circuit.constraintBlock.muxExpressions->exists(m | m.Condition = self.Name or m.TrueBranch = self.Name or m.FalseBranch = self.Name)
			 *               in inComparison or inLetBinding or inMux
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'Signal is declared but never referenced in any constraint.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.SIGNAL___SIGNAL_IS_USED__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ EDirection Direction = this.getDirection();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_Direction = Direction == null ? null : MymetamodelTables.ENUMid_EDirection.getEnumerationLiteralId(ClassUtil.nonNullState(Direction.getName()));
					final /*@NonInvalid*/ boolean eq = BOXED_Direction == MymetamodelTables.ELITid_Output;
					final /*@Thrown*/ Boolean status;
					if (eq) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						/*@Caught*/ Object CAUGHT_or_4;
						try {
							/*@Caught*/ Object CAUGHT_inComparison;
							try {
								final /*@NonInvalid*/ Circuit circuit = this.getCircuit();
								final /*@NonInvalid*/ ConstraintBlock constraintBlock = circuit.getConstraintBlock();
								final /*@NonInvalid*/ List<Comparison> comparisons = constraintBlock.getComparisons();
								final /*@NonInvalid*/ OrderedSetValue BOXED_comparisons = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_Comparison, comparisons);
								/*@Thrown*/ Object accumulator = ValueUtil.FALSE_VALUE;
								Iterator<Object> ITERATOR_c = BOXED_comparisons.iterator();
								/*@Thrown*/ Boolean inComparison;
								while (true) {
									if (!ITERATOR_c.hasNext()) {
										if (accumulator == null) {
											inComparison = null;
										}
										else if (accumulator == ValueUtil.FALSE_VALUE) {
											inComparison = ValueUtil.FALSE_VALUE;
										}
										else {
											throw (InvalidValueException)accumulator;
										}
										break;
									}
									/*@NonInvalid*/ Comparison c = (Comparison)ITERATOR_c.next();
									/**
									 * c.Lhs = self.Name or c.Rhs = self.Name
									 */
									final /*@NonInvalid*/ String Name_0 = this.getName();
									final /*@NonInvalid*/ String Lhs = c.getLhs();
									final /*@NonInvalid*/ boolean eq_0 = (Lhs != null) ? Lhs.equals(Name_0) : (Name_0 == null);
									final /*@NonInvalid*/ Boolean or;
									if (eq_0) {
										or = ValueUtil.TRUE_VALUE;
									}
									else {
										final /*@NonInvalid*/ String Rhs = c.getRhs();
										final /*@NonInvalid*/ boolean eq_1 = (Rhs != null) ? Rhs.equals(Name_0) : (Name_0 == null);
										if (eq_1) {
											or = ValueUtil.TRUE_VALUE;
										}
										else {
											or = ValueUtil.FALSE_VALUE;
										}
									}
									//
									if (or == ValueUtil.TRUE_VALUE) {					// Normal successful body evaluation result
										inComparison = ValueUtil.TRUE_VALUE;
										break;														// Stop immediately
									}
									else if (or == ValueUtil.FALSE_VALUE) {				// Normal unsuccessful body evaluation result
										;															// Carry on
									}
									else if (or == null) {								// Abnormal null body evaluation result
										if (accumulator == ValueUtil.FALSE_VALUE) {
											accumulator = null;										// Cache a null failure
										}
									}
									else {															// Impossible badly typed result
										accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
									}
								}
								CAUGHT_inComparison = inComparison;
							}
							catch (Exception e) {
								CAUGHT_inComparison = ValueUtil.createInvalidValue(e);
							}
							/*@Caught*/ Object CAUGHT_inLetBinding;
							try {
								final /*@NonInvalid*/ Circuit circuit_0 = this.getCircuit();
								final /*@NonInvalid*/ ConstraintBlock constraintBlock_0 = circuit_0.getConstraintBlock();
								final /*@NonInvalid*/ List<LetBinding> letBindings = constraintBlock_0.getLetBindings();
								final /*@NonInvalid*/ OrderedSetValue BOXED_letBindings = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_LetBinding, letBindings);
								/*@Thrown*/ Object accumulator_0 = ValueUtil.FALSE_VALUE;
								Iterator<Object> ITERATOR_l = BOXED_letBindings.iterator();
								/*@Thrown*/ Boolean inLetBinding;
								while (true) {
									if (!ITERATOR_l.hasNext()) {
										if (accumulator_0 == null) {
											inLetBinding = null;
										}
										else if (accumulator_0 == ValueUtil.FALSE_VALUE) {
											inLetBinding = ValueUtil.FALSE_VALUE;
										}
										else {
											throw (InvalidValueException)accumulator_0;
										}
										break;
									}
									/*@NonInvalid*/ LetBinding l = (LetBinding)ITERATOR_l.next();
									/**
									 * l.Value = self.Name or l.Name = self.Name
									 */
									final /*@NonInvalid*/ String Name_3 = this.getName();
									final /*@NonInvalid*/ String Value = l.getValue();
									final /*@NonInvalid*/ boolean eq_2 = (Value != null) ? Value.equals(Name_3) : (Name_3 == null);
									final /*@NonInvalid*/ Boolean or_0;
									if (eq_2) {
										or_0 = ValueUtil.TRUE_VALUE;
									}
									else {
										final /*@NonInvalid*/ String Name_2 = l.getName();
										final /*@NonInvalid*/ boolean eq_3 = (Name_2 != null) ? Name_2.equals(Name_3) : (Name_3 == null);
										if (eq_3) {
											or_0 = ValueUtil.TRUE_VALUE;
										}
										else {
											or_0 = ValueUtil.FALSE_VALUE;
										}
									}
									//
									if (or_0 == ValueUtil.TRUE_VALUE) {					// Normal successful body evaluation result
										inLetBinding = ValueUtil.TRUE_VALUE;
										break;														// Stop immediately
									}
									else if (or_0 == ValueUtil.FALSE_VALUE) {				// Normal unsuccessful body evaluation result
										;															// Carry on
									}
									else if (or_0 == null) {								// Abnormal null body evaluation result
										if (accumulator_0 == ValueUtil.FALSE_VALUE) {
											accumulator_0 = null;										// Cache a null failure
										}
									}
									else {															// Impossible badly typed result
										accumulator_0 = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
									}
								}
								CAUGHT_inLetBinding = inLetBinding;
							}
							catch (Exception e) {
								CAUGHT_inLetBinding = ValueUtil.createInvalidValue(e);
							}
							/*@Caught*/ Object CAUGHT_inMux;
							try {
								final /*@NonInvalid*/ Circuit circuit_1 = this.getCircuit();
								final /*@NonInvalid*/ ConstraintBlock constraintBlock_1 = circuit_1.getConstraintBlock();
								final /*@NonInvalid*/ List<MuxExpression> muxExpressions = constraintBlock_1.getMuxExpressions();
								final /*@NonInvalid*/ OrderedSetValue BOXED_muxExpressions = idResolver.createOrderedSetOfAll(MymetamodelTables.ORD_CLSSid_MuxExpression, muxExpressions);
								/*@Thrown*/ Object accumulator_1 = ValueUtil.FALSE_VALUE;
								Iterator<Object> ITERATOR_m = BOXED_muxExpressions.iterator();
								/*@Thrown*/ Boolean inMux;
								while (true) {
									if (!ITERATOR_m.hasNext()) {
										if (accumulator_1 == null) {
											inMux = null;
										}
										else if (accumulator_1 == ValueUtil.FALSE_VALUE) {
											inMux = ValueUtil.FALSE_VALUE;
										}
										else {
											throw (InvalidValueException)accumulator_1;
										}
										break;
									}
									/*@NonInvalid*/ MuxExpression m = (MuxExpression)ITERATOR_m.next();
									/**
									 * m.Condition = self.Name or m.TrueBranch = self.Name or m.FalseBranch = self.Name
									 */
									/*@Caught*/ Object CAUGHT_or_2;
									try {
										final /*@NonInvalid*/ String Name_6 = this.getName();
										final /*@NonInvalid*/ String Condition = m.getCondition();
										final /*@NonInvalid*/ boolean eq_4 = (Condition != null) ? Condition.equals(Name_6) : (Name_6 == null);
										final /*@NonInvalid*/ Boolean or_1;
										if (eq_4) {
											or_1 = ValueUtil.TRUE_VALUE;
										}
										else {
											final /*@NonInvalid*/ String TrueBranch = m.getTrueBranch();
											final /*@NonInvalid*/ boolean eq_5 = (TrueBranch != null) ? TrueBranch.equals(Name_6) : (Name_6 == null);
											if (eq_5) {
												or_1 = ValueUtil.TRUE_VALUE;
											}
											else {
												or_1 = ValueUtil.FALSE_VALUE;
											}
										}
										final /*@Thrown*/ Boolean or_2;
										if (or_1 == ValueUtil.TRUE_VALUE) {
											or_2 = ValueUtil.TRUE_VALUE;
										}
										else {
											final /*@NonInvalid*/ String FalseBranch = m.getFalseBranch();
											final /*@NonInvalid*/ boolean eq_6 = (FalseBranch != null) ? FalseBranch.equals(Name_6) : (Name_6 == null);
											if (eq_6) {
												or_2 = ValueUtil.TRUE_VALUE;
											}
											else {
												if (or_1 == null) {
													or_2 = null;
												}
												else {
													or_2 = ValueUtil.FALSE_VALUE;
												}
											}
										}
										CAUGHT_or_2 = or_2;
									}
									catch (Exception e) {
										CAUGHT_or_2 = ValueUtil.createInvalidValue(e);
									}
									//
									if (CAUGHT_or_2 == ValueUtil.TRUE_VALUE) {					// Normal successful body evaluation result
										inMux = ValueUtil.TRUE_VALUE;
										break;														// Stop immediately
									}
									else if (CAUGHT_or_2 == ValueUtil.FALSE_VALUE) {				// Normal unsuccessful body evaluation result
										;															// Carry on
									}
									else if (CAUGHT_or_2 == null) {								// Abnormal null body evaluation result
										if (accumulator_1 == ValueUtil.FALSE_VALUE) {
											accumulator_1 = null;										// Cache a null failure
										}
									}
									else if (CAUGHT_or_2 instanceof InvalidValueException) {		// Abnormal exception evaluation result
										accumulator_1 = CAUGHT_or_2;									// Cache an exception failure
									}
									else {															// Impossible badly typed result
										accumulator_1 = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
									}
								}
								CAUGHT_inMux = inMux;
							}
							catch (Exception e) {
								CAUGHT_inMux = ValueUtil.createInvalidValue(e);
							}
							/*@Caught*/ Object CAUGHT_or_3;
							try {
								final /*@Thrown*/ Boolean or_3;
								if (CAUGHT_inComparison == ValueUtil.TRUE_VALUE) {
									or_3 = ValueUtil.TRUE_VALUE;
								}
								else {
									if (CAUGHT_inLetBinding == ValueUtil.TRUE_VALUE) {
										or_3 = ValueUtil.TRUE_VALUE;
									}
									else {
										if (CAUGHT_inComparison instanceof InvalidValueException) {
											throw (InvalidValueException)CAUGHT_inComparison;
										}
										if (CAUGHT_inLetBinding instanceof InvalidValueException) {
											throw (InvalidValueException)CAUGHT_inLetBinding;
										}
										if ((CAUGHT_inComparison == null) || (CAUGHT_inLetBinding == null)) {
											or_3 = null;
										}
										else {
											or_3 = ValueUtil.FALSE_VALUE;
										}
									}
								}
								CAUGHT_or_3 = or_3;
							}
							catch (Exception e) {
								CAUGHT_or_3 = ValueUtil.createInvalidValue(e);
							}
							final /*@Thrown*/ Boolean or_4;
							if (CAUGHT_or_3 == ValueUtil.TRUE_VALUE) {
								or_4 = ValueUtil.TRUE_VALUE;
							}
							else {
								if (CAUGHT_inMux == ValueUtil.TRUE_VALUE) {
									or_4 = ValueUtil.TRUE_VALUE;
								}
								else {
									if (CAUGHT_or_3 instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_or_3;
									}
									if (CAUGHT_inMux instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_inMux;
									}
									if ((CAUGHT_or_3 == null) || (CAUGHT_inMux == null)) {
										or_4 = null;
									}
									else {
										or_4 = ValueUtil.FALSE_VALUE;
									}
								}
							}
							CAUGHT_or_4 = or_4;
						}
						catch (Exception e) {
							CAUGHT_or_4 = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_or_4 == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if (CAUGHT_or_4 instanceof InvalidValueException) {
								throw (InvalidValueException)CAUGHT_or_4;
							}
							if (CAUGHT_or_4 == null) {
								status = null;
							}
							else {
								status = ValueUtil.FALSE_VALUE;
							}
						}
					}
					final /*@Thrown*/ boolean eq_7 = status == Boolean.TRUE;
					/*@Thrown*/ Object local_1;
					if (eq_7) {
						local_1 = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_Signal_32_is_32_declared_32_but_32_never_32_referenced_32_in_32_any_32_constraint, status);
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
			case MymetamodelPackage.SIGNAL__CIRCUIT:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetCircuit((Circuit)otherEnd, msgs);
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
			case MymetamodelPackage.SIGNAL__CIRCUIT:
				return basicSetCircuit(null, msgs);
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
			case MymetamodelPackage.SIGNAL__CIRCUIT:
				return eInternalContainer().eInverseRemove(this, MymetamodelPackage.CIRCUIT__SIGNALS, Circuit.class, msgs);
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
			case MymetamodelPackage.SIGNAL__VISIBILITY:
				return getVisibility();
			case MymetamodelPackage.SIGNAL__DIRECTION:
				return getDirection();
			case MymetamodelPackage.SIGNAL__TYPE:
				return getType();
			case MymetamodelPackage.SIGNAL__NAME:
				return getName();
			case MymetamodelPackage.SIGNAL__CIRCUIT:
				return getCircuit();
			case MymetamodelPackage.SIGNAL__BIT_WIDTH:
				return getBitWidth();
			case MymetamodelPackage.SIGNAL__ARRAY_SIZE:
				return getArraySize();
			case MymetamodelPackage.SIGNAL__ELEMENT_TYPE:
				return getElementType();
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
			case MymetamodelPackage.SIGNAL__VISIBILITY:
				setVisibility((EVisibility)newValue);
				return;
			case MymetamodelPackage.SIGNAL__DIRECTION:
				setDirection((EDirection)newValue);
				return;
			case MymetamodelPackage.SIGNAL__TYPE:
				setType((ESignalType)newValue);
				return;
			case MymetamodelPackage.SIGNAL__NAME:
				setName((String)newValue);
				return;
			case MymetamodelPackage.SIGNAL__CIRCUIT:
				setCircuit((Circuit)newValue);
				return;
			case MymetamodelPackage.SIGNAL__BIT_WIDTH:
				setBitWidth((Integer)newValue);
				return;
			case MymetamodelPackage.SIGNAL__ARRAY_SIZE:
				setArraySize((Integer)newValue);
				return;
			case MymetamodelPackage.SIGNAL__ELEMENT_TYPE:
				setElementType((ESignalType)newValue);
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
			case MymetamodelPackage.SIGNAL__VISIBILITY:
				setVisibility(VISIBILITY_EDEFAULT);
				return;
			case MymetamodelPackage.SIGNAL__DIRECTION:
				setDirection(DIRECTION_EDEFAULT);
				return;
			case MymetamodelPackage.SIGNAL__TYPE:
				setType(TYPE_EDEFAULT);
				return;
			case MymetamodelPackage.SIGNAL__NAME:
				setName(NAME_EDEFAULT);
				return;
			case MymetamodelPackage.SIGNAL__CIRCUIT:
				setCircuit((Circuit)null);
				return;
			case MymetamodelPackage.SIGNAL__BIT_WIDTH:
				setBitWidth(BIT_WIDTH_EDEFAULT);
				return;
			case MymetamodelPackage.SIGNAL__ARRAY_SIZE:
				setArraySize(ARRAY_SIZE_EDEFAULT);
				return;
			case MymetamodelPackage.SIGNAL__ELEMENT_TYPE:
				setElementType(ELEMENT_TYPE_EDEFAULT);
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
			case MymetamodelPackage.SIGNAL__VISIBILITY:
				return visibility != VISIBILITY_EDEFAULT;
			case MymetamodelPackage.SIGNAL__DIRECTION:
				return direction != DIRECTION_EDEFAULT;
			case MymetamodelPackage.SIGNAL__TYPE:
				return type != TYPE_EDEFAULT;
			case MymetamodelPackage.SIGNAL__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case MymetamodelPackage.SIGNAL__CIRCUIT:
				return getCircuit() != null;
			case MymetamodelPackage.SIGNAL__BIT_WIDTH:
				return BIT_WIDTH_EDEFAULT == null ? bitWidth != null : !BIT_WIDTH_EDEFAULT.equals(bitWidth);
			case MymetamodelPackage.SIGNAL__ARRAY_SIZE:
				return ARRAY_SIZE_EDEFAULT == null ? arraySize != null : !ARRAY_SIZE_EDEFAULT.equals(arraySize);
			case MymetamodelPackage.SIGNAL__ELEMENT_TYPE:
				return elementType != ELEMENT_TYPE_EDEFAULT;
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
			case MymetamodelPackage.SIGNAL___BIT_WIDTH_ONLY_FOR_BITS_OR_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP:
				return BitWidthOnlyForBitsOrUnsignedType((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___NO_RESERVED_KEYWORDS__DIAGNOSTICCHAIN_MAP:
				return NoReservedKeywords((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___BIT_WIDTH_REQUIRED_FOR_BITS__DIAGNOSTICCHAIN_MAP:
				return BitWidthRequiredForBits((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___NO_NAMESPACE_COLLISION__DIAGNOSTICCHAIN_MAP:
				return NoNamespaceCollision((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___ARRAY_REQUIRES_SIZE_AND_ELEMENT_TYPE__DIAGNOSTICCHAIN_MAP:
				return ArrayRequiresSizeAndElementType((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___ARRAY_SIZE_ONLY_FOR_ARRAY_TYPE__DIAGNOSTICCHAIN_MAP:
				return ArraySizeOnlyForArrayType((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___INTERMEDIATE_MUST_BE_PRIVATE__DIAGNOSTICCHAIN_MAP:
				return IntermediateMustBePrivate((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___OUTPUT_MUST_BE_PUBLIC__DIAGNOSTICCHAIN_MAP:
				return OutputMustBePublic((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___UNDEFINED_DIRECTION_IS_PRIVATE__DIAGNOSTICCHAIN_MAP:
				return UndefinedDirectionIsPrivate((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___BIT_WIDTH_MATCHES_UNSIGNED_TYPE__DIAGNOSTICCHAIN_MAP:
				return BitWidthMatchesUnsignedType((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___NAME_IS_SET__DIAGNOSTICCHAIN_MAP:
				return NameIsSet((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___ARRAY_ELEMENT_TYPE_CANNOT_BE_ARRAY__DIAGNOSTICCHAIN_MAP:
				return ArrayElementTypeCannotBeArray((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.SIGNAL___SIGNAL_IS_USED__DIAGNOSTICCHAIN_MAP:
				return SignalIsUsed((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(" (Visibility: ");
		result.append(visibility);
		result.append(", Direction: ");
		result.append(direction);
		result.append(", Type: ");
		result.append(type);
		result.append(", Name: ");
		result.append(name);
		result.append(", BitWidth: ");
		result.append(bitWidth);
		result.append(", ArraySize: ");
		result.append(arraySize);
		result.append(", ElementType: ");
		result.append(elementType);
		result.append(')');
		return result.toString();
	}

} //SignalImpl
