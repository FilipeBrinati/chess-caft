/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Levels;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;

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
 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsFactory
 * @model kind="package"
 * @generated
 */
public interface LevelsPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "Levels";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://CHESS/CAFT/Levels";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "Levels";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	LevelsPackage eINSTANCE = org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.AssuranceLevelImpl <em>Assurance Level</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.AssuranceLevelImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getAssuranceLevel()
	 * @generated
	 */
	int ASSURANCE_LEVEL = 0;

	/**
	 * The number of structural features of the '<em>Assurance Level</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSURANCE_LEVEL_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Assurance Level</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSURANCE_LEVEL_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.ASILImpl <em>ASIL</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.ASILImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getASIL()
	 * @generated
	 */
	int ASIL = 1;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASIL__VALUE = ASSURANCE_LEVEL_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>ASIL</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASIL_FEATURE_COUNT = ASSURANCE_LEVEL_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>ASIL</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASIL_OPERATION_COUNT = ASSURANCE_LEVEL_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.CALImpl <em>CAL</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.CALImpl
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getCAL()
	 * @generated
	 */
	int CAL = 2;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAL__VALUE = ASSURANCE_LEVEL_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>CAL</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAL_FEATURE_COUNT = ASSURANCE_LEVEL_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>CAL</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAL_OPERATION_COUNT = ASSURANCE_LEVEL_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.ASILKind <em>ASIL Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.ASILKind
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getASILKind()
	 * @generated
	 */
	int ASIL_KIND = 3;

	/**
	 * The meta object id for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.CALKind <em>CAL Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.CALKind
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getCALKind()
	 * @generated
	 */
	int CAL_KIND = 4;


	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.AssuranceLevel <em>Assurance Level</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Assurance Level</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.AssuranceLevel
	 * @generated
	 */
	EClass getAssuranceLevel();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.ASIL <em>ASIL</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>ASIL</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.ASIL
	 * @generated
	 */
	EClass getASIL();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.ASIL#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.ASIL#getValue()
	 * @see #getASIL()
	 * @generated
	 */
	EAttribute getASIL_Value();

	/**
	 * Returns the meta object for class '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.CAL <em>CAL</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>CAL</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.CAL
	 * @generated
	 */
	EClass getCAL();

	/**
	 * Returns the meta object for the attribute '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.CAL#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.CAL#getValue()
	 * @see #getCAL()
	 * @generated
	 */
	EAttribute getCAL_Value();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.ASILKind <em>ASIL Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>ASIL Kind</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.ASILKind
	 * @generated
	 */
	EEnum getASILKind();

	/**
	 * Returns the meta object for enum '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.CALKind <em>CAL Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>CAL Kind</em>'.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.CALKind
	 * @generated
	 */
	EEnum getCALKind();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	LevelsFactory getLevelsFactory();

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
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.AssuranceLevelImpl <em>Assurance Level</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.AssuranceLevelImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getAssuranceLevel()
		 * @generated
		 */
		EClass ASSURANCE_LEVEL = eINSTANCE.getAssuranceLevel();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.ASILImpl <em>ASIL</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.ASILImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getASIL()
		 * @generated
		 */
		EClass ASIL = eINSTANCE.getASIL();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ASIL__VALUE = eINSTANCE.getASIL_Value();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.CALImpl <em>CAL</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.CALImpl
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getCAL()
		 * @generated
		 */
		EClass CAL = eINSTANCE.getCAL();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CAL__VALUE = eINSTANCE.getCAL_Value();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.ASILKind <em>ASIL Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.ASILKind
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getASILKind()
		 * @generated
		 */
		EEnum ASIL_KIND = eINSTANCE.getASILKind();

		/**
		 * The meta object literal for the '{@link org.polarsys.chess.chessmlprofile.CAFT.Levels.CALKind <em>CAL Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.CALKind
		 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsPackageImpl#getCALKind()
		 * @generated
		 */
		EEnum CAL_KIND = eINSTANCE.getCALKind();

	}

} //LevelsPackage
