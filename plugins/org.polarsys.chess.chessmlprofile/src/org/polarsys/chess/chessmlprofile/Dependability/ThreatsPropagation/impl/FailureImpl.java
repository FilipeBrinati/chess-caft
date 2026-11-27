/**
 */
package org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EDataTypeUniqueEList;
import org.eclipse.uml2.uml.Transition;

import org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureCause;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureClass;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureOrigin;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.DependabilityThreatImpl;
import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.Failure;
import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Failure</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getBase_Transition <em>Base Transition</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getMode <em>Mode</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getDelay <em>Delay</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getWeight <em>Weight</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getFailureCause <em>Failure Cause</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getFailureClass <em>Failure Class</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getFailureRate <em>Failure Rate</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getDiagnosticCoverage <em>Diagnostic Coverage</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getMttf <em>Mttf</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getMttr <em>Mttr</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getMtbf <em>Mtbf</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getOrigin <em>Origin</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getFailureDistribution <em>Failure Distribution</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.FailureImpl#getRepairDistribution <em>Repair Distribution</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FailureImpl extends DependabilityThreatImpl implements Failure {
	/**
	 * The cached value of the '{@link #getBase_Transition() <em>Base Transition</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBase_Transition()
	 * @generated
	 * @ordered
	 */
	protected Transition base_Transition;

	/**
	 * The cached value of the '{@link #getMode() <em>Mode</em>}' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMode()
	 * @generated
	 * @ordered
	 */
	protected EList<String> mode;

	/**
	 * The default value of the '{@link #getDelay() <em>Delay</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDelay()
	 * @generated
	 * @ordered
	 */
	protected static final double DELAY_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getDelay() <em>Delay</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDelay()
	 * @generated
	 * @ordered
	 */
	protected double delay = DELAY_EDEFAULT;

	/**
	 * The default value of the '{@link #getWeight() <em>Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWeight()
	 * @generated
	 * @ordered
	 */
	protected static final double WEIGHT_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getWeight() <em>Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWeight()
	 * @generated
	 * @ordered
	 */
	protected double weight = WEIGHT_EDEFAULT;

	/**
	 * The default value of the '{@link #getFailureCause() <em>Failure Cause</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFailureCause()
	 * @generated
	 * @ordered
	 */
	protected static final FailureCause FAILURE_CAUSE_EDEFAULT = FailureCause.HARDWARE;

	/**
	 * The cached value of the '{@link #getFailureCause() <em>Failure Cause</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFailureCause()
	 * @generated
	 * @ordered
	 */
	protected FailureCause failureCause = FAILURE_CAUSE_EDEFAULT;

	/**
	 * The default value of the '{@link #getFailureClass() <em>Failure Class</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFailureClass()
	 * @generated
	 * @ordered
	 */
	protected static final FailureClass FAILURE_CLASS_EDEFAULT = FailureClass.OMISSION;

	/**
	 * The cached value of the '{@link #getFailureClass() <em>Failure Class</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFailureClass()
	 * @generated
	 * @ordered
	 */
	protected FailureClass failureClass = FAILURE_CLASS_EDEFAULT;

	/**
	 * The default value of the '{@link #getFailureRate() <em>Failure Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFailureRate()
	 * @generated
	 * @ordered
	 */
	protected static final double FAILURE_RATE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getFailureRate() <em>Failure Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFailureRate()
	 * @generated
	 * @ordered
	 */
	protected double failureRate = FAILURE_RATE_EDEFAULT;

	/**
	 * The default value of the '{@link #getDiagnosticCoverage() <em>Diagnostic Coverage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDiagnosticCoverage()
	 * @generated
	 * @ordered
	 */
	protected static final double DIAGNOSTIC_COVERAGE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getDiagnosticCoverage() <em>Diagnostic Coverage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDiagnosticCoverage()
	 * @generated
	 * @ordered
	 */
	protected double diagnosticCoverage = DIAGNOSTIC_COVERAGE_EDEFAULT;

	/**
	 * The default value of the '{@link #getMttf() <em>Mttf</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMttf()
	 * @generated
	 * @ordered
	 */
	protected static final double MTTF_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMttf() <em>Mttf</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMttf()
	 * @generated
	 * @ordered
	 */
	protected double mttf = MTTF_EDEFAULT;

	/**
	 * The default value of the '{@link #getMttr() <em>Mttr</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMttr()
	 * @generated
	 * @ordered
	 */
	protected static final double MTTR_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMttr() <em>Mttr</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMttr()
	 * @generated
	 * @ordered
	 */
	protected double mttr = MTTR_EDEFAULT;

	/**
	 * The default value of the '{@link #getMtbf() <em>Mtbf</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMtbf()
	 * @generated
	 * @ordered
	 */
	protected static final double MTBF_EDEFAULT = 0.0;

	/**
	 * The default value of the '{@link #getOrigin() <em>Origin</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrigin()
	 * @generated
	 * @ordered
	 */
	protected static final FailureOrigin ORIGIN_EDEFAULT = FailureOrigin.INPUT;

	/**
	 * The cached value of the '{@link #getOrigin() <em>Origin</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrigin()
	 * @generated
	 * @ordered
	 */
	protected FailureOrigin origin = ORIGIN_EDEFAULT;

	/**
	 * The cached value of the '{@link #getFailureDistribution() <em>Failure Distribution</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFailureDistribution()
	 * @generated
	 * @ordered
	 */
	protected ProbDistribution failureDistribution;

	/**
	 * The cached value of the '{@link #getRepairDistribution() <em>Repair Distribution</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRepairDistribution()
	 * @generated
	 * @ordered
	 */
	protected ProbDistribution repairDistribution;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected FailureImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ThreatsPropagationPackage.Literals.FAILURE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Transition getBase_Transition() {
		if (base_Transition != null && base_Transition.eIsProxy()) {
			InternalEObject oldBase_Transition = (InternalEObject)base_Transition;
			base_Transition = (Transition)eResolveProxy(oldBase_Transition);
			if (base_Transition != oldBase_Transition) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ThreatsPropagationPackage.FAILURE__BASE_TRANSITION, oldBase_Transition, base_Transition));
			}
		}
		return base_Transition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Transition basicGetBase_Transition() {
		return base_Transition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBase_Transition(Transition newBase_Transition) {
		Transition oldBase_Transition = base_Transition;
		base_Transition = newBase_Transition;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__BASE_TRANSITION, oldBase_Transition, base_Transition));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<String> getMode() {
		if (mode == null) {
			mode = new EDataTypeUniqueEList<String>(String.class, this, ThreatsPropagationPackage.FAILURE__MODE);
		}
		return mode;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getDelay() {
		return delay;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDelay(double newDelay) {
		double oldDelay = delay;
		delay = newDelay;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__DELAY, oldDelay, delay));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getWeight() {
		return weight;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setWeight(double newWeight) {
		double oldWeight = weight;
		weight = newWeight;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__WEIGHT, oldWeight, weight));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FailureCause getFailureCause() {
		return failureCause;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFailureCause(FailureCause newFailureCause) {
		FailureCause oldFailureCause = failureCause;
		failureCause = newFailureCause == null ? FAILURE_CAUSE_EDEFAULT : newFailureCause;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__FAILURE_CAUSE, oldFailureCause, failureCause));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FailureClass getFailureClass() {
		return failureClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFailureClass(FailureClass newFailureClass) {
		FailureClass oldFailureClass = failureClass;
		failureClass = newFailureClass == null ? FAILURE_CLASS_EDEFAULT : newFailureClass;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__FAILURE_CLASS, oldFailureClass, failureClass));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getFailureRate() {
		return failureRate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFailureRate(double newFailureRate) {
		double oldFailureRate = failureRate;
		failureRate = newFailureRate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__FAILURE_RATE, oldFailureRate, failureRate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getDiagnosticCoverage() {
		return diagnosticCoverage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDiagnosticCoverage(double newDiagnosticCoverage) {
		double oldDiagnosticCoverage = diagnosticCoverage;
		diagnosticCoverage = newDiagnosticCoverage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__DIAGNOSTIC_COVERAGE, oldDiagnosticCoverage, diagnosticCoverage));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMttf() {
		return mttf;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMttf(double newMttf) {
		double oldMttf = mttf;
		mttf = newMttf;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__MTTF, oldMttf, mttf));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMttr() {
		return mttr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMttr(double newMttr) {
		double oldMttr = mttr;
		mttr = newMttr;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__MTTR, oldMttr, mttr));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public double getMtbf() {
		// TODO: implement this method to return the 'Mtbf' attribute
		// Ensure that you remove @generated or mark it @generated NOT
		throw new UnsupportedOperationException();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FailureOrigin getOrigin() {
		return origin;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOrigin(FailureOrigin newOrigin) {
		FailureOrigin oldOrigin = origin;
		origin = newOrigin == null ? ORIGIN_EDEFAULT : newOrigin;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__ORIGIN, oldOrigin, origin));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ProbDistribution getFailureDistribution() {
		if (failureDistribution != null && failureDistribution.eIsProxy()) {
			InternalEObject oldFailureDistribution = (InternalEObject)failureDistribution;
			failureDistribution = (ProbDistribution)eResolveProxy(oldFailureDistribution);
			if (failureDistribution != oldFailureDistribution) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ThreatsPropagationPackage.FAILURE__FAILURE_DISTRIBUTION, oldFailureDistribution, failureDistribution));
			}
		}
		return failureDistribution;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ProbDistribution basicGetFailureDistribution() {
		return failureDistribution;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFailureDistribution(ProbDistribution newFailureDistribution) {
		ProbDistribution oldFailureDistribution = failureDistribution;
		failureDistribution = newFailureDistribution;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__FAILURE_DISTRIBUTION, oldFailureDistribution, failureDistribution));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ProbDistribution getRepairDistribution() {
		if (repairDistribution != null && repairDistribution.eIsProxy()) {
			InternalEObject oldRepairDistribution = (InternalEObject)repairDistribution;
			repairDistribution = (ProbDistribution)eResolveProxy(oldRepairDistribution);
			if (repairDistribution != oldRepairDistribution) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ThreatsPropagationPackage.FAILURE__REPAIR_DISTRIBUTION, oldRepairDistribution, repairDistribution));
			}
		}
		return repairDistribution;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ProbDistribution basicGetRepairDistribution() {
		return repairDistribution;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRepairDistribution(ProbDistribution newRepairDistribution) {
		ProbDistribution oldRepairDistribution = repairDistribution;
		repairDistribution = newRepairDistribution;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.FAILURE__REPAIR_DISTRIBUTION, oldRepairDistribution, repairDistribution));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ThreatsPropagationPackage.FAILURE__BASE_TRANSITION:
				if (resolve) return getBase_Transition();
				return basicGetBase_Transition();
			case ThreatsPropagationPackage.FAILURE__MODE:
				return getMode();
			case ThreatsPropagationPackage.FAILURE__DELAY:
				return getDelay();
			case ThreatsPropagationPackage.FAILURE__WEIGHT:
				return getWeight();
			case ThreatsPropagationPackage.FAILURE__FAILURE_CAUSE:
				return getFailureCause();
			case ThreatsPropagationPackage.FAILURE__FAILURE_CLASS:
				return getFailureClass();
			case ThreatsPropagationPackage.FAILURE__FAILURE_RATE:
				return getFailureRate();
			case ThreatsPropagationPackage.FAILURE__DIAGNOSTIC_COVERAGE:
				return getDiagnosticCoverage();
			case ThreatsPropagationPackage.FAILURE__MTTF:
				return getMttf();
			case ThreatsPropagationPackage.FAILURE__MTTR:
				return getMttr();
			case ThreatsPropagationPackage.FAILURE__MTBF:
				return getMtbf();
			case ThreatsPropagationPackage.FAILURE__ORIGIN:
				return getOrigin();
			case ThreatsPropagationPackage.FAILURE__FAILURE_DISTRIBUTION:
				if (resolve) return getFailureDistribution();
				return basicGetFailureDistribution();
			case ThreatsPropagationPackage.FAILURE__REPAIR_DISTRIBUTION:
				if (resolve) return getRepairDistribution();
				return basicGetRepairDistribution();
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
			case ThreatsPropagationPackage.FAILURE__BASE_TRANSITION:
				setBase_Transition((Transition)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__MODE:
				getMode().clear();
				getMode().addAll((Collection<? extends String>)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__DELAY:
				setDelay((Double)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__WEIGHT:
				setWeight((Double)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__FAILURE_CAUSE:
				setFailureCause((FailureCause)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__FAILURE_CLASS:
				setFailureClass((FailureClass)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__FAILURE_RATE:
				setFailureRate((Double)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__DIAGNOSTIC_COVERAGE:
				setDiagnosticCoverage((Double)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__MTTF:
				setMttf((Double)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__MTTR:
				setMttr((Double)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__ORIGIN:
				setOrigin((FailureOrigin)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__FAILURE_DISTRIBUTION:
				setFailureDistribution((ProbDistribution)newValue);
				return;
			case ThreatsPropagationPackage.FAILURE__REPAIR_DISTRIBUTION:
				setRepairDistribution((ProbDistribution)newValue);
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
			case ThreatsPropagationPackage.FAILURE__BASE_TRANSITION:
				setBase_Transition((Transition)null);
				return;
			case ThreatsPropagationPackage.FAILURE__MODE:
				getMode().clear();
				return;
			case ThreatsPropagationPackage.FAILURE__DELAY:
				setDelay(DELAY_EDEFAULT);
				return;
			case ThreatsPropagationPackage.FAILURE__WEIGHT:
				setWeight(WEIGHT_EDEFAULT);
				return;
			case ThreatsPropagationPackage.FAILURE__FAILURE_CAUSE:
				setFailureCause(FAILURE_CAUSE_EDEFAULT);
				return;
			case ThreatsPropagationPackage.FAILURE__FAILURE_CLASS:
				setFailureClass(FAILURE_CLASS_EDEFAULT);
				return;
			case ThreatsPropagationPackage.FAILURE__FAILURE_RATE:
				setFailureRate(FAILURE_RATE_EDEFAULT);
				return;
			case ThreatsPropagationPackage.FAILURE__DIAGNOSTIC_COVERAGE:
				setDiagnosticCoverage(DIAGNOSTIC_COVERAGE_EDEFAULT);
				return;
			case ThreatsPropagationPackage.FAILURE__MTTF:
				setMttf(MTTF_EDEFAULT);
				return;
			case ThreatsPropagationPackage.FAILURE__MTTR:
				setMttr(MTTR_EDEFAULT);
				return;
			case ThreatsPropagationPackage.FAILURE__ORIGIN:
				setOrigin(ORIGIN_EDEFAULT);
				return;
			case ThreatsPropagationPackage.FAILURE__FAILURE_DISTRIBUTION:
				setFailureDistribution((ProbDistribution)null);
				return;
			case ThreatsPropagationPackage.FAILURE__REPAIR_DISTRIBUTION:
				setRepairDistribution((ProbDistribution)null);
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
			case ThreatsPropagationPackage.FAILURE__BASE_TRANSITION:
				return base_Transition != null;
			case ThreatsPropagationPackage.FAILURE__MODE:
				return mode != null && !mode.isEmpty();
			case ThreatsPropagationPackage.FAILURE__DELAY:
				return delay != DELAY_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__WEIGHT:
				return weight != WEIGHT_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__FAILURE_CAUSE:
				return failureCause != FAILURE_CAUSE_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__FAILURE_CLASS:
				return failureClass != FAILURE_CLASS_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__FAILURE_RATE:
				return failureRate != FAILURE_RATE_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__DIAGNOSTIC_COVERAGE:
				return diagnosticCoverage != DIAGNOSTIC_COVERAGE_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__MTTF:
				return mttf != MTTF_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__MTTR:
				return mttr != MTTR_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__MTBF:
				return getMtbf() != MTBF_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__ORIGIN:
				return origin != ORIGIN_EDEFAULT;
			case ThreatsPropagationPackage.FAILURE__FAILURE_DISTRIBUTION:
				return failureDistribution != null;
			case ThreatsPropagationPackage.FAILURE__REPAIR_DISTRIBUTION:
				return repairDistribution != null;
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
		result.append(" (mode: ");
		result.append(mode);
		result.append(", delay: ");
		result.append(delay);
		result.append(", weight: ");
		result.append(weight);
		result.append(", failureCause: ");
		result.append(failureCause);
		result.append(", failureClass: ");
		result.append(failureClass);
		result.append(", failureRate: ");
		result.append(failureRate);
		result.append(", diagnosticCoverage: ");
		result.append(diagnosticCoverage);
		result.append(", mttf: ");
		result.append(mttf);
		result.append(", mttr: ");
		result.append(mttr);
		result.append(", origin: ");
		result.append(origin);
		result.append(')');
		return result.toString();
	}

} //FailureImpl
