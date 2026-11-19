/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Security.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario;
import org.polarsys.chess.chessmlprofile.CAFT.Security.ImpactRating;
import org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Damage Scenario</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.DamageScenarioImpl#getBase_Class <em>Base Class</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.DamageScenarioImpl#getSafetyImpact <em>Safety Impact</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.DamageScenarioImpl#getFinancialImpact <em>Financial Impact</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.DamageScenarioImpl#getOperationalImpact <em>Operational Impact</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.DamageScenarioImpl#getPrivacyImpact <em>Privacy Impact</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DamageScenarioImpl extends MinimalEObjectImpl.Container implements DamageScenario {
	/**
	 * The cached value of the '{@link #getBase_Class() <em>Base Class</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBase_Class()
	 * @generated
	 * @ordered
	 */
	protected org.eclipse.uml2.uml.Class base_Class;

	/**
	 * The default value of the '{@link #getSafetyImpact() <em>Safety Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSafetyImpact()
	 * @generated
	 * @ordered
	 */
	protected static final ImpactRating SAFETY_IMPACT_EDEFAULT = ImpactRating.NEGLIGIBLE;

	/**
	 * The cached value of the '{@link #getSafetyImpact() <em>Safety Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSafetyImpact()
	 * @generated
	 * @ordered
	 */
	protected ImpactRating safetyImpact = SAFETY_IMPACT_EDEFAULT;

	/**
	 * The default value of the '{@link #getFinancialImpact() <em>Financial Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFinancialImpact()
	 * @generated
	 * @ordered
	 */
	protected static final ImpactRating FINANCIAL_IMPACT_EDEFAULT = ImpactRating.NEGLIGIBLE;

	/**
	 * The cached value of the '{@link #getFinancialImpact() <em>Financial Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFinancialImpact()
	 * @generated
	 * @ordered
	 */
	protected ImpactRating financialImpact = FINANCIAL_IMPACT_EDEFAULT;

	/**
	 * The default value of the '{@link #getOperationalImpact() <em>Operational Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperationalImpact()
	 * @generated
	 * @ordered
	 */
	protected static final ImpactRating OPERATIONAL_IMPACT_EDEFAULT = ImpactRating.NEGLIGIBLE;

	/**
	 * The cached value of the '{@link #getOperationalImpact() <em>Operational Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperationalImpact()
	 * @generated
	 * @ordered
	 */
	protected ImpactRating operationalImpact = OPERATIONAL_IMPACT_EDEFAULT;

	/**
	 * The default value of the '{@link #getPrivacyImpact() <em>Privacy Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPrivacyImpact()
	 * @generated
	 * @ordered
	 */
	protected static final ImpactRating PRIVACY_IMPACT_EDEFAULT = ImpactRating.NEGLIGIBLE;

	/**
	 * The cached value of the '{@link #getPrivacyImpact() <em>Privacy Impact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPrivacyImpact()
	 * @generated
	 * @ordered
	 */
	protected ImpactRating privacyImpact = PRIVACY_IMPACT_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DamageScenarioImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SecurityPackage.Literals.DAMAGE_SCENARIO;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public org.eclipse.uml2.uml.Class getBase_Class() {
		if (base_Class != null && base_Class.eIsProxy()) {
			InternalEObject oldBase_Class = (InternalEObject)base_Class;
			base_Class = (org.eclipse.uml2.uml.Class)eResolveProxy(oldBase_Class);
			if (base_Class != oldBase_Class) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SecurityPackage.DAMAGE_SCENARIO__BASE_CLASS, oldBase_Class, base_Class));
			}
		}
		return base_Class;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public org.eclipse.uml2.uml.Class basicGetBase_Class() {
		return base_Class;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBase_Class(org.eclipse.uml2.uml.Class newBase_Class) {
		org.eclipse.uml2.uml.Class oldBase_Class = base_Class;
		base_Class = newBase_Class;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SecurityPackage.DAMAGE_SCENARIO__BASE_CLASS, oldBase_Class, base_Class));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImpactRating getSafetyImpact() {
		return safetyImpact;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSafetyImpact(ImpactRating newSafetyImpact) {
		ImpactRating oldSafetyImpact = safetyImpact;
		safetyImpact = newSafetyImpact == null ? SAFETY_IMPACT_EDEFAULT : newSafetyImpact;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SecurityPackage.DAMAGE_SCENARIO__SAFETY_IMPACT, oldSafetyImpact, safetyImpact));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImpactRating getFinancialImpact() {
		return financialImpact;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFinancialImpact(ImpactRating newFinancialImpact) {
		ImpactRating oldFinancialImpact = financialImpact;
		financialImpact = newFinancialImpact == null ? FINANCIAL_IMPACT_EDEFAULT : newFinancialImpact;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SecurityPackage.DAMAGE_SCENARIO__FINANCIAL_IMPACT, oldFinancialImpact, financialImpact));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImpactRating getOperationalImpact() {
		return operationalImpact;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOperationalImpact(ImpactRating newOperationalImpact) {
		ImpactRating oldOperationalImpact = operationalImpact;
		operationalImpact = newOperationalImpact == null ? OPERATIONAL_IMPACT_EDEFAULT : newOperationalImpact;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SecurityPackage.DAMAGE_SCENARIO__OPERATIONAL_IMPACT, oldOperationalImpact, operationalImpact));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImpactRating getPrivacyImpact() {
		return privacyImpact;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPrivacyImpact(ImpactRating newPrivacyImpact) {
		ImpactRating oldPrivacyImpact = privacyImpact;
		privacyImpact = newPrivacyImpact == null ? PRIVACY_IMPACT_EDEFAULT : newPrivacyImpact;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SecurityPackage.DAMAGE_SCENARIO__PRIVACY_IMPACT, oldPrivacyImpact, privacyImpact));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case SecurityPackage.DAMAGE_SCENARIO__BASE_CLASS:
				if (resolve) return getBase_Class();
				return basicGetBase_Class();
			case SecurityPackage.DAMAGE_SCENARIO__SAFETY_IMPACT:
				return getSafetyImpact();
			case SecurityPackage.DAMAGE_SCENARIO__FINANCIAL_IMPACT:
				return getFinancialImpact();
			case SecurityPackage.DAMAGE_SCENARIO__OPERATIONAL_IMPACT:
				return getOperationalImpact();
			case SecurityPackage.DAMAGE_SCENARIO__PRIVACY_IMPACT:
				return getPrivacyImpact();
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
			case SecurityPackage.DAMAGE_SCENARIO__BASE_CLASS:
				setBase_Class((org.eclipse.uml2.uml.Class)newValue);
				return;
			case SecurityPackage.DAMAGE_SCENARIO__SAFETY_IMPACT:
				setSafetyImpact((ImpactRating)newValue);
				return;
			case SecurityPackage.DAMAGE_SCENARIO__FINANCIAL_IMPACT:
				setFinancialImpact((ImpactRating)newValue);
				return;
			case SecurityPackage.DAMAGE_SCENARIO__OPERATIONAL_IMPACT:
				setOperationalImpact((ImpactRating)newValue);
				return;
			case SecurityPackage.DAMAGE_SCENARIO__PRIVACY_IMPACT:
				setPrivacyImpact((ImpactRating)newValue);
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
			case SecurityPackage.DAMAGE_SCENARIO__BASE_CLASS:
				setBase_Class((org.eclipse.uml2.uml.Class)null);
				return;
			case SecurityPackage.DAMAGE_SCENARIO__SAFETY_IMPACT:
				setSafetyImpact(SAFETY_IMPACT_EDEFAULT);
				return;
			case SecurityPackage.DAMAGE_SCENARIO__FINANCIAL_IMPACT:
				setFinancialImpact(FINANCIAL_IMPACT_EDEFAULT);
				return;
			case SecurityPackage.DAMAGE_SCENARIO__OPERATIONAL_IMPACT:
				setOperationalImpact(OPERATIONAL_IMPACT_EDEFAULT);
				return;
			case SecurityPackage.DAMAGE_SCENARIO__PRIVACY_IMPACT:
				setPrivacyImpact(PRIVACY_IMPACT_EDEFAULT);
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
			case SecurityPackage.DAMAGE_SCENARIO__BASE_CLASS:
				return base_Class != null;
			case SecurityPackage.DAMAGE_SCENARIO__SAFETY_IMPACT:
				return safetyImpact != SAFETY_IMPACT_EDEFAULT;
			case SecurityPackage.DAMAGE_SCENARIO__FINANCIAL_IMPACT:
				return financialImpact != FINANCIAL_IMPACT_EDEFAULT;
			case SecurityPackage.DAMAGE_SCENARIO__OPERATIONAL_IMPACT:
				return operationalImpact != OPERATIONAL_IMPACT_EDEFAULT;
			case SecurityPackage.DAMAGE_SCENARIO__PRIVACY_IMPACT:
				return privacyImpact != PRIVACY_IMPACT_EDEFAULT;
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
		result.append(" (safetyImpact: ");
		result.append(safetyImpact);
		result.append(", financialImpact: ");
		result.append(financialImpact);
		result.append(", operationalImpact: ");
		result.append(operationalImpact);
		result.append(", privacyImpact: ");
		result.append(privacyImpact);
		result.append(')');
		return result.toString();
	}

} //DamageScenarioImpl
