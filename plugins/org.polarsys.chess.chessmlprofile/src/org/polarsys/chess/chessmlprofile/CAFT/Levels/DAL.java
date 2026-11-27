/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Levels;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>DAL</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.DAL#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsPackage#getDAL()
 * @model
 * @generated
 */
public interface DAL extends AssuranceLevel {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Levels.DALKind}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Value</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.DALKind
	 * @see #setValue(DALKind)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsPackage#getDAL_Value()
	 * @model ordered="false"
	 * @generated
	 */
	DALKind getValue();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.DAL#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.DALKind
	 * @see #getValue()
	 * @generated
	 */
	void setValue(DALKind value);

} // DAL
