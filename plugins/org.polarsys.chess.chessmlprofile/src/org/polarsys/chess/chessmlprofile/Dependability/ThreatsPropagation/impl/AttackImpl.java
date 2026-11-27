/**
 */
package org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import org.eclipse.uml2.uml.Message;
import org.polarsys.chess.chessmlprofile.CAFT.Security.CWEAbstraction;
import org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityMethod;
import org.polarsys.chess.chessmlprofile.CAFT.Security.FeasibilityRating;
import org.polarsys.chess.chessmlprofile.CAFT.Security.Weakness;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.DependabilityThreat;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.Event;
import org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage;
import org.polarsys.chess.chessmlprofile.Dependability.DependableComponent.AttackType;
import org.polarsys.chess.chessmlprofile.Dependability.DependableComponent.ThreatType;

import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.Attack;
import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.AttackScenario;
import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.ThreatsPropagationPackage;
import org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.Vulnerability;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Attack</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#isCCE <em>Is CCE</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getCcEvents <em>Cc Events</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getKind <em>Kind</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getSeverity <em>Severity</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getLikelyhood <em>Likelyhood</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getVulnerability <em>Vulnerability</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getThread <em>Thread</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getBase_Message <em>Base Message</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getCapecId <em>Capec Id</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getAttackSteps <em>Attack Steps</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getRelatedVulnerabilities <em>Related Vulnerabilities</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getRealizes <em>Realizes</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getRelatedWeaknesses <em>Related Weaknesses</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getFeasibilityMethod <em>Feasibility Method</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getFeasibilityRating <em>Feasibility Rating</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.Dependability.ThreatsPropagation.impl.AttackImpl#getAbstraction <em>Abstraction</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AttackImpl extends InternalPropagationImpl implements Attack {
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
	 * The default value of the '{@link #getKind() <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKind()
	 * @generated
	 * @ordered
	 */
	protected static final AttackType KIND_EDEFAULT = AttackType.MASQUERADE_ATTACK;

	/**
	 * The cached value of the '{@link #getKind() <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKind()
	 * @generated
	 * @ordered
	 */
	protected AttackType kind = KIND_EDEFAULT;

	/**
	 * The default value of the '{@link #getSeverity() <em>Severity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeverity()
	 * @generated
	 * @ordered
	 */
	protected static final String SEVERITY_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getSeverity() <em>Severity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeverity()
	 * @generated
	 * @ordered
	 */
	protected String severity = SEVERITY_EDEFAULT;

	/**
	 * The default value of the '{@link #getLikelyhood() <em>Likelyhood</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLikelyhood()
	 * @generated
	 * @ordered
	 */
	protected static final String LIKELYHOOD_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getLikelyhood() <em>Likelyhood</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLikelyhood()
	 * @generated
	 * @ordered
	 */
	protected String likelyhood = LIKELYHOOD_EDEFAULT;

	/**
	 * The cached value of the '{@link #getVulnerability() <em>Vulnerability</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVulnerability()
	 * @generated
	 * @ordered
	 */
	protected Vulnerability vulnerability;

	/**
	 * The default value of the '{@link #getThread() <em>Thread</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getThread()
	 * @generated
	 * @ordered
	 */
	protected static final ThreatType THREAD_EDEFAULT = ThreatType.UNAUTHORIZED_ACCESS_OF_SERVICE;

	/**
	 * The cached value of the '{@link #getThread() <em>Thread</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getThread()
	 * @generated
	 * @ordered
	 */
	protected ThreatType thread = THREAD_EDEFAULT;

	/**
	 * The cached value of the '{@link #getBase_Message() <em>Base Message</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBase_Message()
	 * @generated
	 * @ordered
	 */
	protected Message base_Message;

	/**
	 * The default value of the '{@link #getCapecId() <em>Capec Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCapecId()
	 * @generated
	 * @ordered
	 */
	protected static final String CAPEC_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCapecId() <em>Capec Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCapecId()
	 * @generated
	 * @ordered
	 */
	protected String capecId = CAPEC_ID_EDEFAULT;

	/**
	 * The cached value of the '{@link #getAttackSteps() <em>Attack Steps</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAttackSteps()
	 * @generated
	 * @ordered
	 */
	protected EList<Attack> attackSteps;

	/**
	 * The cached value of the '{@link #getRelatedVulnerabilities() <em>Related Vulnerabilities</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRelatedVulnerabilities()
	 * @generated
	 * @ordered
	 */
	protected EList<Vulnerability> relatedVulnerabilities;

	/**
	 * The cached value of the '{@link #getRealizes() <em>Realizes</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRealizes()
	 * @generated
	 * @ordered
	 */
	protected EList<AttackScenario> realizes;

	/**
	 * The cached value of the '{@link #getRelatedWeaknesses() <em>Related Weaknesses</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRelatedWeaknesses()
	 * @generated
	 * @ordered
	 */
	protected EList<Weakness> relatedWeaknesses;

	/**
	 * The default value of the '{@link #getFeasibilityMethod() <em>Feasibility Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFeasibilityMethod()
	 * @generated
	 * @ordered
	 */
	protected static final FeasibilityMethod FEASIBILITY_METHOD_EDEFAULT = FeasibilityMethod.ATTACK_POTENTIAL;

	/**
	 * The cached value of the '{@link #getFeasibilityMethod() <em>Feasibility Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFeasibilityMethod()
	 * @generated
	 * @ordered
	 */
	protected FeasibilityMethod feasibilityMethod = FEASIBILITY_METHOD_EDEFAULT;

	/**
	 * The default value of the '{@link #getFeasibilityRating() <em>Feasibility Rating</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFeasibilityRating()
	 * @generated
	 * @ordered
	 */
	protected static final FeasibilityRating FEASIBILITY_RATING_EDEFAULT = FeasibilityRating.VERY_LOW;

	/**
	 * The cached value of the '{@link #getFeasibilityRating() <em>Feasibility Rating</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFeasibilityRating()
	 * @generated
	 * @ordered
	 */
	protected FeasibilityRating feasibilityRating = FEASIBILITY_RATING_EDEFAULT;

	/**
	 * The default value of the '{@link #getAbstraction() <em>Abstraction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAbstraction()
	 * @generated
	 * @ordered
	 */
	protected static final CWEAbstraction ABSTRACTION_EDEFAULT = CWEAbstraction.STANDARD;

	/**
	 * The cached value of the '{@link #getAbstraction() <em>Abstraction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAbstraction()
	 * @generated
	 * @ordered
	 */
	protected CWEAbstraction abstraction = ABSTRACTION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AttackImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ThreatsPropagationPackage.Literals.ATTACK;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__IS_CCE, oldIsCCE, isCCE));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Event> getCcEvents() {
		if (ccEvents == null) {
			ccEvents = new EObjectResolvingEList<Event>(Event.class, this, ThreatsPropagationPackage.ATTACK__CC_EVENTS);
		}
		return ccEvents;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AttackType getKind() {
		return kind;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setKind(AttackType newKind) {
		AttackType oldKind = kind;
		kind = newKind == null ? KIND_EDEFAULT : newKind;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__KIND, oldKind, kind));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getSeverity() {
		return severity;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSeverity(String newSeverity) {
		String oldSeverity = severity;
		severity = newSeverity;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__SEVERITY, oldSeverity, severity));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLikelyhood() {
		return likelyhood;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLikelyhood(String newLikelyhood) {
		String oldLikelyhood = likelyhood;
		likelyhood = newLikelyhood;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__LIKELYHOOD, oldLikelyhood, likelyhood));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Vulnerability getVulnerability() {
		if (vulnerability != null && vulnerability.eIsProxy()) {
			InternalEObject oldVulnerability = (InternalEObject)vulnerability;
			vulnerability = (Vulnerability)eResolveProxy(oldVulnerability);
			if (vulnerability != oldVulnerability) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ThreatsPropagationPackage.ATTACK__VULNERABILITY, oldVulnerability, vulnerability));
			}
		}
		return vulnerability;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Vulnerability basicGetVulnerability() {
		return vulnerability;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVulnerability(Vulnerability newVulnerability) {
		Vulnerability oldVulnerability = vulnerability;
		vulnerability = newVulnerability;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__VULNERABILITY, oldVulnerability, vulnerability));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ThreatType getThread() {
		return thread;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setThread(ThreatType newThread) {
		ThreatType oldThread = thread;
		thread = newThread == null ? THREAD_EDEFAULT : newThread;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__THREAD, oldThread, thread));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Message getBase_Message() {
		if (base_Message != null && base_Message.eIsProxy()) {
			InternalEObject oldBase_Message = (InternalEObject)base_Message;
			base_Message = (Message)eResolveProxy(oldBase_Message);
			if (base_Message != oldBase_Message) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ThreatsPropagationPackage.ATTACK__BASE_MESSAGE, oldBase_Message, base_Message));
			}
		}
		return base_Message;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Message basicGetBase_Message() {
		return base_Message;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBase_Message(Message newBase_Message) {
		Message oldBase_Message = base_Message;
		base_Message = newBase_Message;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__BASE_MESSAGE, oldBase_Message, base_Message));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCapecId() {
		return capecId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCapecId(String newCapecId) {
		String oldCapecId = capecId;
		capecId = newCapecId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__CAPEC_ID, oldCapecId, capecId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Attack> getAttackSteps() {
		if (attackSteps == null) {
			attackSteps = new EObjectResolvingEList<Attack>(Attack.class, this, ThreatsPropagationPackage.ATTACK__ATTACK_STEPS);
		}
		return attackSteps;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Vulnerability> getRelatedVulnerabilities() {
		if (relatedVulnerabilities == null) {
			relatedVulnerabilities = new EObjectResolvingEList<Vulnerability>(Vulnerability.class, this, ThreatsPropagationPackage.ATTACK__RELATED_VULNERABILITIES);
		}
		return relatedVulnerabilities;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<AttackScenario> getRealizes() {
		if (realizes == null) {
			realizes = new EObjectResolvingEList<AttackScenario>(AttackScenario.class, this, ThreatsPropagationPackage.ATTACK__REALIZES);
		}
		return realizes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Weakness> getRelatedWeaknesses() {
		if (relatedWeaknesses == null) {
			relatedWeaknesses = new EObjectResolvingEList<Weakness>(Weakness.class, this, ThreatsPropagationPackage.ATTACK__RELATED_WEAKNESSES);
		}
		return relatedWeaknesses;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FeasibilityMethod getFeasibilityMethod() {
		return feasibilityMethod;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFeasibilityMethod(FeasibilityMethod newFeasibilityMethod) {
		FeasibilityMethod oldFeasibilityMethod = feasibilityMethod;
		feasibilityMethod = newFeasibilityMethod == null ? FEASIBILITY_METHOD_EDEFAULT : newFeasibilityMethod;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__FEASIBILITY_METHOD, oldFeasibilityMethod, feasibilityMethod));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FeasibilityRating getFeasibilityRating() {
		return feasibilityRating;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFeasibilityRating(FeasibilityRating newFeasibilityRating) {
		FeasibilityRating oldFeasibilityRating = feasibilityRating;
		feasibilityRating = newFeasibilityRating == null ? FEASIBILITY_RATING_EDEFAULT : newFeasibilityRating;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__FEASIBILITY_RATING, oldFeasibilityRating, feasibilityRating));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CWEAbstraction getAbstraction() {
		return abstraction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAbstraction(CWEAbstraction newAbstraction) {
		CWEAbstraction oldAbstraction = abstraction;
		abstraction = newAbstraction == null ? ABSTRACTION_EDEFAULT : newAbstraction;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ThreatsPropagationPackage.ATTACK__ABSTRACTION, oldAbstraction, abstraction));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ThreatsPropagationPackage.ATTACK__IS_CCE:
				return isCCE();
			case ThreatsPropagationPackage.ATTACK__CC_EVENTS:
				return getCcEvents();
			case ThreatsPropagationPackage.ATTACK__KIND:
				return getKind();
			case ThreatsPropagationPackage.ATTACK__SEVERITY:
				return getSeverity();
			case ThreatsPropagationPackage.ATTACK__LIKELYHOOD:
				return getLikelyhood();
			case ThreatsPropagationPackage.ATTACK__VULNERABILITY:
				if (resolve) return getVulnerability();
				return basicGetVulnerability();
			case ThreatsPropagationPackage.ATTACK__THREAD:
				return getThread();
			case ThreatsPropagationPackage.ATTACK__BASE_MESSAGE:
				if (resolve) return getBase_Message();
				return basicGetBase_Message();
			case ThreatsPropagationPackage.ATTACK__CAPEC_ID:
				return getCapecId();
			case ThreatsPropagationPackage.ATTACK__ATTACK_STEPS:
				return getAttackSteps();
			case ThreatsPropagationPackage.ATTACK__RELATED_VULNERABILITIES:
				return getRelatedVulnerabilities();
			case ThreatsPropagationPackage.ATTACK__REALIZES:
				return getRealizes();
			case ThreatsPropagationPackage.ATTACK__RELATED_WEAKNESSES:
				return getRelatedWeaknesses();
			case ThreatsPropagationPackage.ATTACK__FEASIBILITY_METHOD:
				return getFeasibilityMethod();
			case ThreatsPropagationPackage.ATTACK__FEASIBILITY_RATING:
				return getFeasibilityRating();
			case ThreatsPropagationPackage.ATTACK__ABSTRACTION:
				return getAbstraction();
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
			case ThreatsPropagationPackage.ATTACK__IS_CCE:
				setIsCCE((Boolean)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__CC_EVENTS:
				getCcEvents().clear();
				getCcEvents().addAll((Collection<? extends Event>)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__KIND:
				setKind((AttackType)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__SEVERITY:
				setSeverity((String)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__LIKELYHOOD:
				setLikelyhood((String)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__VULNERABILITY:
				setVulnerability((Vulnerability)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__THREAD:
				setThread((ThreatType)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__BASE_MESSAGE:
				setBase_Message((Message)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__CAPEC_ID:
				setCapecId((String)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__ATTACK_STEPS:
				getAttackSteps().clear();
				getAttackSteps().addAll((Collection<? extends Attack>)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__RELATED_VULNERABILITIES:
				getRelatedVulnerabilities().clear();
				getRelatedVulnerabilities().addAll((Collection<? extends Vulnerability>)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__REALIZES:
				getRealizes().clear();
				getRealizes().addAll((Collection<? extends AttackScenario>)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__RELATED_WEAKNESSES:
				getRelatedWeaknesses().clear();
				getRelatedWeaknesses().addAll((Collection<? extends Weakness>)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__FEASIBILITY_METHOD:
				setFeasibilityMethod((FeasibilityMethod)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__FEASIBILITY_RATING:
				setFeasibilityRating((FeasibilityRating)newValue);
				return;
			case ThreatsPropagationPackage.ATTACK__ABSTRACTION:
				setAbstraction((CWEAbstraction)newValue);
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
			case ThreatsPropagationPackage.ATTACK__IS_CCE:
				setIsCCE(IS_CCE_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK__CC_EVENTS:
				getCcEvents().clear();
				return;
			case ThreatsPropagationPackage.ATTACK__KIND:
				setKind(KIND_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK__SEVERITY:
				setSeverity(SEVERITY_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK__LIKELYHOOD:
				setLikelyhood(LIKELYHOOD_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK__VULNERABILITY:
				setVulnerability((Vulnerability)null);
				return;
			case ThreatsPropagationPackage.ATTACK__THREAD:
				setThread(THREAD_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK__BASE_MESSAGE:
				setBase_Message((Message)null);
				return;
			case ThreatsPropagationPackage.ATTACK__CAPEC_ID:
				setCapecId(CAPEC_ID_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK__ATTACK_STEPS:
				getAttackSteps().clear();
				return;
			case ThreatsPropagationPackage.ATTACK__RELATED_VULNERABILITIES:
				getRelatedVulnerabilities().clear();
				return;
			case ThreatsPropagationPackage.ATTACK__REALIZES:
				getRealizes().clear();
				return;
			case ThreatsPropagationPackage.ATTACK__RELATED_WEAKNESSES:
				getRelatedWeaknesses().clear();
				return;
			case ThreatsPropagationPackage.ATTACK__FEASIBILITY_METHOD:
				setFeasibilityMethod(FEASIBILITY_METHOD_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK__FEASIBILITY_RATING:
				setFeasibilityRating(FEASIBILITY_RATING_EDEFAULT);
				return;
			case ThreatsPropagationPackage.ATTACK__ABSTRACTION:
				setAbstraction(ABSTRACTION_EDEFAULT);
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
			case ThreatsPropagationPackage.ATTACK__IS_CCE:
				return isCCE != IS_CCE_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK__CC_EVENTS:
				return ccEvents != null && !ccEvents.isEmpty();
			case ThreatsPropagationPackage.ATTACK__KIND:
				return kind != KIND_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK__SEVERITY:
				return SEVERITY_EDEFAULT == null ? severity != null : !SEVERITY_EDEFAULT.equals(severity);
			case ThreatsPropagationPackage.ATTACK__LIKELYHOOD:
				return LIKELYHOOD_EDEFAULT == null ? likelyhood != null : !LIKELYHOOD_EDEFAULT.equals(likelyhood);
			case ThreatsPropagationPackage.ATTACK__VULNERABILITY:
				return vulnerability != null;
			case ThreatsPropagationPackage.ATTACK__THREAD:
				return thread != THREAD_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK__BASE_MESSAGE:
				return base_Message != null;
			case ThreatsPropagationPackage.ATTACK__CAPEC_ID:
				return CAPEC_ID_EDEFAULT == null ? capecId != null : !CAPEC_ID_EDEFAULT.equals(capecId);
			case ThreatsPropagationPackage.ATTACK__ATTACK_STEPS:
				return attackSteps != null && !attackSteps.isEmpty();
			case ThreatsPropagationPackage.ATTACK__RELATED_VULNERABILITIES:
				return relatedVulnerabilities != null && !relatedVulnerabilities.isEmpty();
			case ThreatsPropagationPackage.ATTACK__REALIZES:
				return realizes != null && !realizes.isEmpty();
			case ThreatsPropagationPackage.ATTACK__RELATED_WEAKNESSES:
				return relatedWeaknesses != null && !relatedWeaknesses.isEmpty();
			case ThreatsPropagationPackage.ATTACK__FEASIBILITY_METHOD:
				return feasibilityMethod != FEASIBILITY_METHOD_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK__FEASIBILITY_RATING:
				return feasibilityRating != FEASIBILITY_RATING_EDEFAULT;
			case ThreatsPropagationPackage.ATTACK__ABSTRACTION:
				return abstraction != ABSTRACTION_EDEFAULT;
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
				case ThreatsPropagationPackage.ATTACK__IS_CCE: return TreePackage.EVENT__IS_CCE;
				case ThreatsPropagationPackage.ATTACK__CC_EVENTS: return TreePackage.EVENT__CC_EVENTS;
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
				case TreePackage.EVENT__IS_CCE: return ThreatsPropagationPackage.ATTACK__IS_CCE;
				case TreePackage.EVENT__CC_EVENTS: return ThreatsPropagationPackage.ATTACK__CC_EVENTS;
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
		result.append(", kind: ");
		result.append(kind);
		result.append(", severity: ");
		result.append(severity);
		result.append(", likelyhood: ");
		result.append(likelyhood);
		result.append(", thread: ");
		result.append(thread);
		result.append(", capecId: ");
		result.append(capecId);
		result.append(", feasibilityMethod: ");
		result.append(feasibilityMethod);
		result.append(", feasibilityRating: ");
		result.append(feasibilityRating);
		result.append(", abstraction: ");
		result.append(abstraction);
		result.append(')');
		return result.toString();
	}

} //AttackImpl
