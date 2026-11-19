/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Levels;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>ASIL</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.ASIL#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsPackage#getASIL()
 * @model
 * @generated
 */
public interface ASIL extends AssuranceLevel {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Levels.ASILKind}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Value</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.ASILKind
	 * @see #setValue(ASILKind)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsPackage#getASIL_Value()
	 * @model ordered="false"
	 * @generated
	 */
	ASILKind getValue();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.ASIL#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.ASILKind
	 * @see #getValue()
	 * @generated
	 */
	void setValue(ASILKind value);

} // ASIL
