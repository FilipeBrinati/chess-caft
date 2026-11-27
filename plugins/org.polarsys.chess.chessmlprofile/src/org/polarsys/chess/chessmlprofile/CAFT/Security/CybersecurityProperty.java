/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Security;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Cybersecurity Property</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getCybersecurityProperty()
 * @model
 * @generated
 */
public enum CybersecurityProperty implements Enumerator {
	/**
	 * The '<em><b>CONFIDENTIALITY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CONFIDENTIALITY_VALUE
	 * @generated
	 * @ordered
	 */
	CONFIDENTIALITY(0, "CONFIDENTIALITY", "CONFIDENTIALITY"),

	/**
	 * The '<em><b>INTEGRITY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INTEGRITY_VALUE
	 * @generated
	 * @ordered
	 */
	INTEGRITY(1, "INTEGRITY", "INTEGRITY"),

	/**
	 * The '<em><b>AVAILABILITY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AVAILABILITY_VALUE
	 * @generated
	 * @ordered
	 */
	AVAILABILITY(2, "AVAILABILITY", "AVAILABILITY"), /**
	 * The '<em><b>AUTHENTICITY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AUTHENTICITY_VALUE
	 * @generated
	 * @ordered
	 */
	AUTHENTICITY(3, "AUTHENTICITY", "AUTHENTICITY"), /**
	 * The '<em><b>AUTHORIZATION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AUTHORIZATION_VALUE
	 * @generated
	 * @ordered
	 */
	AUTHORIZATION(4, "AUTHORIZATION", "AUTHORIZATION"), /**
	 * The '<em><b>NON REPUDIATION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NON_REPUDIATION_VALUE
	 * @generated
	 * @ordered
	 */
	NON_REPUDIATION(5, "NON_REPUDIATION", "NON_REPUDIATION"), /**
	 * The '<em><b>FRESHNESS</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FRESHNESS_VALUE
	 * @generated
	 * @ordered
	 */
	FRESHNESS(6, "FRESHNESS", "FRESHNESS"), /**
	 * The '<em><b>PRIVACY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PRIVACY_VALUE
	 * @generated
	 * @ordered
	 */
	PRIVACY(7, "PRIVACY", "PRIVACY");

	/**
	 * The '<em><b>CONFIDENTIALITY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CONFIDENTIALITY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CONFIDENTIALITY_VALUE = 0;

	/**
	 * The '<em><b>INTEGRITY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INTEGRITY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int INTEGRITY_VALUE = 1;

	/**
	 * The '<em><b>AVAILABILITY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AVAILABILITY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int AVAILABILITY_VALUE = 2;

	/**
	 * The '<em><b>AUTHENTICITY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AUTHENTICITY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int AUTHENTICITY_VALUE = 3;

	/**
	 * The '<em><b>AUTHORIZATION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AUTHORIZATION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int AUTHORIZATION_VALUE = 4;

	/**
	 * The '<em><b>NON REPUDIATION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NON_REPUDIATION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NON_REPUDIATION_VALUE = 5;

	/**
	 * The '<em><b>FRESHNESS</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FRESHNESS
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int FRESHNESS_VALUE = 6;

	/**
	 * The '<em><b>PRIVACY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PRIVACY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int PRIVACY_VALUE = 7;

	/**
	 * An array of all the '<em><b>Cybersecurity Property</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final CybersecurityProperty[] VALUES_ARRAY =
		new CybersecurityProperty[] {
			CONFIDENTIALITY,
			INTEGRITY,
			AVAILABILITY,
			AUTHENTICITY,
			AUTHORIZATION,
			NON_REPUDIATION,
			FRESHNESS,
			PRIVACY,
		};

	/**
	 * A public read-only list of all the '<em><b>Cybersecurity Property</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<CybersecurityProperty> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Cybersecurity Property</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static CybersecurityProperty get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			CybersecurityProperty result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Cybersecurity Property</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static CybersecurityProperty getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			CybersecurityProperty result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Cybersecurity Property</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static CybersecurityProperty get(int value) {
		switch (value) {
			case CONFIDENTIALITY_VALUE: return CONFIDENTIALITY;
			case INTEGRITY_VALUE: return INTEGRITY;
			case AVAILABILITY_VALUE: return AVAILABILITY;
			case AUTHENTICITY_VALUE: return AUTHENTICITY;
			case AUTHORIZATION_VALUE: return AUTHORIZATION;
			case NON_REPUDIATION_VALUE: return NON_REPUDIATION;
			case FRESHNESS_VALUE: return FRESHNESS;
			case PRIVACY_VALUE: return PRIVACY;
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
	private CybersecurityProperty(int value, String name, String literal) {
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
	
} //CybersecurityProperty
