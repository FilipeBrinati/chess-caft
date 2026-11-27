/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Components.impl;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent;
import org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage;

import org.polarsys.chess.chessmlprofile.CAFT.Levels.ASIL;
import org.polarsys.chess.chessmlprofile.CAFT.Levels.CAL;

import org.polarsys.chess.chessmlprofile.ComponentModel.impl.ComponentImplementationImpl;

import org.polarsys.chess.chessmlprofile.Core.CHESSViews.CAFTRealizationView;
import org.polarsys.chess.chessmlprofile.Dependability.DependableComponent.FailureMode;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>CAFT Component</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTComponentImpl#getHazard <em>Hazard</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTComponentImpl#getRequiredSafetyLevel <em>Required Safety Level</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTComponentImpl#getRequiredSecurityLevel <em>Required Security Level</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTComponentImpl#getRealizationViews <em>Realization Views</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTComponentImpl#getPreferredRV <em>Preferred RV</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CAFTComponentImpl extends ComponentImplementationImpl implements CAFTComponent {
	/**
	 * The cached value of the '{@link #getHazard() <em>Hazard</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHazard()
	 * @generated
	 * @ordered
	 */
	protected FailureMode hazard;

	/**
	 * The cached value of the '{@link #getRequiredSafetyLevel() <em>Required Safety Level</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRequiredSafetyLevel()
	 * @generated
	 * @ordered
	 */
	protected ASIL requiredSafetyLevel;

	/**
	 * The cached value of the '{@link #getRequiredSecurityLevel() <em>Required Security Level</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRequiredSecurityLevel()
	 * @generated
	 * @ordered
	 */
	protected CAL requiredSecurityLevel;

	/**
	 * The cached value of the '{@link #getRealizationViews() <em>Realization Views</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRealizationViews()
	 * @generated
	 * @ordered
	 */
	protected EList<CAFTRealizationView> realizationViews;

	/**
	 * The cached value of the '{@link #getPreferredRV() <em>Preferred RV</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPreferredRV()
	 * @generated
	 * @ordered
	 */
	protected CAFTRealizationView preferredRV;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CAFTComponentImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ComponentsPackage.Literals.CAFT_COMPONENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FailureMode getHazard() {
		if (hazard != null && hazard.eIsProxy()) {
			InternalEObject oldHazard = (InternalEObject)hazard;
			hazard = (FailureMode)eResolveProxy(oldHazard);
			if (hazard != oldHazard) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ComponentsPackage.CAFT_COMPONENT__HAZARD, oldHazard, hazard));
			}
		}
		return hazard;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public FailureMode basicGetHazard() {
		return hazard;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHazard(FailureMode newHazard) {
		FailureMode oldHazard = hazard;
		hazard = newHazard;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ComponentsPackage.CAFT_COMPONENT__HAZARD, oldHazard, hazard));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASIL getRequiredSafetyLevel() {
		return requiredSafetyLevel;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetRequiredSafetyLevel(ASIL newRequiredSafetyLevel, NotificationChain msgs) {
		ASIL oldRequiredSafetyLevel = requiredSafetyLevel;
		requiredSafetyLevel = newRequiredSafetyLevel;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, ComponentsPackage.CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL, oldRequiredSafetyLevel, newRequiredSafetyLevel);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRequiredSafetyLevel(ASIL newRequiredSafetyLevel) {
		if (newRequiredSafetyLevel != requiredSafetyLevel) {
			NotificationChain msgs = null;
			if (requiredSafetyLevel != null)
				msgs = ((InternalEObject)requiredSafetyLevel).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - ComponentsPackage.CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL, null, msgs);
			if (newRequiredSafetyLevel != null)
				msgs = ((InternalEObject)newRequiredSafetyLevel).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - ComponentsPackage.CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL, null, msgs);
			msgs = basicSetRequiredSafetyLevel(newRequiredSafetyLevel, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ComponentsPackage.CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL, newRequiredSafetyLevel, newRequiredSafetyLevel));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CAL getRequiredSecurityLevel() {
		return requiredSecurityLevel;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetRequiredSecurityLevel(CAL newRequiredSecurityLevel, NotificationChain msgs) {
		CAL oldRequiredSecurityLevel = requiredSecurityLevel;
		requiredSecurityLevel = newRequiredSecurityLevel;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, ComponentsPackage.CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL, oldRequiredSecurityLevel, newRequiredSecurityLevel);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRequiredSecurityLevel(CAL newRequiredSecurityLevel) {
		if (newRequiredSecurityLevel != requiredSecurityLevel) {
			NotificationChain msgs = null;
			if (requiredSecurityLevel != null)
				msgs = ((InternalEObject)requiredSecurityLevel).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - ComponentsPackage.CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL, null, msgs);
			if (newRequiredSecurityLevel != null)
				msgs = ((InternalEObject)newRequiredSecurityLevel).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - ComponentsPackage.CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL, null, msgs);
			msgs = basicSetRequiredSecurityLevel(newRequiredSecurityLevel, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ComponentsPackage.CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL, newRequiredSecurityLevel, newRequiredSecurityLevel));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<CAFTRealizationView> getRealizationViews() {
		if (realizationViews == null) {
			realizationViews = new EObjectResolvingEList<CAFTRealizationView>(CAFTRealizationView.class, this, ComponentsPackage.CAFT_COMPONENT__REALIZATION_VIEWS);
		}
		return realizationViews;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CAFTRealizationView getPreferredRV() {
		if (preferredRV != null && preferredRV.eIsProxy()) {
			InternalEObject oldPreferredRV = (InternalEObject)preferredRV;
			preferredRV = (CAFTRealizationView)eResolveProxy(oldPreferredRV);
			if (preferredRV != oldPreferredRV) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ComponentsPackage.CAFT_COMPONENT__PREFERRED_RV, oldPreferredRV, preferredRV));
			}
		}
		return preferredRV;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CAFTRealizationView basicGetPreferredRV() {
		return preferredRV;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPreferredRV(CAFTRealizationView newPreferredRV) {
		CAFTRealizationView oldPreferredRV = preferredRV;
		preferredRV = newPreferredRV;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ComponentsPackage.CAFT_COMPONENT__PREFERRED_RV, oldPreferredRV, preferredRV));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL:
				return basicSetRequiredSafetyLevel(null, msgs);
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL:
				return basicSetRequiredSecurityLevel(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ComponentsPackage.CAFT_COMPONENT__HAZARD:
				if (resolve) return getHazard();
				return basicGetHazard();
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL:
				return getRequiredSafetyLevel();
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL:
				return getRequiredSecurityLevel();
			case ComponentsPackage.CAFT_COMPONENT__REALIZATION_VIEWS:
				return getRealizationViews();
			case ComponentsPackage.CAFT_COMPONENT__PREFERRED_RV:
				if (resolve) return getPreferredRV();
				return basicGetPreferredRV();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case ComponentsPackage.CAFT_COMPONENT__HAZARD:
				setHazard((FailureMode)newValue);
				return;
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL:
				setRequiredSafetyLevel((ASIL)newValue);
				return;
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL:
				setRequiredSecurityLevel((CAL)newValue);
				return;
			case ComponentsPackage.CAFT_COMPONENT__REALIZATION_VIEWS:
				getRealizationViews().clear();
				getRealizationViews().addAll((Collection<? extends CAFTRealizationView>)newValue);
				return;
			case ComponentsPackage.CAFT_COMPONENT__PREFERRED_RV:
				setPreferredRV((CAFTRealizationView)newValue);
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
			case ComponentsPackage.CAFT_COMPONENT__HAZARD:
				setHazard((FailureMode)null);
				return;
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL:
				setRequiredSafetyLevel((ASIL)null);
				return;
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL:
				setRequiredSecurityLevel((CAL)null);
				return;
			case ComponentsPackage.CAFT_COMPONENT__REALIZATION_VIEWS:
				getRealizationViews().clear();
				return;
			case ComponentsPackage.CAFT_COMPONENT__PREFERRED_RV:
				setPreferredRV((CAFTRealizationView)null);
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
			case ComponentsPackage.CAFT_COMPONENT__HAZARD:
				return hazard != null;
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL:
				return requiredSafetyLevel != null;
			case ComponentsPackage.CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL:
				return requiredSecurityLevel != null;
			case ComponentsPackage.CAFT_COMPONENT__REALIZATION_VIEWS:
				return realizationViews != null && !realizationViews.isEmpty();
			case ComponentsPackage.CAFT_COMPONENT__PREFERRED_RV:
				return preferredRV != null;
		}
		return super.eIsSet(featureID);
	}

} //CAFTComponentImpl
