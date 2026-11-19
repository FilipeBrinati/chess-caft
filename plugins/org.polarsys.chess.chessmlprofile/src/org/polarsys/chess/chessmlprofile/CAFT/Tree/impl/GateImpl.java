/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Tree.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

import org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Gate</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.GateImpl#getGateType <em>Gate Type</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.GateImpl#getK <em>K</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.GateImpl#getCauses <em>Causes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class GateImpl extends CauseImpl implements Gate {
	/**
	 * The default value of the '{@link #getGateType() <em>Gate Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGateType()
	 * @generated
	 * @ordered
	 */
	protected static final GateType GATE_TYPE_EDEFAULT = GateType.AND;

	/**
	 * The cached value of the '{@link #getGateType() <em>Gate Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGateType()
	 * @generated
	 * @ordered
	 */
	protected GateType gateType = GATE_TYPE_EDEFAULT;

	/**
	 * The default value of the '{@link #getK() <em>K</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getK()
	 * @generated
	 * @ordered
	 */
	protected static final int K_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getK() <em>K</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getK()
	 * @generated
	 * @ordered
	 */
	protected int k = K_EDEFAULT;

	/**
	 * The cached value of the '{@link #getCauses() <em>Causes</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCauses()
	 * @generated
	 * @ordered
	 */
	protected EList<Cause> causes;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected GateImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TreePackage.Literals.GATE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GateType getGateType() {
		return gateType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setGateType(GateType newGateType) {
		GateType oldGateType = gateType;
		gateType = newGateType == null ? GATE_TYPE_EDEFAULT : newGateType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TreePackage.GATE__GATE_TYPE, oldGateType, gateType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getK() {
		return k;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setK(int newK) {
		int oldK = k;
		k = newK;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TreePackage.GATE__K, oldK, k));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Cause> getCauses() {
		if (causes == null) {
			causes = new EObjectResolvingEList<Cause>(Cause.class, this, TreePackage.GATE__CAUSES);
		}
		return causes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TreePackage.GATE__GATE_TYPE:
				return getGateType();
			case TreePackage.GATE__K:
				return getK();
			case TreePackage.GATE__CAUSES:
				return getCauses();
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
			case TreePackage.GATE__GATE_TYPE:
				setGateType((GateType)newValue);
				return;
			case TreePackage.GATE__K:
				setK((Integer)newValue);
				return;
			case TreePackage.GATE__CAUSES:
				getCauses().clear();
				getCauses().addAll((Collection<? extends Cause>)newValue);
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
			case TreePackage.GATE__GATE_TYPE:
				setGateType(GATE_TYPE_EDEFAULT);
				return;
			case TreePackage.GATE__K:
				setK(K_EDEFAULT);
				return;
			case TreePackage.GATE__CAUSES:
				getCauses().clear();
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
			case TreePackage.GATE__GATE_TYPE:
				return gateType != GATE_TYPE_EDEFAULT;
			case TreePackage.GATE__K:
				return k != K_EDEFAULT;
			case TreePackage.GATE__CAUSES:
				return causes != null && !causes.isEmpty();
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
		result.append(" (gateType: ");
		result.append(gateType);
		result.append(", k: ");
		result.append(k);
		result.append(')');
		return result.toString();
	}

} //GateImpl
