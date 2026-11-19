/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Security;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Feasibility Method</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getFeasibilityMethod()
 * @model
 * @generated
 */
public enum FeasibilityMethod implements Enumerator {
	/**
	 * The '<em><b>ATTACK POTENTIAL</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ATTACK_POTENTIAL_VALUE
	 * @generated
	 * @ordered
	 */
	ATTACK_POTENTIAL(0, "ATTACK_POTENTIAL", "ATTACK_POTENTIAL"),

	/**
	 * The '<em><b>CVSS</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CVSS_VALUE
	 * @generated
	 * @ordered
	 */
	CVSS(1, "CVSS", "CVSS"),

	/**
	 * The '<em><b>ATTACK VECTOR</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ATTACK_VECTOR_VALUE
	 * @generated
	 * @ordered
	 */
	ATTACK_VECTOR(2, "ATTACK_VECTOR", "ATTACK_VECTOR");

	/**
	 * The '<em><b>ATTACK POTENTIAL</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ATTACK_POTENTIAL
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int ATTACK_POTENTIAL_VALUE = 0;

	/**
	 * The '<em><b>CVSS</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CVSS
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CVSS_VALUE = 1;

	/**
	 * The '<em><b>ATTACK VECTOR</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ATTACK_VECTOR
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int ATTACK_VECTOR_VALUE = 2;

	/**
	 * An array of all the '<em><b>Feasibility Method</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final FeasibilityMethod[] VALUES_ARRAY =
		new FeasibilityMethod[] {
			ATTACK_POTENTIAL,
			CVSS,
			ATTACK_VECTOR,
		};

	/**
	 * A public read-only list of all the '<em><b>Feasibility Method</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<FeasibilityMethod> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Feasibility Method</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static FeasibilityMethod get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			FeasibilityMethod result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Feasibility Method</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static FeasibilityMethod getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			FeasibilityMethod result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Feasibility Method</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static FeasibilityMethod get(int value) {
		switch (value) {
			case ATTACK_POTENTIAL_VALUE: return ATTACK_POTENTIAL;
			case CVSS_VALUE: return CVSS;
			case ATTACK_VECTOR_VALUE: return ATTACK_VECTOR;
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
	private FeasibilityMethod(int value, String name, String literal) {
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
	
} //FeasibilityMethod
