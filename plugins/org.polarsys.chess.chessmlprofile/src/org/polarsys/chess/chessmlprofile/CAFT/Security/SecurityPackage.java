/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Security;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage;

import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityFactory
 * @model kind="package"
 * @generated
 */
public interface SecurityPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "Security";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://CHESS/CAFT/Security";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "Security";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	SecurityPackage eINSTANCE = org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.CybersecurityEventImpl <em>Cybersecurity Event</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.CybersecurityEventImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getCybersecurityEvent()
	 * @generated
	 */
	int CYBERSECURITY_EVENT = 0;

	/**
	 * The feature id for the '<em><b>Is CCE</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CYBERSECURITY_EVENT__IS_CCE = TreePackage.EVENT__IS_CCE;

	/**
	 * The feature id for the '<em><b>Cc Events</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CYBERSECURITY_EVENT__CC_EVENTS = TreePackage.EVENT__CC_EVENTS;

	/**
	 * The feature id for the '<em><b>Base Class</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CYBERSECURITY_EVENT__BASE_CLASS = TreePackage.EVENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Threat Scenario</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CYBERSECURITY_EVENT__THREAT_SCENARIO = TreePackage.EVENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Damage Scenario</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CYBERSECURITY_EVENT__DAMAGE_SCENARIO = TreePackage.EVENT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Cybersecurity Event</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CYBERSECURITY_EVENT_FEATURE_COUNT = TreePackage.EVENT_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Cybersecurity Event</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CYBERSECURITY_EVENT_OPERATION_COUNT = TreePackage.EVENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.WeaknessImpl <em>Weakness</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.WeaknessImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getWeakness()
	 * @generated
	 */
	int WEAKNESS = 1;

	/**
	 * The feature id for the '<em><b>Is CCE</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAKNESS__IS_CCE = ThreatsPropagationPackage.INTERNAL_FAULT__IS_CCE;

	/**
	 * The feature id for the '<em><b>Cc Events</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAKNESS__CC_EVENTS = ThreatsPropagationPackage.INTERNAL_FAULT__CC_EVENTS;

	/**
	 * The feature id for the '<em><b>Occurrence</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAKNESS__OCCURRENCE = ThreatsPropagationPackage.INTERNAL_FAULT__OCCURRENCE;

	/**
	 * The feature id for the '<em><b>Base Transition</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAKNESS__BASE_TRANSITION = ThreatsPropagationPackage.INTERNAL_FAULT__BASE_TRANSITION;

	/**
	 * The feature id for the '<em><b>Weight</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAKNESS__WEIGHT = ThreatsPropagationPackage.INTERNAL_FAULT__WEIGHT;

	/**
	 * The feature id for the '<em><b>Abstraction</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAKNESS__ABSTRACTION = ThreatsPropagationPackage.INTERNAL_FAULT__ABSTRACTION;

	/**
	 * The feature id for the '<em><b>Cwe Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAKNESS__CWE_ID = ThreatsPropagationPackage.INTERNAL_FAULT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Weakness</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAKNESS_FEATURE_COUNT = ThreatsPropagationPackage.INTERNAL_FAULT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Weakness</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAKNESS_OPERATION_COUNT = ThreatsPropagationPackage.INTERNAL_FAULT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.DamageScenarioImpl <em>Damage Scenario</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.DamageScenarioImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getDamageScenario()
	 * @generated
	 */
	int DAMAGE_SCENARIO = 2;

	/**
	 * The feature id for the '<em><b>Base Class</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DAMAGE_SCENARIO__BASE_CLASS = 0;

	/**
	 * The feature id for the '<em><b>Safety Impact</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DAMAGE_SCENARIO__SAFETY_IMPACT = 1;

	/**
	 * The feature id for the '<em><b>Financial Impact</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DAMAGE_SCENARIO__FINANCIAL_IMPACT = 2;

	/**
	 * The feature id for the '<em><b>Operational Impact</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DAMAGE_SCENARIO__OPERATIONAL_IMPACT = 3;

	/**
	 * The feature id for the '<em><b>Privacy Impact</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DAMAGE_SCENARIO__PRIVACY_IMPACT = 4;

	/**
	 * The number of structural features of the '<em>Damage Scenario</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DAMAGE_SCENARIO_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Damage Scenario</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DAMAGE_SCENARIO_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.AssetImpl <em>Asset</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.AssetImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getAsset()
	 * @generated
	 */
	int ASSET = 3;

	/**
	 * The feature id for the '<em><b>Base Component</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSET__BASE_COMPONENT = 0;

	/**
	 * The feature id for the '<em><b>Base Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSET__BASE_PORT = 1;

	/**
	 * The feature id for the '<em><b>Cybersecurity Properties</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSET__CYBERSECURITY_PROPERTIES = 2;

	/**
	 * The number of structural features of the '<em>Asset</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSET_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Asset</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSET_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Stride <em>Stride</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Stride
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getStride()
	 * @generated
	 */
	int STRIDE = 4;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty <em>Cybersecurity Property</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getCybersecurityProperty()
	 * @generated
	 */
	int CYBERSECURITY_PROPERTY = 5;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory <em>Impact Category</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getImpactCategory()
	 * @generated
	 */
	int IMPACT_CATEGORY = 6;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating <em>Impact Rating</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getImpactRating()
	 * @generated
	 */
	int IMPACT_RATING = 7;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating <em>Feasibility Rating</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getFeasibilityRating()
	 * @generated
	 */
	int FEASIBILITY_RATING = 8;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityMethod <em>Feasibility Method</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityMethod
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getFeasibilityMethod()
	 * @generated
	 */
	int FEASIBILITY_METHOD = 9;


	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel <em>Risk Level</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getRiskLevel()
	 * @generated
	 */
	int RISK_LEVEL = 10;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CWEAbstraction <em>CWE Abstraction</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CWEAbstraction
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getCWEAbstraction()
	 * @generated
	 */
	int CWE_ABSTRACTION = 11;


	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent <em>Cybersecurity Event</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cybersecurity Event</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent
	 * @generated
	 */
	EClass getCybersecurityEvent();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getBase_Class <em>Base Class</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Base Class</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getBase_Class()
	 * @see #getCybersecurityEvent()
	 * @generated
	 */
	EReference getCybersecurityEvent_Base_Class();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getThreatScenario <em>Threat Scenario</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Threat Scenario</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getThreatScenario()
	 * @see #getCybersecurityEvent()
	 * @generated
	 */
	EReference getCybersecurityEvent_ThreatScenario();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getDamageScenario <em>Damage Scenario</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Damage Scenario</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent#getDamageScenario()
	 * @see #getCybersecurityEvent()
	 * @generated
	 */
	EReference getCybersecurityEvent_DamageScenario();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Weakness <em>Weakness</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Weakness</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Weakness
	 * @generated
	 */
	EClass getWeakness();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Weakness#getCweId <em>Cwe Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cwe Id</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Weakness#getCweId()
	 * @see #getWeakness()
	 * @generated
	 */
	EAttribute getWeakness_CweId();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario <em>Damage Scenario</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Damage Scenario</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario
	 * @generated
	 */
	EClass getDamageScenario();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getBase_Class <em>Base Class</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Base Class</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getBase_Class()
	 * @see #getDamageScenario()
	 * @generated
	 */
	EReference getDamageScenario_Base_Class();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getSafetyImpact <em>Safety Impact</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Safety Impact</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getSafetyImpact()
	 * @see #getDamageScenario()
	 * @generated
	 */
	EAttribute getDamageScenario_SafetyImpact();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getFinancialImpact <em>Financial Impact</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Financial Impact</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getFinancialImpact()
	 * @see #getDamageScenario()
	 * @generated
	 */
	EAttribute getDamageScenario_FinancialImpact();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getOperationalImpact <em>Operational Impact</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Operational Impact</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getOperationalImpact()
	 * @see #getDamageScenario()
	 * @generated
	 */
	EAttribute getDamageScenario_OperationalImpact();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getPrivacyImpact <em>Privacy Impact</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Privacy Impact</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario#getPrivacyImpact()
	 * @see #getDamageScenario()
	 * @generated
	 */
	EAttribute getDamageScenario_PrivacyImpact();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Asset <em>Asset</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Asset</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Asset
	 * @generated
	 */
	EClass getAsset();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Asset#getBase_Component <em>Base Component</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Base Component</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Asset#getBase_Component()
	 * @see #getAsset()
	 * @generated
	 */
	EReference getAsset_Base_Component();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Asset#getBase_Port <em>Base Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Base Port</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Asset#getBase_Port()
	 * @see #getAsset()
	 * @generated
	 */
	EReference getAsset_Base_Port();

	/**
	 * Returns the meta object for the attribute list '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Asset#getCybersecurityProperties <em>Cybersecurity Properties</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Cybersecurity Properties</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Asset#getCybersecurityProperties()
	 * @see #getAsset()
	 * @generated
	 */
	EAttribute getAsset_CybersecurityProperties();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Stride <em>Stride</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Stride</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Stride
	 * @generated
	 */
	EEnum getStride();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty <em>Cybersecurity Property</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Cybersecurity Property</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty
	 * @generated
	 */
	EEnum getCybersecurityProperty();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory <em>Impact Category</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Impact Category</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory
	 * @generated
	 */
	EEnum getImpactCategory();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating <em>Impact Rating</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Impact Rating</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
	 * @generated
	 */
	EEnum getImpactRating();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating <em>Feasibility Rating</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Feasibility Rating</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating
	 * @generated
	 */
	EEnum getFeasibilityRating();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityMethod <em>Feasibility Method</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Feasibility Method</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityMethod
	 * @generated
	 */
	EEnum getFeasibilityMethod();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel <em>Risk Level</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Risk Level</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel
	 * @generated
	 */
	EEnum getRiskLevel();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CWEAbstraction <em>CWE Abstraction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>CWE Abstraction</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CWEAbstraction
	 * @generated
	 */
	EEnum getCWEAbstraction();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	SecurityFactory getSecurityFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.CybersecurityEventImpl <em>Cybersecurity Event</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.CybersecurityEventImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getCybersecurityEvent()
		 * @generated
		 */
		EClass CYBERSECURITY_EVENT = eINSTANCE.getCybersecurityEvent();

		/**
		 * The meta object literal for the '<em><b>Base Class</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CYBERSECURITY_EVENT__BASE_CLASS = eINSTANCE.getCybersecurityEvent_Base_Class();

		/**
		 * The meta object literal for the '<em><b>Threat Scenario</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CYBERSECURITY_EVENT__THREAT_SCENARIO = eINSTANCE.getCybersecurityEvent_ThreatScenario();

		/**
		 * The meta object literal for the '<em><b>Damage Scenario</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CYBERSECURITY_EVENT__DAMAGE_SCENARIO = eINSTANCE.getCybersecurityEvent_DamageScenario();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.WeaknessImpl <em>Weakness</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.WeaknessImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getWeakness()
		 * @generated
		 */
		EClass WEAKNESS = eINSTANCE.getWeakness();

		/**
		 * The meta object literal for the '<em><b>Cwe Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute WEAKNESS__CWE_ID = eINSTANCE.getWeakness_CweId();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.DamageScenarioImpl <em>Damage Scenario</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.DamageScenarioImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getDamageScenario()
		 * @generated
		 */
		EClass DAMAGE_SCENARIO = eINSTANCE.getDamageScenario();

		/**
		 * The meta object literal for the '<em><b>Base Class</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference DAMAGE_SCENARIO__BASE_CLASS = eINSTANCE.getDamageScenario_Base_Class();

		/**
		 * The meta object literal for the '<em><b>Safety Impact</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DAMAGE_SCENARIO__SAFETY_IMPACT = eINSTANCE.getDamageScenario_SafetyImpact();

		/**
		 * The meta object literal for the '<em><b>Financial Impact</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DAMAGE_SCENARIO__FINANCIAL_IMPACT = eINSTANCE.getDamageScenario_FinancialImpact();

		/**
		 * The meta object literal for the '<em><b>Operational Impact</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DAMAGE_SCENARIO__OPERATIONAL_IMPACT = eINSTANCE.getDamageScenario_OperationalImpact();

		/**
		 * The meta object literal for the '<em><b>Privacy Impact</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DAMAGE_SCENARIO__PRIVACY_IMPACT = eINSTANCE.getDamageScenario_PrivacyImpact();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.AssetImpl <em>Asset</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.AssetImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getAsset()
		 * @generated
		 */
		EClass ASSET = eINSTANCE.getAsset();

		/**
		 * The meta object literal for the '<em><b>Base Component</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ASSET__BASE_COMPONENT = eINSTANCE.getAsset_Base_Component();

		/**
		 * The meta object literal for the '<em><b>Base Port</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ASSET__BASE_PORT = eINSTANCE.getAsset_Base_Port();

		/**
		 * The meta object literal for the '<em><b>Cybersecurity Properties</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ASSET__CYBERSECURITY_PROPERTIES = eINSTANCE.getAsset_CybersecurityProperties();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.Stride <em>Stride</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.Stride
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getStride()
		 * @generated
		 */
		EEnum STRIDE = eINSTANCE.getStride();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty <em>Cybersecurity Property</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getCybersecurityProperty()
		 * @generated
		 */
		EEnum CYBERSECURITY_PROPERTY = eINSTANCE.getCybersecurityProperty();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory <em>Impact Category</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getImpactCategory()
		 * @generated
		 */
		EEnum IMPACT_CATEGORY = eINSTANCE.getImpactCategory();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating <em>Impact Rating</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getImpactRating()
		 * @generated
		 */
		EEnum IMPACT_RATING = eINSTANCE.getImpactRating();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating <em>Feasibility Rating</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getFeasibilityRating()
		 * @generated
		 */
		EEnum FEASIBILITY_RATING = eINSTANCE.getFeasibilityRating();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityMethod <em>Feasibility Method</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityMethod
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getFeasibilityMethod()
		 * @generated
		 */
		EEnum FEASIBILITY_METHOD = eINSTANCE.getFeasibilityMethod();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel <em>Risk Level</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getRiskLevel()
		 * @generated
		 */
		EEnum RISK_LEVEL = eINSTANCE.getRiskLevel();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Security.CWEAbstraction <em>CWE Abstraction</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.CWEAbstraction
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Security.impl.SecurityPackageImpl#getCWEAbstraction()
		 * @generated
		 */
		EEnum CWE_ABSTRACTION = eINSTANCE.getCWEAbstraction();

	}

} //SecurityPackage
