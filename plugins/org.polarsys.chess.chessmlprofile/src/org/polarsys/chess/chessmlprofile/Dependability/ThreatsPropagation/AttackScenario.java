/**
 */
package org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation;

import org.eclipse.emf.ecore.EObject;

import org.eclipse.uml2.uml.Interaction;
import org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty;
import org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating;
import org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory;
import org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating;
import org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel;
import org.polarsys.chess.chessmlprofile.CAFT.Security.Stride;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Attack Scenario</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getFrequency <em>Frequency</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getProbSuccess <em>Prob Success</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getBase_Interaction <em>Base Interaction</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getRiskValue <em>Risk Value</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getThreatCategory <em>Threat Category</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getViolatedProperty <em>Violated Property</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getImpactCategory <em>Impact Category</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getImpactRating <em>Impact Rating</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getFeasibilityRating <em>Feasibility Rating</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getRiskLevel <em>Risk Level</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario()
 * @model
 * @generated
 */
public interface AttackScenario extends EObject {
	/**
	 * Returns the value of the '<em><b>Frequency</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Frequency</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Frequency</em>' attribute.
	 * @see #setFrequency(double)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_Frequency()
	 * @model dataType="org.eclipse.uml2.types.Real" required="true" ordered="false"
	 * @generated
	 */
	double getFrequency();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getFrequency <em>Frequency</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Frequency</em>' attribute.
	 * @see #getFrequency()
	 * @generated
	 */
	void setFrequency(double value);

	/**
	 * Returns the value of the '<em><b>Prob Success</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Prob Success</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Prob Success</em>' attribute.
	 * @see #setProbSuccess(double)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_ProbSuccess()
	 * @model dataType="org.eclipse.uml2.types.Real" required="true" ordered="false"
	 * @generated
	 */
	double getProbSuccess();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getProbSuccess <em>Prob Success</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Prob Success</em>' attribute.
	 * @see #getProbSuccess()
	 * @generated
	 */
	void setProbSuccess(double value);

	/**
	 * Returns the value of the '<em><b>Base Interaction</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Base Interaction</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Base Interaction</em>' reference.
	 * @see #setBase_Interaction(Interaction)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_Base_Interaction()
	 * @model required="true" ordered="false"
	 * @generated
	 */
	Interaction getBase_Interaction();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getBase_Interaction <em>Base Interaction</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Base Interaction</em>' reference.
	 * @see #getBase_Interaction()
	 * @generated
	 */
	void setBase_Interaction(Interaction value);

	/**
	 * Returns the value of the '<em><b>Risk Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Risk Value</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Risk Value</em>' attribute.
	 * @see #setRiskValue(int)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_RiskValue()
	 * @model dataType="org.eclipse.uml2.types.Integer" ordered="false"
	 * @generated
	 */
	int getRiskValue();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getRiskValue <em>Risk Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Risk Value</em>' attribute.
	 * @see #getRiskValue()
	 * @generated
	 */
	void setRiskValue(int value);

	/**
	 * Returns the value of the '<em><b>Threat Category</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.Stride}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Threat Category</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Threat Category</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Stride
	 * @see #setThreatCategory(Stride)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_ThreatCategory()
	 * @model ordered="false"
	 * @generated
	 */
	Stride getThreatCategory();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getThreatCategory <em>Threat Category</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Threat Category</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Stride
	 * @see #getThreatCategory()
	 * @generated
	 */
	void setThreatCategory(Stride value);

	/**
	 * Returns the value of the '<em><b>Violated Property</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Violated Property</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Violated Property</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty
	 * @see #setViolatedProperty(CybersecurityProperty)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_ViolatedProperty()
	 * @model ordered="false"
	 * @generated
	 */
	CybersecurityProperty getViolatedProperty();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getViolatedProperty <em>Violated Property</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Violated Property</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty
	 * @see #getViolatedProperty()
	 * @generated
	 */
	void setViolatedProperty(CybersecurityProperty value);

	/**
	 * Returns the value of the '<em><b>Impact Category</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Impact Category</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Impact Category</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory
	 * @see #setImpactCategory(ImpactCategory)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_ImpactCategory()
	 * @model ordered="false"
	 * @generated
	 */
	ImpactCategory getImpactCategory();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getImpactCategory <em>Impact Category</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Impact Category</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory
	 * @see #getImpactCategory()
	 * @generated
	 */
	void setImpactCategory(ImpactCategory value);

	/**
	 * Returns the value of the '<em><b>Impact Rating</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Impact Rating</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Impact Rating</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #setImpactRating(ImpactRating)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_ImpactRating()
	 * @model ordered="false"
	 * @generated
	 */
	ImpactRating getImpactRating();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getImpactRating <em>Impact Rating</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Impact Rating</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see #getImpactRating()
	 * @generated
	 */
	void setImpactRating(ImpactRating value);

	/**
	 * Returns the value of the '<em><b>Feasibility Rating</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Feasibility Rating</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Feasibility Rating</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating
	 * @see #setFeasibilityRating(FeasibilityRating)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_FeasibilityRating()
	 * @model ordered="false"
	 * @generated
	 */
	FeasibilityRating getFeasibilityRating();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getFeasibilityRating <em>Feasibility Rating</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Feasibility Rating</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating
	 * @see #getFeasibilityRating()
	 * @generated
	 */
	void setFeasibilityRating(FeasibilityRating value);

	/**
	 * Returns the value of the '<em><b>Risk Level</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Risk Level</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Risk Level</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel
	 * @see #setRiskLevel(RiskLevel)
	 * @see org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage#getAttackScenario_RiskLevel()
	 * @model ordered="false"
	 * @generated
	 */
	RiskLevel getRiskLevel();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario#getRiskLevel <em>Risk Level</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Risk Level</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel
	 * @see #getRiskLevel()
	 * @generated
	 */
	void setRiskLevel(RiskLevel value);

} // AttackScenario
