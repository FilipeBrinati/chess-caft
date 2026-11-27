/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Levels;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.polarsys.chess.chessmlprofile.CAFT.Levels.LevelsPackage
 * @generated
 */
public interface LevelsFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	LevelsFactory eINSTANCE = org.polarsys.chess.chessmlprofile.CAFT.Levels.impl.LevelsFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>ASIL</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>ASIL</em>'.
	 * @generated
	 */
	ASIL createASIL();

	/**
	 * Returns a new object of class '<em>CAL</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>CAL</em>'.
	 * @generated
	 */
	CAL createCAL();

	/**
	 * Returns a new object of class '<em>SIL</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>SIL</em>'.
	 * @generated
	 */
	SIL createSIL();

	/**
	 * Returns a new object of class '<em>DAL</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>DAL</em>'.
	 * @generated
	 */
	DAL createDAL();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	LevelsPackage getLevelsPackage();

} //LevelsFactory
