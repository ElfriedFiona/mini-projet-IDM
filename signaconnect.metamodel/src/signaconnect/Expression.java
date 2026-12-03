/**
 */
package signaconnect;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Expression</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.Expression#getName <em>Name</em>}</li>
 *   <li>{@link signaconnect.Expression#getPhraseFrancaise <em>Phrase Francaise</em>}</li>
 *   <li>{@link signaconnect.Expression#getElements <em>Elements</em>}</li>
 * </ul>
 *
 * @see signaconnect.SignaconnectPackage#getExpression()
 * @model
 * @generated
 */
public interface Expression extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see signaconnect.SignaconnectPackage#getExpression_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link signaconnect.Expression#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Phrase Francaise</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Phrase Francaise</em>' attribute.
	 * @see #setPhraseFrancaise(String)
	 * @see signaconnect.SignaconnectPackage#getExpression_PhraseFrancaise()
	 * @model required="true"
	 * @generated
	 */
	String getPhraseFrancaise();

	/**
	 * Sets the value of the '{@link signaconnect.Expression#getPhraseFrancaise <em>Phrase Francaise</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Phrase Francaise</em>' attribute.
	 * @see #getPhraseFrancaise()
	 * @generated
	 */
	void setPhraseFrancaise(String value);

	/**
	 * Returns the value of the '<em><b>Elements</b></em>' containment reference list.
	 * The list contents are of type {@link signaconnect.ElementExpression}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elements</em>' containment reference list.
	 * @see signaconnect.SignaconnectPackage#getExpression_Elements()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<ElementExpression> getElements();

} // Expression
