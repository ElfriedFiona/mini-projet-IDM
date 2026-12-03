/**
 */
package signaconnect;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Categorie</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.Categorie#getName <em>Name</em>}</li>
 *   <li>{@link signaconnect.Categorie#getOrdre <em>Ordre</em>}</li>
 * </ul>
 *
 * @see signaconnect.SignaconnectPackage#getCategorie()
 * @model
 * @generated
 */
public interface Categorie extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see signaconnect.SignaconnectPackage#getCategorie_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link signaconnect.Categorie#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Ordre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ordre</em>' attribute.
	 * @see #setOrdre(int)
	 * @see signaconnect.SignaconnectPackage#getCategorie_Ordre()
	 * @model required="true"
	 * @generated
	 */
	int getOrdre();

	/**
	 * Sets the value of the '{@link signaconnect.Categorie#getOrdre <em>Ordre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ordre</em>' attribute.
	 * @see #getOrdre()
	 * @generated
	 */
	void setOrdre(int value);

} // Categorie
