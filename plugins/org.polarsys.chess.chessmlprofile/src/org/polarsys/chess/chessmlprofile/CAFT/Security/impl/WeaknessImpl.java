/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Security.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.polarsys.chess.chessmlprofile.CAFT.Security.SecurityPackage;
import org.polarsys.chess.chessmlprofile.CAFT.Security.Weakness;

import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.InternalFaultImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Weakness</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Security.impl.WeaknessImpl#getCweId <em>Cwe Id</em>}</li>
 * </ul>
 *
 * @generated
 */
public class WeaknessImpl extends InternalFaultImpl implements Weakness {
	/**
	 * The default value of the '{@link #getCweId() <em>Cwe Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCweId()
	 * @generated
	 * @ordered
	 */
	protected static final String CWE_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCweId() <em>Cwe Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCweId()
	 * @generated
	 * @ordered
	 */
	protected String cweId = CWE_ID_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected WeaknessImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SecurityPackage.Literals.WEAKNESS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCweId() {
		return cweId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCweId(String newCweId) {
		String oldCweId = cweId;
		cweId = newCweId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SecurityPackage.WEAKNESS__CWE_ID, oldCweId, cweId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case SecurityPackage.WEAKNESS__CWE_ID:
				return getCweId();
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
			case SecurityPackage.WEAKNESS__CWE_ID:
				setCweId((String)newValue);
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
			case SecurityPackage.WEAKNESS__CWE_ID:
				setCweId(CWE_ID_EDEFAULT);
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
			case SecurityPackage.WEAKNESS__CWE_ID:
				return CWE_ID_EDEFAULT == null ? cweId != null : !CWE_ID_EDEFAULT.equals(cweId);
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
		result.append(" (cweId: ");
		result.append(cweId);
		result.append(')');
		return result.toString();
	}

} //WeaknessImpl
