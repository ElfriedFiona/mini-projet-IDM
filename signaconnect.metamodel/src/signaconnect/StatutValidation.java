/**
 */
package signaconnect;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Statut Validation</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see signaconnect.SignaconnectPackage#getStatutValidation()
 * @model
 * @generated
 */
public enum StatutValidation implements Enumerator {
	/**
	 * The '<em><b>NON VALIDE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NON_VALIDE_VALUE
	 * @generated
	 * @ordered
	 */
	NON_VALIDE(0, "NON_VALIDE", "NON_VALIDE"),

	/**
	 * The '<em><b>VALIDE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #VALIDE_VALUE
	 * @generated
	 * @ordered
	 */
	VALIDE(1, "VALIDE", "VALIDE");

	/**
	 * The '<em><b>NON VALIDE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NON_VALIDE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NON_VALIDE_VALUE = 0;

	/**
	 * The '<em><b>VALIDE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #VALIDE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int VALIDE_VALUE = 1;

	/**
	 * An array of all the '<em><b>Statut Validation</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final StatutValidation[] VALUES_ARRAY =
		new StatutValidation[] {
			NON_VALIDE,
			VALIDE,
		};

	/**
	 * A public read-only list of all the '<em><b>Statut Validation</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<StatutValidation> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Statut Validation</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static StatutValidation get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			StatutValidation result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Statut Validation</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static StatutValidation getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			StatutValidation result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Statut Validation</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static StatutValidation get(int value) {
		switch (value) {
			case NON_VALIDE_VALUE: return NON_VALIDE;
			case VALIDE_VALUE: return VALIDE;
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
	private StatutValidation(int value, String name, String literal) {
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
	
} //StatutValidation
