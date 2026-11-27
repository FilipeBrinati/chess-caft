/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Components;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.papyrus.MARTE.MARTE_DesignModel.GCM.GCMPackage;

import org.polarsys.chess.chessmlprofile.ComponentModel.ComponentModelPackage;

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
 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsFactory
 * @model kind="package"
 * @generated
 */
public interface ComponentsPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "Components";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://CHESS/CAFT/Components";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "Components";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ComponentsPackage eINSTANCE = org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ComponentsPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTComponentImpl <em>CAFT Component</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTComponentImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ComponentsPackageImpl#getCAFTComponent()
	 * @generated
	 */
	int CAFT_COMPONENT = 0;

	/**
	 * The feature id for the '<em><b>Base Component</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT__BASE_COMPONENT = ComponentModelPackage.COMPONENT_IMPLEMENTATION__BASE_COMPONENT;

	/**
	 * The feature id for the '<em><b>Language</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT__LANGUAGE = ComponentModelPackage.COMPONENT_IMPLEMENTATION__LANGUAGE;

	/**
	 * The feature id for the '<em><b>OS</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT__OS = ComponentModelPackage.COMPONENT_IMPLEMENTATION__OS;

	/**
	 * The feature id for the '<em><b>Source Code Location</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT__SOURCE_CODE_LOCATION = ComponentModelPackage.COMPONENT_IMPLEMENTATION__SOURCE_CODE_LOCATION;

	/**
	 * The feature id for the '<em><b>Hazard</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT__HAZARD = ComponentModelPackage.COMPONENT_IMPLEMENTATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Required Safety Level</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL = ComponentModelPackage.COMPONENT_IMPLEMENTATION_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Required Security Level</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL = ComponentModelPackage.COMPONENT_IMPLEMENTATION_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Realization Views</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT__REALIZATION_VIEWS = ComponentModelPackage.COMPONENT_IMPLEMENTATION_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Preferred RV</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT__PREFERRED_RV = ComponentModelPackage.COMPONENT_IMPLEMENTATION_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>CAFT Component</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT_FEATURE_COUNT = ComponentModelPackage.COMPONENT_IMPLEMENTATION_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>CAFT Component</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_COMPONENT_OPERATION_COUNT = ComponentModelPackage.COMPONENT_IMPLEMENTATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTPortImpl <em>CAFT Port</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTPortImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ComponentsPackageImpl#getCAFTPort()
	 * @generated
	 */
	int CAFT_PORT = 1;

	/**
	 * The feature id for the '<em><b>Is Atomic</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_PORT__IS_ATOMIC = GCMPackage.FLOW_PORT__IS_ATOMIC;

	/**
	 * The feature id for the '<em><b>Direction</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_PORT__DIRECTION = GCMPackage.FLOW_PORT__DIRECTION;

	/**
	 * The feature id for the '<em><b>Base Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_PORT__BASE_PORT = GCMPackage.FLOW_PORT__BASE_PORT;

	/**
	 * The feature id for the '<em><b>Is CCE</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_PORT__IS_CCE = GCMPackage.FLOW_PORT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Cc Events</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_PORT__CC_EVENTS = GCMPackage.FLOW_PORT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Mapped Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_PORT__MAPPED_PORT = GCMPackage.FLOW_PORT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Is Boundary</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_PORT__IS_BOUNDARY = GCMPackage.FLOW_PORT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>CAFT Port</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAFT_PORT_FEATURE_COUNT = GCMPackage.FLOW_PORT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>CAFT Port</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 * @ordered
	 */
	int CAFT_PORT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ItemImpl <em>Item</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ItemImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ComponentsPackageImpl#getItem()
	 * @generated
	 */
	int ITEM = 2;

	/**
	 * The feature id for the '<em><b>Base Component</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM__BASE_COMPONENT = 0;

	/**
	 * The feature id for the '<em><b>Components</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM__COMPONENTS = 1;

	/**
	 * The feature id for the '<em><b>Assets</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM__ASSETS = 2;

	/**
	 * The number of structural features of the '<em>Item</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Item</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM_OPERATION_COUNT = 0;


	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent <em>CAFT Component</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>CAFT Component</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent
	 * @generated
	 */
	EClass getCAFTComponent();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getHazard <em>Hazard</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Hazard</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getHazard()
	 * @see #getCAFTComponent()
	 * @generated
	 */
	EReference getCAFTComponent_Hazard();

	/**
	 * Returns the meta object for the containment reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRequiredSafetyLevel <em>Required Safety Level</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Required Safety Level</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRequiredSafetyLevel()
	 * @see #getCAFTComponent()
	 * @generated
	 */
	EReference getCAFTComponent_RequiredSafetyLevel();

	/**
	 * Returns the meta object for the containment reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRequiredSecurityLevel <em>Required Security Level</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Required Security Level</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRequiredSecurityLevel()
	 * @see #getCAFTComponent()
	 * @generated
	 */
	EReference getCAFTComponent_RequiredSecurityLevel();

	/**
	 * Returns the meta object for the reference list '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRealizationViews <em>Realization Views</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Realization Views</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getRealizationViews()
	 * @see #getCAFTComponent()
	 * @generated
	 */
	EReference getCAFTComponent_RealizationViews();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getPreferredRV <em>Preferred RV</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Preferred RV</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent#getPreferredRV()
	 * @see #getCAFTComponent()
	 * @generated
	 */
	EReference getCAFTComponent_PreferredRV();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort <em>CAFT Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>CAFT Port</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort
	 * @generated
	 */
	EClass getCAFTPort();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort#getMappedPort <em>Mapped Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Mapped Port</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort#getMappedPort()
	 * @see #getCAFTPort()
	 * @generated
	 */
	EReference getCAFTPort_MappedPort();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort#isBoundary <em>Is Boundary</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Is Boundary</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort#isBoundary()
	 * @see #getCAFTPort()
	 * @generated
	 */
	EAttribute getCAFTPort_IsBoundary();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.Item <em>Item</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Item</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.Item
	 * @generated
	 */
	EClass getItem();

	/**
	 * Returns the meta object for the reference '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getBase_Component <em>Base Component</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Base Component</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getBase_Component()
	 * @see #getItem()
	 * @generated
	 */
	EReference getItem_Base_Component();

	/**
	 * Returns the meta object for the reference list '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getComponents <em>Components</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Components</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getComponents()
	 * @see #getItem()
	 * @generated
	 */
	EReference getItem_Components();

	/**
	 * Returns the meta object for the reference list '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getAssets <em>Assets</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Assets</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getAssets()
	 * @see #getItem()
	 * @generated
	 */
	EReference getItem_Assets();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ComponentsFactory getComponentsFactory();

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
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTComponentImpl <em>CAFT Component</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTComponentImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ComponentsPackageImpl#getCAFTComponent()
		 * @generated
		 */
		EClass CAFT_COMPONENT = eINSTANCE.getCAFTComponent();

		/**
		 * The meta object literal for the '<em><b>Hazard</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAFT_COMPONENT__HAZARD = eINSTANCE.getCAFTComponent_Hazard();

		/**
		 * The meta object literal for the '<em><b>Required Safety Level</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAFT_COMPONENT__REQUIRED_SAFETY_LEVEL = eINSTANCE.getCAFTComponent_RequiredSafetyLevel();

		/**
		 * The meta object literal for the '<em><b>Required Security Level</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAFT_COMPONENT__REQUIRED_SECURITY_LEVEL = eINSTANCE.getCAFTComponent_RequiredSecurityLevel();

		/**
		 * The meta object literal for the '<em><b>Realization Views</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAFT_COMPONENT__REALIZATION_VIEWS = eINSTANCE.getCAFTComponent_RealizationViews();

		/**
		 * The meta object literal for the '<em><b>Preferred RV</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAFT_COMPONENT__PREFERRED_RV = eINSTANCE.getCAFTComponent_PreferredRV();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTPortImpl <em>CAFT Port</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.CAFTPortImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ComponentsPackageImpl#getCAFTPort()
		 * @generated
		 */
		EClass CAFT_PORT = eINSTANCE.getCAFTPort();

		/**
		 * The meta object literal for the '<em><b>Mapped Port</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CAFT_PORT__MAPPED_PORT = eINSTANCE.getCAFTPort_MappedPort();

		/**
		 * The meta object literal for the '<em><b>Is Boundary</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CAFT_PORT__IS_BOUNDARY = eINSTANCE.getCAFTPort_IsBoundary();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ItemImpl <em>Item</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ItemImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.impl.ComponentsPackageImpl#getItem()
		 * @generated
		 */
		EClass ITEM = eINSTANCE.getItem();

		/**
		 * The meta object literal for the '<em><b>Base Component</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ITEM__BASE_COMPONENT = eINSTANCE.getItem_Base_Component();

		/**
		 * The meta object literal for the '<em><b>Components</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ITEM__COMPONENTS = eINSTANCE.getItem_Components();

		/**
		 * The meta object literal for the '<em><b>Assets</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ITEM__ASSETS = eINSTANCE.getItem_Assets();

	}

} //ComponentsPackage
