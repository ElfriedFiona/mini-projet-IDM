/**
 */
package signaconnect;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Ressource Video</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.RessourceVideo#getUrl <em>Url</em>}</li>
 *   <li>{@link signaconnect.RessourceVideo#getLicence <em>Licence</em>}</li>
 *   <li>{@link signaconnect.RessourceVideo#getStatut <em>Statut</em>}</li>
 * </ul>
 *
 * @see signaconnect.SignaconnectPackage#getRessourceVideo()
 * @model
 * @generated
 */
public interface RessourceVideo extends EObject {
	/**
	 * Returns the value of the '<em><b>Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Url</em>' attribute.
	 * @see #setUrl(String)
	 * @see signaconnect.SignaconnectPackage#getRessourceVideo_Url()
	 * @model required="true"
	 * @generated
	 */
	String getUrl();

	/**
	 * Sets the value of the '{@link signaconnect.RessourceVideo#getUrl <em>Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Url</em>' attribute.
	 * @see #getUrl()
	 * @generated
	 */
	void setUrl(String value);

	/**
	 * Returns the value of the '<em><b>Licence</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Licence</em>' attribute.
	 * @see #setLicence(String)
	 * @see signaconnect.SignaconnectPackage#getRessourceVideo_Licence()
	 * @model required="true"
	 * @generated
	 */
	String getLicence();

	/**
	 * Sets the value of the '{@link signaconnect.RessourceVideo#getLicence <em>Licence</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Licence</em>' attribute.
	 * @see #getLicence()
	 * @generated
	 */
	void setLicence(String value);

	/**
	 * Returns the value of the '<em><b>Statut</b></em>' attribute.
	 * The literals are from the enumeration {@link signaconnect.StatutValidation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Statut</em>' attribute.
	 * @see signaconnect.StatutValidation
	 * @see #setStatut(StatutValidation)
	 * @see signaconnect.SignaconnectPackage#getRessourceVideo_Statut()
	 * @model required="true"
	 * @generated
	 */
	StatutValidation getStatut();

	/**
	 * Sets the value of the '{@link signaconnect.RessourceVideo#getStatut <em>Statut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Statut</em>' attribute.
	 * @see signaconnect.StatutValidation
	 * @see #getStatut()
	 * @generated
	 */
	void setStatut(StatutValidation value);

} // RessourceVideo
