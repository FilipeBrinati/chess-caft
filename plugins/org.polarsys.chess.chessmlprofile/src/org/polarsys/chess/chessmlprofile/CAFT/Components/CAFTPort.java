/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Components;

import org.eclipse.papyrus.MARTE.MARTE_DesignModel.GCM.FlowPort;

import org.eclipse.uml2.uml.Port;

import org.polarsys.chess.chessmlprofile.CAFT.Tree.Event;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>CAFT Port</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort#getMappedPort <em>Mapped Port</em>}</li>
 *   <li>{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort#isBoundary <em>Is Boundary</em>}</li>
 * </ul>
 *
 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getCAFTPort()
 * @model
 * @generated
 */
public interface CAFTPort extends FlowPort, Event {
	/**
	 * Returns the value of the '<em><b>Mapped Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Mapped Port</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mapped Port</em>' reference.
	 * @see #setMappedPort(Port)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getCAFTPort_MappedPort()
	 * @model ordered="false"
	 * @generated
	 */
	Port getMappedPort();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort#getMappedPort <em>Mapped Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Mapped Port</em>' reference.
	 * @see #getMappedPort()
	 * @generated
	 */
	void setMappedPort(Port value);

	/**
	 * Returns the value of the '<em><b>Is Boundary</b></em>' attribute.
	 * The default value is <code>"false"</code>.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Is Boundary</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Is Boundary</em>' attribute.
	 * @see #setIsBoundary(boolean)
	 * @see org.polarsys.chess.chessmlprofile.CAFT.Components.ComponentsPackage#getCAFTPort_IsBoundary()
	 * @model default="false" dataType="org.eclipse.uml2.types.Boolean" ordered="false"
	 * @generated
	 */
	boolean isBoundary();

	/**
	 * Sets the value of the '{@link org.polarsys.chess.chessmlprofile.CAFT.Components.CAFTPort#isBoundary <em>Is Boundary</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Is Boundary</em>' attribute.
	 * @see #isBoundary()
	 * @generated
	 */
	void setIsBoundary(boolean value);

} // CAFTPort
