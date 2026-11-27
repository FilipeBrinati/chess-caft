/**
 */
package org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.uml2.uml.Interaction;

import org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityProperty;
import org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating;
import org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactCategory;
import org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating;
import org.polarsys.chess.chessmlprofile.CAFT.Security.RiskLevel;
import org.polarsys.chess.chessmlprofile.CAFT.Security.Stride;
import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario;
import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Attack Scenario</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getFrequency <em>Frequency</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getProbSuccess <em>Prob Success</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getBase_Interaction <em>Base Interaction</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getRiskValue <em>Risk Value</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getThreatCategory <em>Threat Category</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getViolatedProperty <em>Violated Property</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getImpactCategory <em>Impact Category</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getImpactRating <em>Impact Rating</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getFeasibilityRating <em>Feasibility Rating</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackScenarioImpl#getRiskLevel <em>Risk Level</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AttackScenarioImpl extends MinimalEObjectImpl.Container implements AttackScenario {
	/**
	 * The default value of the '{@link #getFrequency() <em>Frequency</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFrequency()
	 * @generated
	 * @ordered
	 */
	protected static final double FREQUENCY_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getFrequency() <em>Frequency</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFrequency()
	 * @generated
	 * @ordered
	 */
	protected double frequency = FREQUENCY_EDEFAULT;

	/**
	 * The default value of the '{@link #getProbSuccess() <em>Prob Success</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProbSuccess()
	 * @generated
	 * @ordered
	 */
	protected static final double PROB_SUCCESS_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getProbSuccess() <em>Prob Success</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProbSuccess()
	 * @generated
	 * @ordered
	 */
	protected double probSuccess = PROB_SUCCESS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getBase_Interaction() <em>Base Interaction</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBase_Interaction()
	 * @generated
	 * @ordered
	 */
	protected Interaction base_Interaction;

	/**
	 * The default value of the '{@link #getRiskValue() <em>Risk Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRiskValue()
	 * @generated
	 * @ordered
	 */
	protected static final int RISK_VALUE_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getRiskValue() <em>Risk Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRiskValue()
	 * @generated
	 * @ordered
	 */
	protected int riskValue = RISK_VALUE_EDEFAULT;

	/**
	 * The default value of the '{@link #getThreatCategory() <em>Threat Category</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getThreatCategory()
	 * @generated
	 * @ordered
	 */
	protected static final Stride THREAT_CATEGORY_EDEFAULT = Stride.SPOOFING;

	/**
	 * The cached value of the '{@link #getThreatCategory() <em>Threat Category</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getThreatCategory()
	 * @generated
	 * @ordered
	 */
	protected Stride threatCategory = THREAT_CATEGORY_EDEFAULT;

	/**
	 * The default value of the '{@link #getViolatedProperty() <em>Violated Property</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getViolatedProperty()
	 * @generated
	 * @ordered
	 */
	protected static final CybersecurityProperty VIOLATED_PROPERTY_EDEFAULT = CybersecurityProperty.CONFIDENTIALITY;

	/**
	 * The cached value of the '{@link #getViolatedProperty() <em>Violated Property</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getViolatedProperty()
	 * @generated
	 * @ordered
	 */
	protected CybersecurityProperty violatedProperty = VIOLATED_PROPERTY_EDEFAULT;

	/**
	 * The default value of the '{@link #getImpactCategory() <em>Impact Category</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getImpactCategory()
	 * @generated
	 * @ordered
	 */
	protected static final ImpactCategory IMPACT_CATEGORY_EDEFAULT = ImpactCategory.SAFETY;

	/**
	 * The cached value of the '{@link #getImpactCategory() <em>Impact Category</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getImpactCategory()
	 * @generated
	 * @ordered
	 */
	protected ImpactCategory impactCategory = IMPACT_CATEGORY_EDEFAULT;

	/**
	 * The default value of the '{@link #getImpactRating() <em>Impact Rating</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getImpactRating()
	 * @generated
	 * @ordered
	 */
	protected static final ImpactRating IMPACT_RATING_EDEFAULT = ImpactRating.NEGLIGIBLE;

	/**
	 * The cached value of the '{@link #getImpactRating() <em>Impact Rating</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getImpactRating()
	 * @generated
	 * @ordered
	 */
	protected ImpactRating impactRating = IMPACT_RATING_EDEFAULT;

	/**
	 * The default value of the '{@link #getFeasibilityRating() <em>Feasibility Rating</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFeasibilityRating()
	 * @generated
	 * @ordered
	 */
	protected static final FeasibilityRating FEASIBILITY_RATING_EDEFAULT = FeasibilityRating.VERY_LOW;

	/**
	 * The cached value of the '{@link #getFeasibilityRating() <em>Feasibility Rating</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFeasibilityRating()
	 * @generated
	 * @ordered
	 */
	protected FeasibilityRating feasibilityRating = FEASIBILITY_RATING_EDEFAULT;

	/**
	 * The default value of the '{@link #getRiskLevel() <em>Risk Level</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRiskLevel()
	 * @generated
	 * @ordered
	 */
	protected static final RiskLevel RISK_LEVEL_EDEFAULT = RiskLevel.NO_EFFECT;

	/**
	 * The cached value of the '{@link #getRiskLevel() <em>Risk Level</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRiskLevel()
	 * @generated
	 * @ordered
	 */
	protected RiskLevel riskLevel = RISK_LEVEL_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AttackScenarioImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ThreatsPropagationPackage.Literals.ATTACK_SCENARIO;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getFrequency() {
		return frequency;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFrequency(double newFrequency) {
		double oldFrequency = frequency;
		frequency = newFrequency;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__FREQUENCY, oldFrequency, frequency));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getProbSuccess() {
		return probSuccess;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setProbSuccess(double newProbSuccess) {
		double oldProbSuccess = probSuccess;
		probSuccess = newProbSuccess;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__PROB_SUCCESS, oldProbSuccess, probSuccess));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Interaction getBase_Interaction() {
		if (base_Interaction != null && base_Interaction.eIsProxy()) {
			InternalEObject oldBase_Interaction = (InternalEObject)base_Interaction;
			base_Interaction = (Interaction)eResolveProxy(oldBase_Interaction);
			if (base_Interaction != oldBase_Interaction) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ThreatsPropagationPackage.ATTACK_SCENARIO__BASE_INTERACTION, oldBase_Interaction, base_Interaction));
			}
		}
		return base_Interaction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Interaction basicGetBase_Interaction() {
		return base_Interaction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBase_Interaction(Interaction newBase_Interaction) {
		Interaction oldBase_Interaction = base_Interaction;
		base_Interaction = newBase_Interaction;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__BASE_INTERACTION, oldBase_Interaction, base_Interaction));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getRiskValue() {
		return riskValue;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRiskValue(int newRiskValue) {
		int oldRiskValue = riskValue;
		riskValue = newRiskValue;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_VALUE, oldRiskValue, riskValue));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Stride getThreatCategory() {
		return threatCategory;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setThreatCategory(Stride newThreatCategory) {
		Stride oldThreatCategory = threatCategory;
		threatCategory = newThreatCategory == null ? THREAT_CATEGORY_EDEFAULT : newThreatCategory;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__THREAT_CATEGORY, oldThreatCategory, threatCategory));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CybersecurityProperty getViolatedProperty() {
		return violatedProperty;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setViolatedProperty(CybersecurityProperty newViolatedProperty) {
		CybersecurityProperty oldViolatedProperty = violatedProperty;
		violatedProperty = newViolatedProperty == null ? VIOLATED_PROPERTY_EDEFAULT : newViolatedProperty;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__VIOLATED_PROPERTY, oldViolatedProperty, violatedProperty));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImpactCategory getImpactCategory() {
		return impactCategory;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setImpactCategory(ImpactCategory newImpactCategory) {
		ImpactCategory oldImpactCategory = impactCategory;
		impactCategory = newImpactCategory == null ? IMPACT_CATEGORY_EDEFAULT : newImpactCategory;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_CATEGORY, oldImpactCategory, impactCategory));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImpactRating getImpactRating() {
		return impactRating;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setImpactRating(ImpactRating newImpactRating) {
		ImpactRating oldImpactRating = impactRating;
		impactRating = newImpactRating == null ? IMPACT_RATING_EDEFAULT : newImpactRating;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_RATING, oldImpactRating, impactRating));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FeasibilityRating getFeasibilityRating() {
		return feasibilityRating;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFeasibilityRating(FeasibilityRating newFeasibilityRating) {
		FeasibilityRating oldFeasibilityRating = feasibilityRating;
		feasibilityRating = newFeasibilityRating == null ? FEASIBILITY_RATING_EDEFAULT : newFeasibilityRating;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__FEASIBILITY_RATING, oldFeasibilityRating, feasibilityRating));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RiskLevel getRiskLevel() {
		return riskLevel;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRiskLevel(RiskLevel newRiskLevel) {
		RiskLevel oldRiskLevel = riskLevel;
		riskLevel = newRiskLevel == null ? RISK_LEVEL_EDEFAULT : newRiskLevel;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_LEVEL, oldRiskLevel, riskLevel));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ThreatsPropagationPackage.ATTACK_SCENARIO__FREQUENCY:
				return getFrequency();
			case ThreatsPropagationPackage.ATTACK_SCENARIO__PROB_SUCCESS:
				return getProbSuccess();
			case ThreatsPropagationPackage.ATTACK_SCENARIO__BASE_INTERACTION:
				if (resolve) return getBase_Interaction();
				return basicGetBase_Interaction();
			case ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_VALUE:
				return getRiskValue();
			case ThreatsPropagationPackage.ATTACK_SCENARIO__THREAT_CATEGORY:
				return getThreatCategory();
			case ThreatsPropagationPackage.ATTACK_SCENARIO__VIOLATED_PROPERTY:
				return getViolatedProperty();
			case ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_CATEGORY:
				return getImpactCategory();
			case ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_RATING:
				return getImpactRating();
			case ThreatsPropagationPackage.ATTACK_SCENARIO__FEASIBILITY_RATING:
				return getFeasibilityRating();
			case ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_LEVEL:
				return getRiskLevel();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case ThreatsPropagationPackage.ATTACK_SCENARIO__FREQUENCY:
				setFrequency((Double)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__PROB_SUCCESS:
				setProbSuccess((Double)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__BASE_INTERACTION:
				setBase_Interaction((Interaction)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_VALUE:
				setRiskValue((Integer)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__THREAT_CATEGORY:
				setThreatCategory((Stride)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__VIOLATED_PROPERTY:
				setViolatedProperty((CybersecurityProperty)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_CATEGORY:
				setImpactCategory((ImpactCategory)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_RATING:
				setImpactRating((ImpactRating)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__FEASIBILITY_RATING:
				setFeasibilityRating((FeasibilityRating)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_LEVEL:
				setRiskLevel((RiskLevel)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case ThreatsPropagationPackage.ATTACK_SCENARIO__FREQUENCY:
				setFrequency(FREQUENCY_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__PROB_SUCCESS:
				setProbSuccess(PROB_SUCCESS_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__BASE_INTERACTION:
				setBase_Interaction((Interaction)null);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_VALUE:
				setRiskValue(RISK_VALUE_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__THREAT_CATEGORY:
				setThreatCategory(THREAT_CATEGORY_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__VIOLATED_PROPERTY:
				setViolatedProperty(VIOLATED_PROPERTY_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_CATEGORY:
				setImpactCategory(IMPACT_CATEGORY_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_RATING:
				setImpactRating(IMPACT_RATING_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__FEASIBILITY_RATING:
				setFeasibilityRating(FEASIBILITY_RATING_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_LEVEL:
				setRiskLevel(RISK_LEVEL_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case ThreatsPropagationPackage.ATTACK_SCENARIO__FREQUENCY:
				return frequency != FREQUENCY_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__PROB_SUCCESS:
				return probSuccess != PROB_SUCCESS_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__BASE_INTERACTION:
				return base_Interaction != null;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_VALUE:
				return riskValue != RISK_VALUE_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__THREAT_CATEGORY:
				return threatCategory != THREAT_CATEGORY_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__VIOLATED_PROPERTY:
				return violatedProperty != VIOLATED_PROPERTY_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_CATEGORY:
				return impactCategory != IMPACT_CATEGORY_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__IMPACT_RATING:
				return impactRating != IMPACT_RATING_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__FEASIBILITY_RATING:
				return feasibilityRating != FEASIBILITY_RATING_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK_SCENARIO__RISK_LEVEL:
				return riskLevel != RISK_LEVEL_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (frequency: ");
		result.append(frequency);
		result.append(", probSuccess: ");
		result.append(probSuccess);
		result.append(", riskValue: ");
		result.append(riskValue);
		result.append(", threatCategory: ");
		result.append(threatCategory);
		result.append(", violatedProperty: ");
		result.append(violatedProperty);
		result.append(", impactCategory: ");
		result.append(impactCategory);
		result.append(", impactRating: ");
		result.append(impactRating);
		result.append(", feasibilityRating: ");
		result.append(feasibilityRating);
		result.append(", riskLevel: ");
		result.append(riskLevel);
		result.append(')');
		return result.toString();
	}

} //AttackScenarioImpl
