/**
 */
package org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.DependabilityThreat;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.Event;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage;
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
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.ErrorStateImpl#isCCE <em>Is CCE</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.ErrorStateImpl#getCcEvents <em>Cc Events</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.ErrorStateImpl#isLatent <em>Latent</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.ErrorStateImpl#isDetected <em>Detected</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.ErrorStateImpl#isByzantine <em>Byzantine</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ErrorStateImpl extends ThreatStateImpl implements ErrorState {
	/**
	 * The default value of the '{@link #isCCE() <em>Is CCE</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isCCE()
	 * @generated
	 * @ordered
	 */
	protected static final boolean IS_CCE_EDEFAULT = false;
	/**
	 * The cached value of the '{@link #isCCE() <em>Is CCE</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isCCE()
	 * @generated
	 * @ordered
	 */
	protected boolean isCCE = IS_CCE_EDEFAULT;
	/**
	 * The cached value of the '{@link #getCcEvents() <em>Cc Events</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCcEvents()
	 * @generated
	 * @ordered
	 */
	protected EList<Event> ccEvents;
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
	public boolean isCCE() {
		return isCCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIsCCE(boolean newIsCCE) {
		boolean oldIsCCE = isCCE;
		isCCE = newIsCCE;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ERROR_STATE__IS_CCE, oldIsCCE, isCCE));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Event> getCcEvents() {
		if (ccEvents == null) {
			ccEvents = new EObjectResolvingEList<Event>(Event.class, this, ThreatsPropagationPackage.ERROR_STATE__CC_EVENTS);
		}
		return ccEvents;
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
			case ThreatsPropagationPackage.ERROR_STATE__IS_CCE:
				return isCCE();
			case ThreatsPropagationPackage.ERROR_STATE__CC_EVENTS:
				return getCcEvents();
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
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case ThreatsPropagationPackage.ERROR_STATE__IS_CCE:
				setIsCCE((Boolean)newValue);
				return;
			case ThreatsPropagationPackage.ERROR_STATE__CC_EVENTS:
				getCcEvents().clear();
				getCcEvents().addAll((Collection<? extends Event>)newValue);
				return;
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
			case ThreatsPropagationPackage.ERROR_STATE__IS_CCE:
				setIsCCE(IS_CCE_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ERROR_STATE__CC_EVENTS:
				getCcEvents().clear();
				return;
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
			case ThreatsPropagationPackage.ERROR_STATE__IS_CCE:
				return isCCE != IS_CCE_EDEFAULT;
			case ThreatsPropagationPackage.ERROR_STATE__CC_EVENTS:
				return ccEvents != null && !ccEvents.isEmpty();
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
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == Event.class) {
			switch (derivedFeatureID) {
				case ThreatsPropagationPackage.ERROR_STATE__IS_CCE: return TreePackage.EVENT__IS_CCE;
				case ThreatsPropagationPackage.ERROR_STATE__CC_EVENTS: return TreePackage.EVENT__CC_EVENTS;
				default: return -1;
			}
		}
		if (baseClass == DependabilityThreat.class) {
			switch (derivedFeatureID) {
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == Event.class) {
			switch (baseFeatureID) {
				case TreePackage.EVENT__IS_CCE: return ThreatsPropagationPackage.ERROR_STATE__IS_CCE;
				case TreePackage.EVENT__CC_EVENTS: return ThreatsPropagationPackage.ERROR_STATE__CC_EVENTS;
				default: return -1;
			}
		}
		if (baseClass == DependabilityThreat.class) {
			switch (baseFeatureID) {
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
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
		result.append(" (isCCE: ");
		result.append(isCCE);
		result.append(", latent: ");
		result.append(latent);
		result.append(", detected: ");
		result.append(detected);
		result.append(", byzantine: ");
		result.append(byzantine);
		result.append(')');
		return result.toString();
	}

} //ErrorStateImpl
