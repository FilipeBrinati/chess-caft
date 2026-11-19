/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Levels;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>CAL</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.CAL#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsPackage#getCAL()
 * @model
 * @generated
 */
public interface CAL extends AssuranceLevel {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Levels.CALKind}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Value</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.CALKind
	 * @see #setValue(CALKind)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsPackage#getCAL_Value()
	 * @model ordered="false"
	 * @generated
	 */
	CALKind getValue();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.CAL#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.CALKind
	 * @see #getValue()
	 * @generated
	 */
	void setValue(CALKind value);

} // CAL
