/**
 */
package signaconnect;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Catalogue</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.Catalogue#getLangues <em>Langues</em>}</li>
 *   <li>{@link signaconnect.Catalogue#getCategories <em>Categories</em>}</li>
 *   <li>{@link signaconnect.Catalogue#getSignes <em>Signes</em>}</li>
 *   <li>{@link signaconnect.Catalogue#getExpressions <em>Expressions</em>}</li>
 * </ul>
 *
 * @see signaconnect.SignaconnectPackage#getCatalogue()
 * @model
 * @generated
 */
public interface Catalogue extends EObject {
	/**
	 * Returns the value of the '<em><b>Langues</b></em>' containment reference list.
	 * The list contents are of type {@link signaconnect.LangueSignes}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Langues</em>' containment reference list.
	 * @see signaconnect.SignaconnectPackage#getCatalogue_Langues()
	 * @model containment="true"
	 * @generated
	 */
	EList<LangueSignes> getLangues();

	/**
	 * Returns the value of the '<em><b>Categories</b></em>' containment reference list.
	 * The list contents are of type {@link signaconnect.Categorie}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Categories</em>' containment reference list.
	 * @see signaconnect.SignaconnectPackage#getCatalogue_Categories()
	 * @model containment="true"
	 * @generated
	 */
	EList<Categorie> getCategories();

	/**
	 * Returns the value of the '<em><b>Signes</b></em>' containment reference list.
	 * The list contents are of type {@link signaconnect.Signe}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Signes</em>' containment reference list.
	 * @see signaconnect.SignaconnectPackage#getCatalogue_Signes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Signe> getSignes();

	/**
	 * Returns the value of the '<em><b>Expressions</b></em>' containment reference list.
	 * The list contents are of type {@link signaconnect.Expression}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Expressions</em>' containment reference list.
	 * @see signaconnect.SignaconnectPackage#getCatalogue_Expressions()
	 * @model containment="true"
	 * @generated
	 */
	EList<Expression> getExpressions();

} // Catalogue
