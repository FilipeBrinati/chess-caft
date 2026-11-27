/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Components.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

import org.eclipse.papyrus.MARTE.MARTE_DesignModel.GCM.impl.FlowPortImpl;

import org.eclipse.uml2.uml.Port;

import org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort;
import org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage;

import org.polarsys.chess.chessmlprofile.CAFT.Tree.Event;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>CAFT Port</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTPortImpl#isCCE <em>Is CCE</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTPortImpl#getCcEvents <em>Cc Events</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTPortImpl#getMappedPort <em>Mapped Port</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTPortImpl#isBoundary <em>Is Boundary</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CAFTPortImpl extends FlowPortImpl implements CAFTPort {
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
	 * The cached value of the '{@link #getMappedPort() <em>Mapped Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMappedPort()
	 * @generated
	 * @ordered
	 */
	protected Port mappedPort;

	/**
	 * The default value of the '{@link #isBoundary() <em>Is Boundary</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isBoundary()
	 * @generated
	 * @ordered
	 */
	protected static final boolean IS_BOUNDARY_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isBoundary() <em>Is Boundary</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isBoundary()
	 * @generated
	 * @ordered
	 */
	protected boolean isBoundary = IS_BOUNDARY_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CAFTPortImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ComponentsPackage.Literals.CAFT_PORT;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ComponentsPackage.CAFT_PORT__IS_CCE, oldIsCCE, isCCE));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Event> getCcEvents() {
		if (ccEvents == null) {
			ccEvents = new EObjectResolvingEList<Event>(Event.class, this, ComponentsPackage.CAFT_PORT__CC_EVENTS);
		}
		return ccEvents;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Port getMappedPort() {
		if (mappedPort != null && mappedPort.eIsProxy()) {
			InternalEObject oldMappedPort = (InternalEObject)mappedPort;
			mappedPort = (Port)eResolveProxy(oldMappedPort);
			if (mappedPort != oldMappedPort) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ComponentsPackage.CAFT_PORT__MAPPED_PORT, oldMappedPort, mappedPort));
			}
		}
		return mappedPort;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port basicGetMappedPort() {
		return mappedPort;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMappedPort(Port newMappedPort) {
		Port oldMappedPort = mappedPort;
		mappedPort = newMappedPort;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ComponentsPackage.CAFT_PORT__MAPPED_PORT, oldMappedPort, mappedPort));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isBoundary() {
		return isBoundary;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIsBoundary(boolean newIsBoundary) {
		boolean oldIsBoundary = isBoundary;
		isBoundary = newIsBoundary;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ComponentsPackage.CAFT_PORT__IS_BOUNDARY, oldIsBoundary, isBoundary));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ComponentsPackage.CAFT_PORT__IS_CCE:
				return isCCE();
			case ComponentsPackage.CAFT_PORT__CC_EVENTS:
				return getCcEvents();
			case ComponentsPackage.CAFT_PORT__MAPPED_PORT:
				if (resolve) return getMappedPort();
				return basicGetMappedPort();
			case ComponentsPackage.CAFT_PORT__IS_BOUNDARY:
				return isBoundary();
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
			case ComponentsPackage.CAFT_PORT__IS_CCE:
				setIsCCE((Boolean)newValue);
				return;
			case ComponentsPackage.CAFT_PORT__CC_EVENTS:
				getCcEvents().clear();
				getCcEvents().addAll((Collection<? extends Event>)newValue);
				return;
			case ComponentsPackage.CAFT_PORT__MAPPED_PORT:
				setMappedPort((Port)newValue);
				return;
			case ComponentsPackage.CAFT_PORT__IS_BOUNDARY:
				setIsBoundary((Boolean)newValue);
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
			case ComponentsPackage.CAFT_PORT__IS_CCE:
				setIsCCE(IS_CCE_EDEFAULT);
				return;
			case ComponentsPackage.CAFT_PORT__CC_EVENTS:
				getCcEvents().clear();
				return;
			case ComponentsPackage.CAFT_PORT__MAPPED_PORT:
				setMappedPort((Port)null);
				return;
			case ComponentsPackage.CAFT_PORT__IS_BOUNDARY:
				setIsBoundary(IS_BOUNDARY_EDEFAULT);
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
			case ComponentsPackage.CAFT_PORT__IS_CCE:
				return isCCE != IS_CCE_EDEFAULT;
			case ComponentsPackage.CAFT_PORT__CC_EVENTS:
				return ccEvents != null && !ccEvents.isEmpty();
			case ComponentsPackage.CAFT_PORT__MAPPED_PORT:
				return mappedPort != null;
			case ComponentsPackage.CAFT_PORT__IS_BOUNDARY:
				return isBoundary != IS_BOUNDARY_EDEFAULT;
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
				case ComponentsPackage.CAFT_PORT__IS_CCE: return TreePackage.EVENT__IS_CCE;
				case ComponentsPackage.CAFT_PORT__CC_EVENTS: return TreePackage.EVENT__CC_EVENTS;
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
				case TreePackage.EVENT__IS_CCE: return ComponentsPackage.CAFT_PORT__IS_CCE;
				case TreePackage.EVENT__CC_EVENTS: return ComponentsPackage.CAFT_PORT__CC_EVENTS;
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
		result.append(", isBoundary: ");
		result.append(isBoundary);
		result.append(')');
		return result.toString();
	}

} //CAFTPortImpl
