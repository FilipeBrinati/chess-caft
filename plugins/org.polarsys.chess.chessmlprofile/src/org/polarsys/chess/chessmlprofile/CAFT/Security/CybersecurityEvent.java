/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Security;

import org.polarsys.chess.chessmlprofile.CAFT.Tree.Event;

import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Cybersecurity Event</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getBase_Class <em>Base Class</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getThreatScenario <em>Threat Scenario</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getDamageScenario <em>Damage Scenario</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getCybersecurityEvent()
 * @model
 * @generated
 */
public interface CybersecurityEvent extends Event {
	/**
	 * Returns the value of the '<em><b>Base Class</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Base Class</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Base Class</em>' reference.
	 * @see #setBase_Class(org.eclipse.uml2.uml.Class)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getCybersecurityEvent_Base_Class()
	 * @model required="true" ordered="false"
	 * @generated
	 */
	org.eclipse.uml2.uml.Class getBase_Class();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getBase_Class <em>Base Class</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Base Class</em>' reference.
	 * @see #getBase_Class()
	 * @generated
	 */
	void setBase_Class(org.eclipse.uml2.uml.Class value);

	/**
	 * Returns the value of the '<em><b>Threat Scenario</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Threat Scenario</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Threat Scenario</em>' reference.
	 * @see #setThreatScenario(AttackScenario)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getCybersecurityEvent_ThreatScenario()
	 * @model ordered="false"
	 * @generated
	 */
	AttackScenario getThreatScenario();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getThreatScenario <em>Threat Scenario</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Threat Scenario</em>' reference.
	 * @see #getThreatScenario()
	 * @generated
	 */
	void setThreatScenario(AttackScenario value);

	/**
	 * Returns the value of the '<em><b>Damage Scenario</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Damage Scenario</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Damage Scenario</em>' reference.
	 * @see #setDamageScenario(DamageScenario)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getCybersecurityEvent_DamageScenario()
	 * @model ordered="false"
	 * @generated
	 */
	DamageScenario getDamageScenario();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getDamageScenario <em>Damage Scenario</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Damage Scenario</em>' reference.
	 * @see #getDamageScenario()
	 * @generated
	 */
	void setDamageScenario(DamageScenario value);

} // CybersecurityEvent
