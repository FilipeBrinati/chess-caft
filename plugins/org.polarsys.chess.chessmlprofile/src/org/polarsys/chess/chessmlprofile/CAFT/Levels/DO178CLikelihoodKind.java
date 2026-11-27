/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Levels;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>DO178C Likelihood Kind</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsPackage#getDO178CLikelihoodKind()
 * @model
 * @generated
 */
public enum DO178CLikelihoodKind implements Enumerator {
	/**
	 * The '<em><b>PROB 1E 9</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PROB_1E_9_VALUE
	 * @generated
	 * @ordered
	 */
	PROB_1E_9(0, "PROB_1E_9", "PROB_1E_9"),

	/**
	 * The '<em><b>PROB 1E 7</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PROB_1E_7_VALUE
	 * @generated
	 * @ordered
	 */
	PROB_1E_7(1, "PROB_1E_7", "PROB_1E_7"),

	/**
	 * The '<em><b>PROB 1E 5</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PROB_1E_5_VALUE
	 * @generated
	 * @ordered
	 */
	PROB_1E_5(2, "PROB_1E_5", "PROB_1E_5"),

	/**
	 * The '<em><b>NO SAFETY MEASURE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NO_SAFETY_MEASURE_VALUE
	 * @generated
	 * @ordered
	 */
	NO_SAFETY_MEASURE(3, "NO_SAFETY_MEASURE", "NO_SAFETY_MEASURE");

	/**
	 * The '<em><b>PROB 1E 9</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PROB_1E_9
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int PROB_1E_9_VALUE = 0;

	/**
	 * The '<em><b>PROB 1E 7</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PROB_1E_7
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int PROB_1E_7_VALUE = 1;

	/**
	 * The '<em><b>PROB 1E 5</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PROB_1E_5
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int PROB_1E_5_VALUE = 2;

	/**
	 * The '<em><b>NO SAFETY MEASURE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NO_SAFETY_MEASURE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NO_SAFETY_MEASURE_VALUE = 3;

	/**
	 * An array of all the '<em><b>DO178C Likelihood Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final DO178CLikelihoodKind[] VALUES_ARRAY =
		new DO178CLikelihoodKind[] {
			PROB_1E_9,
			PROB_1E_7,
			PROB_1E_5,
			NO_SAFETY_MEASURE,
		};

	/**
	 * A public read-only list of all the '<em><b>DO178C Likelihood Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<DO178CLikelihoodKind> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>DO178C Likelihood Kind</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static DO178CLikelihoodKind get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			DO178CLikelihoodKind result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>DO178C Likelihood Kind</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static DO178CLikelihoodKind getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			DO178CLikelihoodKind result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>DO178C Likelihood Kind</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static DO178CLikelihoodKind get(int value) {
		switch (value) {
			case PROB_1E_9_VALUE: return PROB_1E_9;
			case PROB_1E_7_VALUE: return PROB_1E_7;
			case PROB_1E_5_VALUE: return PROB_1E_5;
			case NO_SAFETY_MEASURE_VALUE: return NO_SAFETY_MEASURE;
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
	private DO178CLikelihoodKind(int value, String name, String literal) {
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
	
} //DO178CLikelihoodKind
