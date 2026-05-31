/**
 */
package mymetamodel;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>ESignal Type</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see mymetamodel.MymetamodelPackage#getESignalType()
 * @model
 * @generated
 */
public enum ESignalType implements Enumerator {
	/**
	 * The '<em><b>U8</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U8_VALUE
	 * @generated
	 * @ordered
	 */
	U8(0, "u8", "u8"),

	/**
	 * The '<em><b>U16</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U16_VALUE
	 * @generated
	 * @ordered
	 */
	U16(1, "u16", "u16"),

	/**
	 * The '<em><b>U32</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U32_VALUE
	 * @generated
	 * @ordered
	 */
	U32(2, "u32", "u32"),

	/**
	 * The '<em><b>U64</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U64_VALUE
	 * @generated
	 * @ordered
	 */
	U64(3, "u64", "u64"),

	/**
	 * The '<em><b>U128</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U128_VALUE
	 * @generated
	 * @ordered
	 */
	U128(4, "u128", "u128"),

	/**
	 * The '<em><b>Boolean</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BOOLEAN_VALUE
	 * @generated
	 * @ordered
	 */
	BOOLEAN(5, "Boolean", "Boolean"),

	/**
	 * The '<em><b>Field</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FIELD_VALUE
	 * @generated
	 * @ordered
	 */
	FIELD(6, "Field", "Field"),

	/**
	 * The '<em><b>Bits</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BITS_VALUE
	 * @generated
	 * @ordered
	 */
	BITS(7, "Bits", "Bits"),

	/**
	 * The '<em><b>Array</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ARRAY_VALUE
	 * @generated
	 * @ordered
	 */
	ARRAY(8, "Array", "Array");

	/**
	 * The '<em><b>U8</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U8
	 * @model name="u8"
	 * @generated
	 * @ordered
	 */
	public static final int U8_VALUE = 0;

	/**
	 * The '<em><b>U16</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U16
	 * @model name="u16"
	 * @generated
	 * @ordered
	 */
	public static final int U16_VALUE = 1;

	/**
	 * The '<em><b>U32</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U32
	 * @model name="u32"
	 * @generated
	 * @ordered
	 */
	public static final int U32_VALUE = 2;

	/**
	 * The '<em><b>U64</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U64
	 * @model name="u64"
	 * @generated
	 * @ordered
	 */
	public static final int U64_VALUE = 3;

	/**
	 * The '<em><b>U128</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #U128
	 * @model name="u128"
	 * @generated
	 * @ordered
	 */
	public static final int U128_VALUE = 4;

	/**
	 * The '<em><b>Boolean</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BOOLEAN
	 * @model name="Boolean"
	 * @generated
	 * @ordered
	 */
	public static final int BOOLEAN_VALUE = 5;

	/**
	 * The '<em><b>Field</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FIELD
	 * @model name="Field"
	 * @generated
	 * @ordered
	 */
	public static final int FIELD_VALUE = 6;

	/**
	 * The '<em><b>Bits</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BITS
	 * @model name="Bits"
	 * @generated
	 * @ordered
	 */
	public static final int BITS_VALUE = 7;

	/**
	 * The '<em><b>Array</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ARRAY
	 * @model name="Array"
	 * @generated
	 * @ordered
	 */
	public static final int ARRAY_VALUE = 8;

	/**
	 * An array of all the '<em><b>ESignal Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final ESignalType[] VALUES_ARRAY =
		new ESignalType[] {
			U8,
			U16,
			U32,
			U64,
			U128,
			BOOLEAN,
			FIELD,
			BITS,
			ARRAY,
		};

	/**
	 * A public read-only list of all the '<em><b>ESignal Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<ESignalType> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>ESignal Type</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ESignalType get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ESignalType result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>ESignal Type</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ESignalType getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ESignalType result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>ESignal Type</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ESignalType get(int value) {
		switch (value) {
			case U8_VALUE: return U8;
			case U16_VALUE: return U16;
			case U32_VALUE: return U32;
			case U64_VALUE: return U64;
			case U128_VALUE: return U128;
			case BOOLEAN_VALUE: return BOOLEAN;
			case FIELD_VALUE: return FIELD;
			case BITS_VALUE: return BITS;
			case ARRAY_VALUE: return ARRAY;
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
	private ESignalType(int value, String name, String literal) {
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
	
} //ESignalType
