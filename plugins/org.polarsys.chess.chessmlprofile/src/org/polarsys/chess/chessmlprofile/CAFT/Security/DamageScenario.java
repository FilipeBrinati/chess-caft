/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Security;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Damage Scenario</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getBase_Class <em>Base Class</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getSafetyImpact <em>Safety Impact</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getFinancialImpact <em>Financial Impact</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getOperationalImpact <em>Operational Impact</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getPrivacyImpact <em>Privacy Impact</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getDamageScenario()
 * @model
 * @generated
 */
public interface DamageScenario extends EObject {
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
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getDamageScenario_Base_Class()
	 * @model required="true" ordered="false"
	 * @generated
	 */
	org.eclipse.uml2.uml.Class getBase_Class();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getBase_Class <em>Base Class</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Base Class</em>' reference.
	 * @see #getBase_Class()
	 * @generated
	 */
	void setBase_Class(org.eclipse.uml2.uml.Class value);

	/**
	 * Returns the value of the '<em><b>Safety Impact</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Safety Impact</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Safety Impact</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #setSafetyImpact(ImpactRating)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getDamageScenario_SafetyImpact()
	 * @model ordered="false"
	 * @generated
	 */
	ImpactRating getSafetyImpact();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getSafetyImpact <em>Safety Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Safety Impact</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #getSafetyImpact()
	 * @generated
	 */
	void setSafetyImpact(ImpactRating value);

	/**
	 * Returns the value of the '<em><b>Financial Impact</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Financial Impact</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Financial Impact</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #setFinancialImpact(ImpactRating)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getDamageScenario_FinancialImpact()
	 * @model ordered="false"
	 * @generated
	 */
	ImpactRating getFinancialImpact();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getFinancialImpact <em>Financial Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Financial Impact</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #getFinancialImpact()
	 * @generated
	 */
	void setFinancialImpact(ImpactRating value);

	/**
	 * Returns the value of the '<em><b>Operational Impact</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Operational Impact</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operational Impact</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #setOperationalImpact(ImpactRating)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getDamageScenario_OperationalImpact()
	 * @model ordered="false"
	 * @generated
	 */
	ImpactRating getOperationalImpact();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getOperationalImpact <em>Operational Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Operational Impact</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #getOperationalImpact()
	 * @generated
	 */
	void setOperationalImpact(ImpactRating value);

	/**
	 * Returns the value of the '<em><b>Privacy Impact</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Privacy Impact</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Privacy Impact</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #setPrivacyImpact(ImpactRating)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage#getDamageScenario_PrivacyImpact()
	 * @model ordered="false"
	 * @generated
	 */
	ImpactRating getPrivacyImpact();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getPrivacyImpact <em>Privacy Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Privacy Impact</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #getPrivacyImpact()
	 * @generated
	 */
	void setPrivacyImpact(ImpactRating value);

} // DamageScenario
