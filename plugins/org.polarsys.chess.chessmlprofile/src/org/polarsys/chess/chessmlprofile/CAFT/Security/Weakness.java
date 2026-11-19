/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Security;

import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.InternalFault;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Weakness</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Weakness#getCweId <em>Cwe Id</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getWeakness()
 * @model
 * @generated
 */
public interface Weakness extends InternalFault {
	/**
	 * Returns the value of the '<em><b>Cwe Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Cwe Id</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cwe Id</em>' attribute.
	 * @see #setCweId(String)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getWeakness_CweId()
	 * @model dataType="org.eclipse.uml2.types.String" ordered="false"
	 * @generated
	 */
	String getCweId();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Weakness#getCweId <em>Cwe Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cwe Id</em>' attribute.
	 * @see #getCweId()
	 * @generated
	 */
	void setCweId(String value);

} // Weakness
