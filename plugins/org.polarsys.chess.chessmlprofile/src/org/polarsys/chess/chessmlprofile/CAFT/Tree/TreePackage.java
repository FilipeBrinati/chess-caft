/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Tree;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.papyrus.sysml16.blocks.BlocksPackage;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreeFactory
 * @model kind="package"
 * @generated
 */
public interface TreePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "Tree";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://CHESS/CAFT/Tree";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "Tree";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	TreePackage eINSTANCE = org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl.init();

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.EventImpl <em>Event</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.EventImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getEvent()
	 * @generated
	 */
	int EVENT = 0;

	/**
	 * The feature id for the '<em><b>Is CCE</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT__IS_CCE = 0;

	/**
	 * The feature id for the '<em><b>Cc Events</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT__CC_EVENTS = 1;

	/**
	 * The number of structural features of the '<em>Event</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Event</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.DependabilityThreatImpl <em>Dependability Threat</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.DependabilityThreatImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getDependabilityThreat()
	 * @generated
	 */
	int DEPENDABILITY_THREAT = 1;

	/**
	 * The feature id for the '<em><b>Is CCE</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDABILITY_THREAT__IS_CCE = EVENT__IS_CCE;

	/**
	 * The feature id for the '<em><b>Cc Events</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDABILITY_THREAT__CC_EVENTS = EVENT__CC_EVENTS;

	/**
	 * The number of structural features of the '<em>Dependability Threat</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDABILITY_THREAT_FEATURE_COUNT = EVENT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Dependability Threat</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDABILITY_THREAT_OPERATION_COUNT = EVENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.CauseImpl <em>Cause</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.CauseImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getCause()
	 * @generated
	 */
	int CAUSE = 2;

	/**
	 * The feature id for the '<em><b>Base Class</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAUSE__BASE_CLASS = 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAUSE__TYPE = 1;

	/**
	 * The feature id for the '<em><b>Event</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAUSE__EVENT = 2;

	/**
	 * The number of structural features of the '<em>Cause</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAUSE_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Cause</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAUSE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.GateImpl <em>Gate</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.GateImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getGate()
	 * @generated
	 */
	int GATE = 3;

	/**
	 * The feature id for the '<em><b>Base Class</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATE__BASE_CLASS = CAUSE__BASE_CLASS;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATE__TYPE = CAUSE__TYPE;

	/**
	 * The feature id for the '<em><b>Event</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATE__EVENT = CAUSE__EVENT;

	/**
	 * The feature id for the '<em><b>Gate Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATE__GATE_TYPE = CAUSE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>K</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATE__K = CAUSE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Causes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATE__CAUSES = CAUSE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Gate</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATE_FEATURE_COUNT = CAUSE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Gate</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATE_OPERATION_COUNT = CAUSE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.ProbDistributionImpl <em>Prob Distribution</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.ProbDistributionImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getProbDistribution()
	 * @generated
	 */
	int PROB_DISTRIBUTION = 4;

	/**
	 * The feature id for the '<em><b>Base Property</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROB_DISTRIBUTION__BASE_PROPERTY = BlocksPackage.DISTRIBUTED_PROPERTY__BASE_PROPERTY;

	/**
	 * The feature id for the '<em><b>Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROB_DISTRIBUTION__KIND = BlocksPackage.DISTRIBUTED_PROPERTY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Parameters</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROB_DISTRIBUTION__PARAMETERS = BlocksPackage.DISTRIBUTED_PROPERTY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Prob Distribution</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROB_DISTRIBUTION_FEATURE_COUNT = BlocksPackage.DISTRIBUTED_PROPERTY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Prob Distribution</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROB_DISTRIBUTION_OPERATION_COUNT = BlocksPackage.DISTRIBUTED_PROPERTY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.CauseType <em>Cause Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.CauseType
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getCauseType()
	 * @generated
	 */
	int CAUSE_TYPE = 5;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType <em>Gate Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getGateType()
	 * @generated
	 */
	int GATE_TYPE = 6;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureOrigin <em>Failure Origin</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureOrigin
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getFailureOrigin()
	 * @generated
	 */
	int FAILURE_ORIGIN = 7;


	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureCause <em>Failure Cause</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureCause
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getFailureCause()
	 * @generated
	 */
	int FAILURE_CAUSE = 8;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureClass <em>Failure Class</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureClass
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getFailureClass()
	 * @generated
	 */
	int FAILURE_CLASS = 9;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FaultType <em>Fault Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FaultType
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getFaultType()
	 * @generated
	 */
	int FAULT_TYPE = 10;


	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Event <em>Event</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Event</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Event
	 * @generated
	 */
	EClass getEvent();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Event#isCCE <em>Is CCE</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Is CCE</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Event#isCCE()
	 * @see #getEvent()
	 * @generated
	 */
	EAttribute getEvent_IsCCE();

	/**
	 * Returns the meta object for the reference list '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Event#getCcEvents <em>Cc Events</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Cc Events</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Event#getCcEvents()
	 * @see #getEvent()
	 * @generated
	 */
	EReference getEvent_CcEvents();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.DependabilityThreat <em>Dependability Threat</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Dependability Threat</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.DependabilityThreat
	 * @generated
	 */
	EClass getDependabilityThreat();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause <em>Cause</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cause</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause
	 * @generated
	 */
	EClass getCause();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause#getBase_Class <em>Base Class</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Base Class</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause#getBase_Class()
	 * @see #getCause()
	 * @generated
	 */
	EReference getCause_Base_Class();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause#getType()
	 * @see #getCause()
	 * @generated
	 */
	EAttribute getCause_Type();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause#getEvent <em>Event</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Event</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause#getEvent()
	 * @see #getCause()
	 * @generated
	 */
	EReference getCause_Event();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate <em>Gate</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Gate</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate
	 * @generated
	 */
	EClass getGate();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getGateType <em>Gate Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Gate Type</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getGateType()
	 * @see #getGate()
	 * @generated
	 */
	EAttribute getGate_GateType();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getK <em>K</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>K</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getK()
	 * @see #getGate()
	 * @generated
	 */
	EAttribute getGate_K();

	/**
	 * Returns the meta object for the reference list '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getCauses <em>Causes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Causes</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getCauses()
	 * @see #getGate()
	 * @generated
	 */
	EReference getGate_Causes();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution <em>Prob Distribution</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Prob Distribution</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution
	 * @generated
	 */
	EClass getProbDistribution();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution#getKind <em>Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Kind</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution#getKind()
	 * @see #getProbDistribution()
	 * @generated
	 */
	EAttribute getProbDistribution_Kind();

	/**
	 * Returns the meta object for the attribute list '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution#getParameters <em>Parameters</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Parameters</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution#getParameters()
	 * @see #getProbDistribution()
	 * @generated
	 */
	EAttribute getProbDistribution_Parameters();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.CauseType <em>Cause Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Cause Type</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.CauseType
	 * @generated
	 */
	EEnum getCauseType();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType <em>Gate Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Gate Type</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType
	 * @generated
	 */
	EEnum getGateType();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureOrigin <em>Failure Origin</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Failure Origin</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureOrigin
	 * @generated
	 */
	EEnum getFailureOrigin();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureCause <em>Failure Cause</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Failure Cause</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureCause
	 * @generated
	 */
	EEnum getFailureCause();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureClass <em>Failure Class</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Failure Class</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureClass
	 * @generated
	 */
	EEnum getFailureClass();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FaultType <em>Fault Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Fault Type</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FaultType
	 * @generated
	 */
	EEnum getFaultType();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	TreeFactory getTreeFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.EventImpl <em>Event</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.EventImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getEvent()
		 * @generated
		 */
		EClass EVENT = eINSTANCE.getEvent();

		/**
		 * The meta object literal for the '<em><b>Is CCE</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENT__IS_CCE = eINSTANCE.getEvent_IsCCE();

		/**
		 * The meta object literal for the '<em><b>Cc Events</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT__CC_EVENTS = eINSTANCE.getEvent_CcEvents();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.DependabilityThreatImpl <em>Dependability Threat</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.DependabilityThreatImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getDependabilityThreat()
		 * @generated
		 */
		EClass DEPENDABILITY_THREAT = eINSTANCE.getDependabilityThreat();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.CauseImpl <em>Cause</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.CauseImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getCause()
		 * @generated
		 */
		EClass CAUSE = eINSTANCE.getCause();

		/**
		 * The meta object literal for the '<em><b>Base Class</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAUSE__BASE_CLASS = eINSTANCE.getCause_Base_Class();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CAUSE__TYPE = eINSTANCE.getCause_Type();

		/**
		 * The meta object literal for the '<em><b>Event</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAUSE__EVENT = eINSTANCE.getCause_Event();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.GateImpl <em>Gate</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.GateImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getGate()
		 * @generated
		 */
		EClass GATE = eINSTANCE.getGate();

		/**
		 * The meta object literal for the '<em><b>Gate Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GATE__GATE_TYPE = eINSTANCE.getGate_GateType();

		/**
		 * The meta object literal for the '<em><b>K</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GATE__K = eINSTANCE.getGate_K();

		/**
		 * The meta object literal for the '<em><b>Causes</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GATE__CAUSES = eINSTANCE.getGate_Causes();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.ProbDistributionImpl <em>Prob Distribution</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.ProbDistributionImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getProbDistribution()
		 * @generated
		 */
		EClass PROB_DISTRIBUTION = eINSTANCE.getProbDistribution();

		/**
		 * The meta object literal for the '<em><b>Kind</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PROB_DISTRIBUTION__KIND = eINSTANCE.getProbDistribution_Kind();

		/**
		 * The meta object literal for the '<em><b>Parameters</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PROB_DISTRIBUTION__PARAMETERS = eINSTANCE.getProbDistribution_Parameters();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.CauseType <em>Cause Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.CauseType
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getCauseType()
		 * @generated
		 */
		EEnum CAUSE_TYPE = eINSTANCE.getCauseType();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType <em>Gate Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getGateType()
		 * @generated
		 */
		EEnum GATE_TYPE = eINSTANCE.getGateType();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureOrigin <em>Failure Origin</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureOrigin
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getFailureOrigin()
		 * @generated
		 */
		EEnum FAILURE_ORIGIN = eINSTANCE.getFailureOrigin();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureCause <em>Failure Cause</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureCause
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getFailureCause()
		 * @generated
		 */
		EEnum FAILURE_CAUSE = eINSTANCE.getFailureCause();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureClass <em>Failure Class</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FailureClass
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getFailureClass()
		 * @generated
		 */
		EEnum FAILURE_CLASS = eINSTANCE.getFailureClass();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.FaultType <em>Fault Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.FaultType
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.impl.TreePackageImpl#getFaultType()
		 * @generated
		 */
		EEnum FAULT_TYPE = eINSTANCE.getFaultType();

	}

} //TreePackage
