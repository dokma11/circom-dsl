/**
 */
package mymetamodel;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>EHash Function</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see mymetamodel.MymetamodelPackage#getEHashFunction()
 * @model
 * @generated
 */
public enum EHashFunction implements Enumerator {
	/**
	 * The '<em><b>Poseidon</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #POSEIDON_VALUE
	 * @generated
	 * @ordered
	 */
	POSEIDON(0, "Poseidon", "Poseidon"),

	/**
	 * The '<em><b>Mi MC</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MI_MC_VALUE
	 * @generated
	 * @ordered
	 */
	MI_MC(1, "MiMC", "MiMC"),

	/**
	 * The '<em><b>SHA256</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SHA256_VALUE
	 * @generated
	 * @ordered
	 */
	SHA256(2, "SHA256", "SHA256");

	/**
	 * The '<em><b>Poseidon</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #POSEIDON
	 * @model name="Poseidon"
	 * @generated
	 * @ordered
	 */
	public static final int POSEIDON_VALUE = 0;

	/**
	 * The '<em><b>Mi MC</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MI_MC
	 * @model name="MiMC"
	 * @generated
	 * @ordered
	 */
	public static final int MI_MC_VALUE = 1;

	/**
	 * The '<em><b>SHA256</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SHA256
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SHA256_VALUE = 2;

	/**
	 * An array of all the '<em><b>EHash Function</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final EHashFunction[] VALUES_ARRAY =
		new EHashFunction[] {
			POSEIDON,
			MI_MC,
			SHA256,
		};

	/**
	 * A public read-only list of all the '<em><b>EHash Function</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<EHashFunction> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>EHash Function</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static EHashFunction get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			EHashFunction result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>EHash Function</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static EHashFunction getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			EHashFunction result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>EHash Function</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static EHashFunction get(int value) {
		switch (value) {
			case POSEIDON_VALUE: return POSEIDON;
			case MI_MC_VALUE: return MI_MC;
			case SHA256_VALUE: return SHA256;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EHashFunction(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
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
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //EHashFunction
