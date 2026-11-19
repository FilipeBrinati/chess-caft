/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Levels;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>CAL Kind</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsPackage#getCALKind()
 * @model
 * @generated
 */
public enum CALKind implements Enumerator {
	/**
	 * The '<em><b>CAL1</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAL1_VALUE
	 * @generated
	 * @ordered
	 */
	CAL1(0, "CAL1", "CAL1"),

	/**
	 * The '<em><b>CAL2</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAL2_VALUE
	 * @generated
	 * @ordered
	 */
	CAL2(1, "CAL2", "CAL2"),

	/**
	 * The '<em><b>CAL3</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAL3_VALUE
	 * @generated
	 * @ordered
	 */
	CAL3(2, "CAL3", "CAL3"),

	/**
	 * The '<em><b>CAL4</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAL4_VALUE
	 * @generated
	 * @ordered
	 */
	CAL4(3, "CAL4", "CAL4");

	/**
	 * The '<em><b>CAL1</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAL1
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CAL1_VALUE = 0;

	/**
	 * The '<em><b>CAL2</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAL2
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CAL2_VALUE = 1;

	/**
	 * The '<em><b>CAL3</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAL3
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CAL3_VALUE = 2;

	/**
	 * The '<em><b>CAL4</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAL4
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CAL4_VALUE = 3;

	/**
	 * An array of all the '<em><b>CAL Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final CALKind[] VALUES_ARRAY =
		new CALKind[] {
			CAL1,
			CAL2,
			CAL3,
			CAL4,
		};

	/**
	 * A public read-only list of all the '<em><b>CAL Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<CALKind> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>CAL Kind</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static CALKind get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			CALKind result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>CAL Kind</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static CALKind getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			CALKind result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>CAL Kind</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static CALKind get(int value) {
		switch (value) {
			case CAL1_VALUE: return CAL1;
			case CAL2_VALUE: return CAL2;
			case CAL3_VALUE: return CAL3;
			case CAL4_VALUE: return CAL4;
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
	private CALKind(int value, String name, String literal) {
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
	
} //CALKind
