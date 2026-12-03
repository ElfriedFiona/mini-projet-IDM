/**
 */
package signaconnect;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Element Expression</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.ElementExpression#getOrdre <em>Ordre</em>}</li>
 *   <li>{@link signaconnect.ElementExpression#getSigne <em>Signe</em>}</li>
 * </ul>
 *
 * @see signaconnect.SignaconnectPackage#getElementExpression()
 * @model
 * @generated
 */
public interface ElementExpression extends EObject {
	/**
	 * Returns the value of the '<em><b>Ordre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ordre</em>' attribute.
	 * @see #setOrdre(int)
	 * @see signaconnect.SignaconnectPackage#getElementExpression_Ordre()
	 * @model required="true"
	 * @generated
	 */
	int getOrdre();

	/**
	 * Sets the value of the '{@link signaconnect.ElementExpression#getOrdre <em>Ordre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ordre</em>' attribute.
	 * @see #getOrdre()
	 * @generated
	 */
	void setOrdre(int value);

	/**
	 * Returns the value of the '<em><b>Signe</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Signe</em>' reference.
	 * @see #setSigne(Signe)
	 * @see signaconnect.SignaconnectPackage#getElementExpression_Signe()
	 * @model required="true"
	 * @generated
	 */
	Signe getSigne();

	/**
	 * Sets the value of the '{@link signaconnect.ElementExpression#getSigne <em>Signe</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Signe</em>' reference.
	 * @see #getSigne()
	 * @generated
	 */
	void setSigne(Signe value);

} // ElementExpression
