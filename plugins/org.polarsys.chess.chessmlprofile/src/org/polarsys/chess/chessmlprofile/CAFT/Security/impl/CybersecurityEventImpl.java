/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Security.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.polarsys.chess.chessmlprofile.CAFT.Security.CybersecurityEvent;
import org.polarsys.chess.chessmlprofile.CAFT.Security.DamageScenario;
import org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage;

import org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.EventImpl;

import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Cybersecurity Event</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.CybersecurityEventImpl#getBase_Class <em>Base Class</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.CybersecurityEventImpl#getThreatScenario <em>Threat Scenario</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.CybersecurityEventImpl#getDamageScenario <em>Damage Scenario</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CybersecurityEventImpl extends EventImpl implements CybersecurityEvent {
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
	 * The cached value of the '{@link #getThreatScenario() <em>Threat Scenario</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getThreatScenario()
	 * @generated
	 * @ordered
	 */
	protected AttackScenario threatScenario;

	/**
	 * The cached value of the '{@link #getDamageScenario() <em>Damage Scenario</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDamageScenario()
	 * @generated
	 * @ordered
	 */
	protected DamageScenario damageScenario;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CybersecurityEventImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SecurityPackage.Literals.CYBERSECURITY_EVENT;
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
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SecurityPackage.CYBERSECURITY_EVENT__BASE_CLASS, oldBase_Class, base_Class));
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
			eNotify(new ENotificationImpl(this, Notification.SET, SecurityPackage.CYBERSECURITY_EVENT__BASE_CLASS, oldBase_Class, base_Class));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AttackScenario getThreatScenario() {
		if (threatScenario != null && threatScenario.eIsProxy()) {
			InternalEObject oldThreatScenario = (InternalEObject)threatScenario;
			threatScenario = (AttackScenario)eResolveProxy(oldThreatScenario);
			if (threatScenario != oldThreatScenario) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SecurityPackage.CYBERSECURITY_EVENT__THREAT_SCENARIO, oldThreatScenario, threatScenario));
			}
		}
		return threatScenario;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AttackScenario basicGetThreatScenario() {
		return threatScenario;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setThreatScenario(AttackScenario newThreatScenario) {
		AttackScenario oldThreatScenario = threatScenario;
		threatScenario = newThreatScenario;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SecurityPackage.CYBERSECURITY_EVENT__THREAT_SCENARIO, oldThreatScenario, threatScenario));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DamageScenario getDamageScenario() {
		if (damageScenario != null && damageScenario.eIsProxy()) {
			InternalEObject oldDamageScenario = (InternalEObject)damageScenario;
			damageScenario = (DamageScenario)eResolveProxy(oldDamageScenario);
			if (damageScenario != oldDamageScenario) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SecurityPackage.CYBERSECURITY_EVENT__DAMAGE_SCENARIO, oldDamageScenario, damageScenario));
			}
		}
		return damageScenario;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public DamageScenario basicGetDamageScenario() {
		return damageScenario;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDamageScenario(DamageScenario newDamageScenario) {
		DamageScenario oldDamageScenario = damageScenario;
		damageScenario = newDamageScenario;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SecurityPackage.CYBERSECURITY_EVENT__DAMAGE_SCENARIO, oldDamageScenario, damageScenario));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case SecurityPackage.CYBERSECURITY_EVENT__BASE_CLASS:
				if (resolve) return getBase_Class();
				return basicGetBase_Class();
			case SecurityPackage.CYBERSECURITY_EVENT__THREAT_SCENARIO:
				if (resolve) return getThreatScenario();
				return basicGetThreatScenario();
			case SecurityPackage.CYBERSECURITY_EVENT__DAMAGE_SCENARIO:
				if (resolve) return getDamageScenario();
				return basicGetDamageScenario();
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
			case SecurityPackage.CYBERSECURITY_EVENT__BASE_CLASS:
				setBase_Class((org.eclipse.uml2.uml.Class)newValue);
				return;
			case SecurityPackage.CYBERSECURITY_EVENT__THREAT_SCENARIO:
				setThreatScenario((AttackScenario)newValue);
				return;
			case SecurityPackage.CYBERSECURITY_EVENT__DAMAGE_SCENARIO:
				setDamageScenario((DamageScenario)newValue);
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
			case SecurityPackage.CYBERSECURITY_EVENT__BASE_CLASS:
				setBase_Class((org.eclipse.uml2.uml.Class)null);
				return;
			case SecurityPackage.CYBERSECURITY_EVENT__THREAT_SCENARIO:
				setThreatScenario((AttackScenario)null);
				return;
			case SecurityPackage.CYBERSECURITY_EVENT__DAMAGE_SCENARIO:
				setDamageScenario((DamageScenario)null);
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
			case SecurityPackage.CYBERSECURITY_EVENT__BASE_CLASS:
				return base_Class != null;
			case SecurityPackage.CYBERSECURITY_EVENT__THREAT_SCENARIO:
				return threatScenario != null;
			case SecurityPackage.CYBERSECURITY_EVENT__DAMAGE_SCENARIO:
				return damageScenario != null;
		}
		return super.eIsSet(featureID);
	}

} //CybersecurityEventImpl
