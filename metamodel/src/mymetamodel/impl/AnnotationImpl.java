/**
 */
package mymetamodel.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Map;

import mymetamodel.Annotation;
import mymetamodel.Circuit;
import mymetamodel.ECurve;
import mymetamodel.EHashFunction;
import mymetamodel.MymetamodelPackage;
import mymetamodel.MymetamodelTables;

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
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.ClassUtil;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.TupleValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Annotation</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.impl.AnnotationImpl#getCircuit <em>Circuit</em>}</li>
 *   <li>{@link mymetamodel.impl.AnnotationImpl#getCurve <em>Curve</em>}</li>
 *   <li>{@link mymetamodel.impl.AnnotationImpl#getHashFunction <em>Hash Function</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AnnotationImpl extends MinimalEObjectImpl.Container implements Annotation {
	/**
	 * The default value of the '{@link #getCurve() <em>Curve</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCurve()
	 * @generated
	 * @ordered
	 */
	protected static final ECurve CURVE_EDEFAULT = ECurve.BN128;

	/**
	 * The cached value of the '{@link #getCurve() <em>Curve</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCurve()
	 * @generated
	 * @ordered
	 */
	protected ECurve curve = CURVE_EDEFAULT;

	/**
	 * The default value of the '{@link #getHashFunction() <em>Hash Function</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHashFunction()
	 * @generated
	 * @ordered
	 */
	protected static final EHashFunction HASH_FUNCTION_EDEFAULT = EHashFunction.POSEIDON;

	/**
	 * The cached value of the '{@link #getHashFunction() <em>Hash Function</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHashFunction()
	 * @generated
	 * @ordered
	 */
	protected EHashFunction hashFunction = HASH_FUNCTION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AnnotationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MymetamodelPackage.Literals.ANNOTATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Circuit getCircuit() {
		if (eContainerFeatureID() != MymetamodelPackage.ANNOTATION__CIRCUIT) return null;
		return (Circuit)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCircuit(Circuit newCircuit, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCircuit, MymetamodelPackage.ANNOTATION__CIRCUIT, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCircuit(Circuit newCircuit) {
		if (newCircuit != eInternalContainer() || (eContainerFeatureID() != MymetamodelPackage.ANNOTATION__CIRCUIT && newCircuit != null)) {
			if (EcoreUtil.isAncestor(this, newCircuit))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newCircuit != null)
				msgs = ((InternalEObject)newCircuit).eInverseAdd(this, MymetamodelPackage.CIRCUIT__ANNOTATIONS, Circuit.class, msgs);
			msgs = basicSetCircuit(newCircuit, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.ANNOTATION__CIRCUIT, newCircuit, newCircuit));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ECurve getCurve() {
		return curve;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCurve(ECurve newCurve) {
		ECurve oldCurve = curve;
		curve = newCurve == null ? CURVE_EDEFAULT : newCurve;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.ANNOTATION__CURVE, oldCurve, curve));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EHashFunction getHashFunction() {
		return hashFunction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHashFunction(EHashFunction newHashFunction) {
		EHashFunction oldHashFunction = hashFunction;
		hashFunction = newHashFunction == null ? HASH_FUNCTION_EDEFAULT : newHashFunction;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MymetamodelPackage.ANNOTATION__HASH_FUNCTION, oldHashFunction, hashFunction));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean AnnotationMustHaveContent(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Annotation::AnnotationMustHaveContent";
		try {
			/**
			 *
			 * inv AnnotationMustHaveContent:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : OclAny[1] = let
			 *           status : Boolean[?] = not self.Curve.oclIsUndefined() or
			 *           not self.HashFunction.oclIsUndefined()
			 *         in
			 *           if status = true
			 *           then true
			 *           else
			 *             Tuple{message = 'An annotation must specify at least a Curve or a HashFunction.', status = status
			 *             }
			 *           endif
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.ANNOTATION___ANNOTATION_MUST_HAVE_CONTENT__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_local_1;
				try {
					final /*@NonInvalid*/ ECurve Curve = this.getCurve();
					final /*@NonInvalid*/ boolean oclIsUndefined = Curve == null;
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
					if (not == ValueUtil.TRUE_VALUE) {
						status = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@NonInvalid*/ EHashFunction HashFunction = this.getHashFunction();
						final /*@NonInvalid*/ boolean oclIsUndefined_0 = HashFunction == null;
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
						if (not_0 == ValueUtil.TRUE_VALUE) {
							status = ValueUtil.TRUE_VALUE;
						}
						else {
							if ((not == null) || (not_0 == null)) {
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
						final /*@Thrown*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_An_32_annotation_32_must_32_specify_32_at_32_least_32_a_32_Curve_32_or_32_a_32_HashFunction, status);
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
	public boolean Bls12381IncompatibleWithSHA256(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Annotation::Bls12381IncompatibleWithSHA256";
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
			 *         result : OclAny[1] = let status : Boolean[?] = self.Curve = ECurve::bls12_381 implies self.HashFunction <> EHashFunction::SHA256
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
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, MymetamodelPackage.Literals.ANNOTATION___BLS12381_INCOMPATIBLE_WITH_SHA256__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, MymetamodelTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_2;
			if (le) {
				local_2 = true;
			}
			else {
				final /*@NonInvalid*/ ECurve Curve = this.getCurve();
				final /*@NonInvalid*/ EnumerationLiteralId BOXED_Curve = Curve == null ? null : MymetamodelTables.ENUMid_ECurve.getEnumerationLiteralId(ClassUtil.nonNullState(Curve.getName()));
				final /*@NonInvalid*/ boolean eq = BOXED_Curve == MymetamodelTables.ELITid_bls12_381;
				final /*@NonInvalid*/ Boolean status;
				if (!eq) {
					status = ValueUtil.TRUE_VALUE;
				}
				else {
					final /*@NonInvalid*/ EHashFunction HashFunction = this.getHashFunction();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_HashFunction = HashFunction == null ? null : MymetamodelTables.ENUMid_EHashFunction.getEnumerationLiteralId(ClassUtil.nonNullState(HashFunction.getName()));
					final /*@NonInvalid*/ boolean ne = BOXED_HashFunction != MymetamodelTables.ELITid_SHA256;
					if (ne) {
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
					final /*@NonInvalid*/ TupleValue local_0 = ValueUtil.createTupleOfEach(MymetamodelTables.TUPLid_, MymetamodelTables.STR_SHA256_32_is_32_not_32_compatible_32_with_32_bls12_381_32_curve_32_due_32_to_32_circuit_32_siz, status);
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
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MymetamodelPackage.ANNOTATION__CIRCUIT:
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
			case MymetamodelPackage.ANNOTATION__CIRCUIT:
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
			case MymetamodelPackage.ANNOTATION__CIRCUIT:
				return eInternalContainer().eInverseRemove(this, MymetamodelPackage.CIRCUIT__ANNOTATIONS, Circuit.class, msgs);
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
			case MymetamodelPackage.ANNOTATION__CIRCUIT:
				return getCircuit();
			case MymetamodelPackage.ANNOTATION__CURVE:
				return getCurve();
			case MymetamodelPackage.ANNOTATION__HASH_FUNCTION:
				return getHashFunction();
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
			case MymetamodelPackage.ANNOTATION__CIRCUIT:
				setCircuit((Circuit)newValue);
				return;
			case MymetamodelPackage.ANNOTATION__CURVE:
				setCurve((ECurve)newValue);
				return;
			case MymetamodelPackage.ANNOTATION__HASH_FUNCTION:
				setHashFunction((EHashFunction)newValue);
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
			case MymetamodelPackage.ANNOTATION__CIRCUIT:
				setCircuit((Circuit)null);
				return;
			case MymetamodelPackage.ANNOTATION__CURVE:
				setCurve(CURVE_EDEFAULT);
				return;
			case MymetamodelPackage.ANNOTATION__HASH_FUNCTION:
				setHashFunction(HASH_FUNCTION_EDEFAULT);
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
			case MymetamodelPackage.ANNOTATION__CIRCUIT:
				return getCircuit() != null;
			case MymetamodelPackage.ANNOTATION__CURVE:
				return curve != CURVE_EDEFAULT;
			case MymetamodelPackage.ANNOTATION__HASH_FUNCTION:
				return hashFunction != HASH_FUNCTION_EDEFAULT;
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
			case MymetamodelPackage.ANNOTATION___ANNOTATION_MUST_HAVE_CONTENT__DIAGNOSTICCHAIN_MAP:
				return AnnotationMustHaveContent((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case MymetamodelPackage.ANNOTATION___BLS12381_INCOMPATIBLE_WITH_SHA256__DIAGNOSTICCHAIN_MAP:
				return Bls12381IncompatibleWithSHA256((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(" (Curve: ");
		result.append(curve);
		result.append(", HashFunction: ");
		result.append(hashFunction);
		result.append(')');
		return result.toString();
	}

} //AnnotationImpl
