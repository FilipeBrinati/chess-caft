/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Components;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

import org.eclipse.uml2.uml.Component;

import org.polarsys.chess.chessmlprofile.CAFT.Security.Asset;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Item</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getBase_Component <em>Base Component</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getComponents <em>Components</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getAssets <em>Assets</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getItem()
 * @model
 * @generated
 */
public interface Item extends EObject {
	/**
	 * Returns the value of the '<em><b>Base Component</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Base Component</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Base Component</em>' reference.
	 * @see #setBase_Component(Component)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getItem_Base_Component()
	 * @model required="true" ordered="false"
	 * @generated
	 */
	Component getBase_Component();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.Item#getBase_Component <em>Base Component</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Base Component</em>' reference.
	 * @see #getBase_Component()
	 * @generated
	 */
	void setBase_Component(Component value);

	/**
	 * Returns the value of the '<em><b>Components</b></em>' reference list.
	 * The list contents are of type {@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTComponent}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Components</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Components</em>' reference list.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getItem_Components()
	 * @model ordered="false"
	 * @generated
	 */
	EList<CAFTComponent> getComponents();

	/**
	 * Returns the value of the '<em><b>Assets</b></em>' reference list.
	 * The list contents are of type {@link org.polarsys.chess.chessmlprofile.CAFT.Security.Asset}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Assets</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Assets</em>' reference list.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getItem_Assets()
	 * @model ordered="false"
	 * @generated
	 */
	EList<Asset> getAssets();

} // Item
