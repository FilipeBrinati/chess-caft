/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Components;

import org.eclipse.emf.common.util.EList;
import org.polarsys.chess.chessmlprofile.CAFT.Levels.ASIL;
import org.polarsys.chess.chessmlprofile.CAFT.Levels.CAL;

import org.polarsys.chess.chessmlprofile.ComponentModel.ComponentImplementation;

import org.polarsys.chess.chessmlprofile.Core.CHESSViews.CAFTRealizationView;
import org.polarsys.chess.chessmlprofile.Dependability.DependableComponent.FailureMode;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>CAFT Component</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getHazard <em>Hazard</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRequiredSafetyLevel <em>Required Safety Level</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRequiredSecurityLevel <em>Required Security Level</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRealizationViews <em>Realization Views</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getPreferredRV <em>Preferred RV</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getCAFTComponent()
 * @model
 * @generated
 */
public interface CAFTComponent extends ComponentImplementation {
	/**
	 * Returns the value of the '<em><b>Hazard</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Hazard</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Hazard</em>' reference.
	 * @see #setHazard(FailureMode)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getCAFTComponent_Hazard()
	 * @model ordered="false"
	 * @generated
	 */
	FailureMode getHazard();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getHazard <em>Hazard</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Hazard</em>' reference.
	 * @see #getHazard()
	 * @generated
	 */
	void setHazard(FailureMode value);

	/**
	 * Returns the value of the '<em><b>Required Safety Level</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Required Safety Level</em>' containment reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Required Safety Level</em>' containment reference.
	 * @see #setRequiredSafetyLevel(ASIL)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getCAFTComponent_RequiredSafetyLevel()
	 * @model containment="true" ordered="false"
	 * @generated
	 */
	ASIL getRequiredSafetyLevel();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRequiredSafetyLevel <em>Required Safety Level</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Required Safety Level</em>' containment reference.
	 * @see #getRequiredSafetyLevel()
	 * @generated
	 */
	void setRequiredSafetyLevel(ASIL value);

	/**
	 * Returns the value of the '<em><b>Required Security Level</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Required Security Level</em>' containment reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Required Security Level</em>' containment reference.
	 * @see #setRequiredSecurityLevel(CAL)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getCAFTComponent_RequiredSecurityLevel()
	 * @model containment="true" ordered="false"
	 * @generated
	 */
	CAL getRequiredSecurityLevel();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRequiredSecurityLevel <em>Required Security Level</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Required Security Level</em>' containment reference.
	 * @see #getRequiredSecurityLevel()
	 * @generated
	 */
	void setRequiredSecurityLevel(CAL value);

	/**
	 * Returns the value of the '<em><b>Realization Views</b></em>' reference list.
	 * The list contents are of type {@link org.polarsys.chess.chessmlprofile.Core.CHESSViews.CAFTRealizationView}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Realization Views</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Realization Views</em>' reference list.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getCAFTComponent_RealizationViews()
	 * @model ordered="false"
	 * @generated
	 */
	EList<CAFTRealizationView> getRealizationViews();

	/**
	 * Returns the value of the '<em><b>Preferred RV</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Preferred RV</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Preferred RV</em>' reference.
	 * @see #setPreferredRV(CAFTRealizationView)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getCAFTComponent_PreferredRV()
	 * @model ordered="false"
	 * @generated
	 */
	CAFTRealizationView getPreferredRV();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getPreferredRV <em>Preferred RV</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Preferred RV</em>' reference.
	 * @see #getPreferredRV()
	 * @generated
	 */
	void setPreferredRV(CAFTRealizationView value);

} // CAFTComponent
