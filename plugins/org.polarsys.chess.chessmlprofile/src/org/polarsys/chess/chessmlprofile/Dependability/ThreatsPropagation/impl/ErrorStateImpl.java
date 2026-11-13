/**
 */
package org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ErrorState;
import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Error State</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.ErrorStateImpl#isLatent <em>Latent</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.ErrorStateImpl#isDetected <em>Detected</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.ErrorStateImpl#isByzantine <em>Byzantine</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ErrorStateImpl extends ThreatStateImpl implements ErrorState {
	/**
	 * The default value of the '{@link #isLatent() <em>Latent</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isLatent()
	 * @generated
	 * @ordered
	 */
	protected static final boolean LATENT_EDEFAULT = false;
	/**
	 * The cached value of the '{@link #isLatent() <em>Latent</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isLatent()
	 * @generated
	 * @ordered
	 */
	protected boolean latent = LATENT_EDEFAULT;
	/**
	 * The default value of the '{@link #isDetected() <em>Detected</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDetected()
	 * @generated
	 * @ordered
	 */
	protected static final boolean DETECTED_EDEFAULT = false;
	/**
	 * The cached value of the '{@link #isDetected() <em>Detected</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDetected()
	 * @generated
	 * @ordered
	 */
	protected boolean detected = DETECTED_EDEFAULT;
	/**
	 * The default value of the '{@link #isByzantine() <em>Byzantine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isByzantine()
	 * @generated
	 * @ordered
	 */
	protected static final boolean BYZANTINE_EDEFAULT = false;
	/**
	 * The cached value of the '{@link #isByzantine() <em>Byzantine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isByzantine()
	 * @generated
	 * @ordered
	 */
	protected boolean byzantine = BYZANTINE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ErrorStateImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ThreatsPropagationPackage.Literals.ERROR_STATE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isLatent() {
		return latent;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLatent(boolean newLatent) {
		boolean oldLatent = latent;
		latent = newLatent;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ERROR_STATE__LATENT, oldLatent, latent));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isDetected() {
		return detected;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDetected(boolean newDetected) {
		boolean oldDetected = detected;
		detected = newDetected;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ERROR_STATE__DETECTED, oldDetected, detected));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isByzantine() {
		return byzantine;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setByzantine(boolean newByzantine) {
		boolean oldByzantine = byzantine;
		byzantine = newByzantine;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ERROR_STATE__BYZANTINE, oldByzantine, byzantine));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ThreatsPropagationPackage.ERROR_STATE__LATENT:
				return isLatent();
			case ThreatsPropagationPackage.ERROR_STATE__DETECTED:
				return isDetected();
			case ThreatsPropagationPackage.ERROR_STATE__BYZANTINE:
				return isByzantine();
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
			case ThreatsPropagationPackage.ERROR_STATE__LATENT:
				setLatent((Boolean)newValue);
				return;
			case ThreatsPropagationPackage.ERROR_STATE__DETECTED:
				setDetected((Boolean)newValue);
				return;
			case ThreatsPropagationPackage.ERROR_STATE__BYZANTINE:
				setByzantine((Boolean)newValue);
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
			case ThreatsPropagationPackage.ERROR_STATE__LATENT:
				setLatent(LATENT_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ERROR_STATE__DETECTED:
				setDetected(DETECTED_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ERROR_STATE__BYZANTINE:
				setByzantine(BYZANTINE_EDEFAULT);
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
			case ThreatsPropagationPackage.ERROR_STATE__LATENT:
				return latent != LATENT_EDEFAULT;
			case ThreatsPropagationPackage.ERROR_STATE__DETECTED:
				return detected != DETECTED_EDEFAULT;
			case ThreatsPropagationPackage.ERROR_STATE__BYZANTINE:
				return byzantine != BYZANTINE_EDEFAULT;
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
		result.append(" (latent: ");
		result.append(latent);
		result.append(", detected: ");
		result.append(detected);
		result.append(", byzantine: ");
		result.append(byzantine);
		result.append(')');
		return result.toString();
	}

} //ErrorStateImpl
