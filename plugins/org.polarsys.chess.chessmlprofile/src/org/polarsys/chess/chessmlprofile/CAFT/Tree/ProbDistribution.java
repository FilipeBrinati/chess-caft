/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Tree;

import org.eclipse.emf.common.util.EList;

import org.eclipse.papyrus.sysml16.blocks.DistributedProperty;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Prob Distribution</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution#getKind <em>Kind</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution#getParameters <em>Parameters</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getProbDistribution()
 * @model
 * @generated
 */
public interface ProbDistribution extends DistributedProperty {
	/**
	 * Returns the value of the '<em><b>Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Kind</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kind</em>' attribute.
	 * @see #setKind(String)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getProbDistribution_Kind()
	 * @model dataType="org.eclipse.uml2.types.String" required="true" ordered="false"
	 * @generated
	 */
	String getKind();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.ProbDistribution#getKind <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' attribute.
	 * @see #getKind()
	 * @generated
	 */
	void setKind(String value);

	/**
	 * Returns the value of the '<em><b>Parameters</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.Double}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Parameters</em>' attribute list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Parameters</em>' attribute list.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getProbDistribution_Parameters()
	 * @model dataType="org.eclipse.uml2.types.Real" ordered="false"
	 * @generated
	 */
	EList<Double> getParameters();

} // ProbDistribution
