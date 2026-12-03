/**
 */
package signaconnect;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Signe</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.Signe#getName <em>Name</em>}</li>
 *   <li>{@link signaconnect.Signe#getMotFrancais <em>Mot Francais</em>}</li>
 *   <li>{@link signaconnect.Signe#getDescription <em>Description</em>}</li>
 *   <li>{@link signaconnect.Signe#getLangue <em>Langue</em>}</li>
 *   <li>{@link signaconnect.Signe#getCategorie <em>Categorie</em>}</li>
 *   <li>{@link signaconnect.Signe#getRessources <em>Ressources</em>}</li>
 * </ul>
 *
 * @see signaconnect.SignaconnectPackage#getSigne()
 * @model
 * @generated
 */
public interface Signe extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see signaconnect.SignaconnectPackage#getSigne_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link signaconnect.Signe#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Mot Francais</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mot Francais</em>' attribute.
	 * @see #setMotFrancais(String)
	 * @see signaconnect.SignaconnectPackage#getSigne_MotFrancais()
	 * @model required="true"
	 * @generated
	 */
	String getMotFrancais();

	/**
	 * Sets the value of the '{@link signaconnect.Signe#getMotFrancais <em>Mot Francais</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Mot Francais</em>' attribute.
	 * @see #getMotFrancais()
	 * @generated
	 */
	void setMotFrancais(String value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see signaconnect.SignaconnectPackage#getSigne_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link signaconnect.Signe#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Langue</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Langue</em>' reference.
	 * @see #setLangue(LangueSignes)
	 * @see signaconnect.SignaconnectPackage#getSigne_Langue()
	 * @model required="true"
	 * @generated
	 */
	LangueSignes getLangue();

	/**
	 * Sets the value of the '{@link signaconnect.Signe#getLangue <em>Langue</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Langue</em>' reference.
	 * @see #getLangue()
	 * @generated
	 */
	void setLangue(LangueSignes value);

	/**
	 * Returns the value of the '<em><b>Categorie</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Categorie</em>' reference.
	 * @see #setCategorie(Categorie)
	 * @see signaconnect.SignaconnectPackage#getSigne_Categorie()
	 * @model required="true"
	 * @generated
	 */
	Categorie getCategorie();

	/**
	 * Sets the value of the '{@link signaconnect.Signe#getCategorie <em>Categorie</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Categorie</em>' reference.
	 * @see #getCategorie()
	 * @generated
	 */
	void setCategorie(Categorie value);

	/**
	 * Returns the value of the '<em><b>Ressources</b></em>' containment reference list.
	 * The list contents are of type {@link signaconnect.RessourceVideo}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ressources</em>' containment reference list.
	 * @see signaconnect.SignaconnectPackage#getSigne_Ressources()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<RessourceVideo> getRessources();

} // Signe
