/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Tree.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

import org.polarsys.chess.chessmlprofile.CAFT.Tree.Event;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Event</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.EventImpl#isCCE <em>Is CCE</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.EventImpl#getCcEvents <em>Cc Events</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class EventImpl extends MinimalEObjectImpl.Container implements Event {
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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EventImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TreePackage.Literals.EVENT;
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
			eNotify(new ENotificationImpl(this, Notification.SET, TreePackage.EVENT__IS_CCE, oldIsCCE, isCCE));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Event> getCcEvents() {
		if (ccEvents == null) {
			ccEvents = new EObjectResolvingEList<Event>(Event.class, this, TreePackage.EVENT__CC_EVENTS);
		}
		return ccEvents;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TreePackage.EVENT__IS_CCE:
				return isCCE();
			case TreePackage.EVENT__CC_EVENTS:
				return getCcEvents();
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
			case TreePackage.EVENT__IS_CCE:
				setIsCCE((Boolean)newValue);
				return;
			case TreePackage.EVENT__CC_EVENTS:
				getCcEvents().clear();
				getCcEvents().addAll((Collection<? extends Event>)newValue);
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
			case TreePackage.EVENT__IS_CCE:
				setIsCCE(IS_CCE_EDEFAULT);
				return;
			case TreePackage.EVENT__CC_EVENTS:
				getCcEvents().clear();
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
			case TreePackage.EVENT__IS_CCE:
				return isCCE != IS_CCE_EDEFAULT;
			case TreePackage.EVENT__CC_EVENTS:
				return ccEvents != null && !ccEvents.isEmpty();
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
		result.append(" (isCCE: ");
		result.append(isCCE);
		result.append(')');
		return result.toString();
	}

} //EventImpl
