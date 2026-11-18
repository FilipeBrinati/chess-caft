/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Tree;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Gate</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getGateType <em>Gate Type</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getK <em>K</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getCauses <em>Causes</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getGate()
 * @model
 * @generated
 */
public interface Gate extends Cause {
	/**
	 * Returns the value of the '<em><b>Gate Type</b></em>' attribute.
	 * The literals are from the enumeration {@link org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Gate Type</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Gate Type</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType
	 * @see #setGateType(GateType)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getGate_GateType()
	 * @model required="true" ordered="false"
	 * @generated
	 */
	GateType getGateType();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getGateType <em>Gate Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Gate Type</em>' attribute.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.GateType
	 * @see #getGateType()
	 * @generated
	 */
	void setGateType(GateType value);

	/**
	 * Returns the value of the '<em><b>K</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>K</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>K</em>' attribute.
	 * @see #setK(int)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getGate_K()
	 * @model dataType="org.eclipse.uml2.types.Integer" ordered="false"
	 * @generated
	 */
	int getK();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Gate#getK <em>K</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>K</em>' attribute.
	 * @see #getK()
	 * @generated
	 */
	void setK(int value);

	/**
	 * Returns the value of the '<em><b>Causes</b></em>' reference list.
	 * The list contents are of type {@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Cause}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Causes</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Causes</em>' reference list.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getGate_Causes()
	 * @model ordered="false"
	 * @generated
	 */
	EList<Cause> getCauses();

} // Gate
