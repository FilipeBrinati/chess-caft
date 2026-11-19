/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Tree;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Event</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Event#isCCE <em>Is CCE</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Event#getCcEvents <em>Cc Events</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getEvent()
 * @model abstract="true"
 * @generated
 */
public interface Event extends EObject {
	/**
	 * Returns the value of the '<em><b>Is CCE</b></em>' attribute.
	 * The default value is <code>"false"</code>.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Is CCE</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Is CCE</em>' attribute.
	 * @see #setIsCCE(boolean)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getEvent_IsCCE()
	 * @model default="false" dataType="org.eclipse.uml2.types.Boolean" ordered="false"
	 * @generated
	 */
	boolean isCCE();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Event#isCCE <em>Is CCE</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Is CCE</em>' attribute.
	 * @see #isCCE()
	 * @generated
	 */
	void setIsCCE(boolean value);

	/**
	 * Returns the value of the '<em><b>Cc Events</b></em>' reference list.
	 * The list contents are of type {@link org.polarsys.chess.chessmlprofile.CAFT.Tree.Event}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Cc Events</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cc Events</em>' reference list.
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Tree.TreePackage#getEvent_CcEvents()
	 * @model ordered="false"
	 * @generated
	 */
	EList<Event> getCcEvents();

} // Event
