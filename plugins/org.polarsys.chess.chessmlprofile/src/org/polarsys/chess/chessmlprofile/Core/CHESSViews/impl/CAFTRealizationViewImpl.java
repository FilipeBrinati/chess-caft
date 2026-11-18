/**
 */
package org.polarsys.chess.chessmlprofile.Core.CHESSViews.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

import org.eclipse.uml2.uml.Property;
import org.eclipse.uml2.uml.Type;

import org.polarsys.chess.chessmlprofile.CAFT.Tree.Event;
import org.polarsys.chess.chessmlprofile.Core.CHESSViews.CAFTRealizationView;
import org.polarsys.chess.chessmlprofile.Core.CHESSViews.CHESSViewsPackage;

import org.polarsys.chess.chessmlprofile.Dependability.DependableComponent.FailureMode;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>CAFT Realization View</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Core.CHESSViews.impl.CAFTRealizationViewImpl#getHazard <em>Hazard</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Core.CHESSViews.impl.CAFTRealizationViewImpl#getExposedInstances <em>Exposed Instances</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Core.CHESSViews.impl.CAFTRealizationViewImpl#getExposedEvents <em>Exposed Events</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CAFTRealizationViewImpl extends DependabilityAnalysisViewImpl implements CAFTRealizationView {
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
	 * The cached value of the '{@link #getExposedInstances() <em>Exposed Instances</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExposedInstances()
	 * @generated
	 * @ordered
	 */
	protected EList<Property> exposedInstances;

	/**
	 * The cached value of the '{@link #getExposedEvents() <em>Exposed Events</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExposedEvents()
	 * @generated
	 * @ordered
	 */
	protected EList<Event> exposedEvents;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CAFTRealizationViewImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CHESSViewsPackage.Literals.CAFT_REALIZATION_VIEW;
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
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, CHESSViewsPackage.CAFT_REALIZATION_VIEW__HAZARD, oldHazard, hazard));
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
			eNotify(new ENotificationImpl(this, Notification.SET, CHESSViewsPackage.CAFT_REALIZATION_VIEW__HAZARD, oldHazard, hazard));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Property> getExposedInstances() {
		if (exposedInstances == null) {
			exposedInstances = new EObjectResolvingEList<Property>(Property.class, this, CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_INSTANCES);
		}
		return exposedInstances;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Property getExposedInstances(String name, Type type) {
		return getExposedInstances(name, type, false, null);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Property getExposedInstances(String name, Type type, boolean ignoreCase, EClass eClass) {
		exposedInstancesLoop: for (Property exposedInstances : getExposedInstances()) {
			if (eClass != null && !eClass.isInstance(exposedInstances))
				continue exposedInstancesLoop;
			if (name != null && !(ignoreCase ? name.equalsIgnoreCase(exposedInstances.getName()) : name.equals(exposedInstances.getName())))
				continue exposedInstancesLoop;
			if (type != null && !type.equals(exposedInstances.getType()))
				continue exposedInstancesLoop;
			return exposedInstances;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Event> getExposedEvents() {
		if (exposedEvents == null) {
			exposedEvents = new EObjectResolvingEList<Event>(Event.class, this, CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_EVENTS);
		}
		return exposedEvents;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__HAZARD:
				if (resolve) return getHazard();
				return basicGetHazard();
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_INSTANCES:
				return getExposedInstances();
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_EVENTS:
				return getExposedEvents();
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
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__HAZARD:
				setHazard((FailureMode)newValue);
				return;
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_INSTANCES:
				getExposedInstances().clear();
				getExposedInstances().addAll((Collection<? extends Property>)newValue);
				return;
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_EVENTS:
				getExposedEvents().clear();
				getExposedEvents().addAll((Collection<? extends Event>)newValue);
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
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__HAZARD:
				setHazard((FailureMode)null);
				return;
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_INSTANCES:
				getExposedInstances().clear();
				return;
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_EVENTS:
				getExposedEvents().clear();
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
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__HAZARD:
				return hazard != null;
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_INSTANCES:
				return exposedInstances != null && !exposedInstances.isEmpty();
			case CHESSViewsPackage.CAFT_REALIZATION_VIEW__EXPOSED_EVENTS:
				return exposedEvents != null && !exposedEvents.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //CAFTRealizationViewImpl
