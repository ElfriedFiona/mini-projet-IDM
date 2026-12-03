/**
 */
package signaconnect;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see signaconnect.SignaconnectFactory
 * @model kind="package"
 * @generated
 */
public interface SignaconnectPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "signaconnect";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://signaconnect/1.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "sc";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	SignaconnectPackage eINSTANCE = signaconnect.impl.SignaconnectPackageImpl.init();

	/**
	 * The meta object id for the '{@link signaconnect.impl.CatalogueImpl <em>Catalogue</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see signaconnect.impl.CatalogueImpl
	 * @see signaconnect.impl.SignaconnectPackageImpl#getCatalogue()
	 * @generated
	 */
	int CATALOGUE = 0;

	/**
	 * The feature id for the '<em><b>Langues</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE__LANGUES = 0;

	/**
	 * The feature id for the '<em><b>Categories</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE__CATEGORIES = 1;

	/**
	 * The feature id for the '<em><b>Signes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE__SIGNES = 2;

	/**
	 * The feature id for the '<em><b>Expressions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE__EXPRESSIONS = 3;

	/**
	 * The number of structural features of the '<em>Catalogue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Catalogue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link signaconnect.impl.LangueSignesImpl <em>Langue Signes</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see signaconnect.impl.LangueSignesImpl
	 * @see signaconnect.impl.SignaconnectPackageImpl#getLangueSignes()
	 * @generated
	 */
	int LANGUE_SIGNES = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LANGUE_SIGNES__NAME = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LANGUE_SIGNES__NOM = 1;

	/**
	 * The number of structural features of the '<em>Langue Signes</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LANGUE_SIGNES_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Langue Signes</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LANGUE_SIGNES_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link signaconnect.impl.CategorieImpl <em>Categorie</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see signaconnect.impl.CategorieImpl
	 * @see signaconnect.impl.SignaconnectPackageImpl#getCategorie()
	 * @generated
	 */
	int CATEGORIE = 2;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATEGORIE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Ordre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATEGORIE__ORDRE = 1;

	/**
	 * The number of structural features of the '<em>Categorie</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATEGORIE_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Categorie</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATEGORIE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link signaconnect.impl.SigneImpl <em>Signe</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see signaconnect.impl.SigneImpl
	 * @see signaconnect.impl.SignaconnectPackageImpl#getSigne()
	 * @generated
	 */
	int SIGNE = 3;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Mot Francais</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNE__MOT_FRANCAIS = 1;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNE__DESCRIPTION = 2;

	/**
	 * The feature id for the '<em><b>Langue</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNE__LANGUE = 3;

	/**
	 * The feature id for the '<em><b>Categorie</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNE__CATEGORIE = 4;

	/**
	 * The feature id for the '<em><b>Ressources</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNE__RESSOURCES = 5;

	/**
	 * The number of structural features of the '<em>Signe</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNE_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Signe</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link signaconnect.impl.RessourceVideoImpl <em>Ressource Video</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see signaconnect.impl.RessourceVideoImpl
	 * @see signaconnect.impl.SignaconnectPackageImpl#getRessourceVideo()
	 * @generated
	 */
	int RESSOURCE_VIDEO = 4;

	/**
	 * The feature id for the '<em><b>Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESSOURCE_VIDEO__URL = 0;

	/**
	 * The feature id for the '<em><b>Licence</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESSOURCE_VIDEO__LICENCE = 1;

	/**
	 * The feature id for the '<em><b>Statut</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESSOURCE_VIDEO__STATUT = 2;

	/**
	 * The number of structural features of the '<em>Ressource Video</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESSOURCE_VIDEO_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Ressource Video</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESSOURCE_VIDEO_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link signaconnect.impl.ExpressionImpl <em>Expression</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see signaconnect.impl.ExpressionImpl
	 * @see signaconnect.impl.SignaconnectPackageImpl#getExpression()
	 * @generated
	 */
	int EXPRESSION = 5;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION__NAME = 0;

	/**
	 * The feature id for the '<em><b>Phrase Francaise</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION__PHRASE_FRANCAISE = 1;

	/**
	 * The feature id for the '<em><b>Elements</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION__ELEMENTS = 2;

	/**
	 * The number of structural features of the '<em>Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link signaconnect.impl.ElementExpressionImpl <em>Element Expression</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see signaconnect.impl.ElementExpressionImpl
	 * @see signaconnect.impl.SignaconnectPackageImpl#getElementExpression()
	 * @generated
	 */
	int ELEMENT_EXPRESSION = 6;

	/**
	 * The feature id for the '<em><b>Ordre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_EXPRESSION__ORDRE = 0;

	/**
	 * The feature id for the '<em><b>Signe</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_EXPRESSION__SIGNE = 1;

	/**
	 * The number of structural features of the '<em>Element Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_EXPRESSION_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Element Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_EXPRESSION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link signaconnect.StatutValidation <em>Statut Validation</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see signaconnect.StatutValidation
	 * @see signaconnect.impl.SignaconnectPackageImpl#getStatutValidation()
	 * @generated
	 */
	int STATUT_VALIDATION = 7;


	/**
	 * Returns the meta object for class '{@link signaconnect.Catalogue <em>Catalogue</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Catalogue</em>'.
	 * @see signaconnect.Catalogue
	 * @generated
	 */
	EClass getCatalogue();

	/**
	 * Returns the meta object for the containment reference list '{@link signaconnect.Catalogue#getLangues <em>Langues</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Langues</em>'.
	 * @see signaconnect.Catalogue#getLangues()
	 * @see #getCatalogue()
	 * @generated
	 */
	EReference getCatalogue_Langues();

	/**
	 * Returns the meta object for the containment reference list '{@link signaconnect.Catalogue#getCategories <em>Categories</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Categories</em>'.
	 * @see signaconnect.Catalogue#getCategories()
	 * @see #getCatalogue()
	 * @generated
	 */
	EReference getCatalogue_Categories();

	/**
	 * Returns the meta object for the containment reference list '{@link signaconnect.Catalogue#getSignes <em>Signes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Signes</em>'.
	 * @see signaconnect.Catalogue#getSignes()
	 * @see #getCatalogue()
	 * @generated
	 */
	EReference getCatalogue_Signes();

	/**
	 * Returns the meta object for the containment reference list '{@link signaconnect.Catalogue#getExpressions <em>Expressions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Expressions</em>'.
	 * @see signaconnect.Catalogue#getExpressions()
	 * @see #getCatalogue()
	 * @generated
	 */
	EReference getCatalogue_Expressions();

	/**
	 * Returns the meta object for class '{@link signaconnect.LangueSignes <em>Langue Signes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Langue Signes</em>'.
	 * @see signaconnect.LangueSignes
	 * @generated
	 */
	EClass getLangueSignes();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.LangueSignes#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see signaconnect.LangueSignes#getName()
	 * @see #getLangueSignes()
	 * @generated
	 */
	EAttribute getLangueSignes_Name();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.LangueSignes#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see signaconnect.LangueSignes#getNom()
	 * @see #getLangueSignes()
	 * @generated
	 */
	EAttribute getLangueSignes_Nom();

	/**
	 * Returns the meta object for class '{@link signaconnect.Categorie <em>Categorie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Categorie</em>'.
	 * @see signaconnect.Categorie
	 * @generated
	 */
	EClass getCategorie();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.Categorie#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see signaconnect.Categorie#getName()
	 * @see #getCategorie()
	 * @generated
	 */
	EAttribute getCategorie_Name();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.Categorie#getOrdre <em>Ordre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Ordre</em>'.
	 * @see signaconnect.Categorie#getOrdre()
	 * @see #getCategorie()
	 * @generated
	 */
	EAttribute getCategorie_Ordre();

	/**
	 * Returns the meta object for class '{@link signaconnect.Signe <em>Signe</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Signe</em>'.
	 * @see signaconnect.Signe
	 * @generated
	 */
	EClass getSigne();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.Signe#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see signaconnect.Signe#getName()
	 * @see #getSigne()
	 * @generated
	 */
	EAttribute getSigne_Name();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.Signe#getMotFrancais <em>Mot Francais</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Mot Francais</em>'.
	 * @see signaconnect.Signe#getMotFrancais()
	 * @see #getSigne()
	 * @generated
	 */
	EAttribute getSigne_MotFrancais();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.Signe#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see signaconnect.Signe#getDescription()
	 * @see #getSigne()
	 * @generated
	 */
	EAttribute getSigne_Description();

	/**
	 * Returns the meta object for the reference '{@link signaconnect.Signe#getLangue <em>Langue</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Langue</em>'.
	 * @see signaconnect.Signe#getLangue()
	 * @see #getSigne()
	 * @generated
	 */
	EReference getSigne_Langue();

	/**
	 * Returns the meta object for the reference '{@link signaconnect.Signe#getCategorie <em>Categorie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Categorie</em>'.
	 * @see signaconnect.Signe#getCategorie()
	 * @see #getSigne()
	 * @generated
	 */
	EReference getSigne_Categorie();

	/**
	 * Returns the meta object for the containment reference list '{@link signaconnect.Signe#getRessources <em>Ressources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ressources</em>'.
	 * @see signaconnect.Signe#getRessources()
	 * @see #getSigne()
	 * @generated
	 */
	EReference getSigne_Ressources();

	/**
	 * Returns the meta object for class '{@link signaconnect.RessourceVideo <em>Ressource Video</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Ressource Video</em>'.
	 * @see signaconnect.RessourceVideo
	 * @generated
	 */
	EClass getRessourceVideo();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.RessourceVideo#getUrl <em>Url</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Url</em>'.
	 * @see signaconnect.RessourceVideo#getUrl()
	 * @see #getRessourceVideo()
	 * @generated
	 */
	EAttribute getRessourceVideo_Url();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.RessourceVideo#getLicence <em>Licence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Licence</em>'.
	 * @see signaconnect.RessourceVideo#getLicence()
	 * @see #getRessourceVideo()
	 * @generated
	 */
	EAttribute getRessourceVideo_Licence();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.RessourceVideo#getStatut <em>Statut</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Statut</em>'.
	 * @see signaconnect.RessourceVideo#getStatut()
	 * @see #getRessourceVideo()
	 * @generated
	 */
	EAttribute getRessourceVideo_Statut();

	/**
	 * Returns the meta object for class '{@link signaconnect.Expression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expression</em>'.
	 * @see signaconnect.Expression
	 * @generated
	 */
	EClass getExpression();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.Expression#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see signaconnect.Expression#getName()
	 * @see #getExpression()
	 * @generated
	 */
	EAttribute getExpression_Name();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.Expression#getPhraseFrancaise <em>Phrase Francaise</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Phrase Francaise</em>'.
	 * @see signaconnect.Expression#getPhraseFrancaise()
	 * @see #getExpression()
	 * @generated
	 */
	EAttribute getExpression_PhraseFrancaise();

	/**
	 * Returns the meta object for the containment reference list '{@link signaconnect.Expression#getElements <em>Elements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Elements</em>'.
	 * @see signaconnect.Expression#getElements()
	 * @see #getExpression()
	 * @generated
	 */
	EReference getExpression_Elements();

	/**
	 * Returns the meta object for class '{@link signaconnect.ElementExpression <em>Element Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Element Expression</em>'.
	 * @see signaconnect.ElementExpression
	 * @generated
	 */
	EClass getElementExpression();

	/**
	 * Returns the meta object for the attribute '{@link signaconnect.ElementExpression#getOrdre <em>Ordre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Ordre</em>'.
	 * @see signaconnect.ElementExpression#getOrdre()
	 * @see #getElementExpression()
	 * @generated
	 */
	EAttribute getElementExpression_Ordre();

	/**
	 * Returns the meta object for the reference '{@link signaconnect.ElementExpression#getSigne <em>Signe</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Signe</em>'.
	 * @see signaconnect.ElementExpression#getSigne()
	 * @see #getElementExpression()
	 * @generated
	 */
	EReference getElementExpression_Signe();

	/**
	 * Returns the meta object for enum '{@link signaconnect.StatutValidation <em>Statut Validation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Statut Validation</em>'.
	 * @see signaconnect.StatutValidation
	 * @generated
	 */
	EEnum getStatutValidation();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	SignaconnectFactory getSignaconnectFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link signaconnect.impl.CatalogueImpl <em>Catalogue</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see signaconnect.impl.CatalogueImpl
		 * @see signaconnect.impl.SignaconnectPackageImpl#getCatalogue()
		 * @generated
		 */
		EClass CATALOGUE = eINSTANCE.getCatalogue();

		/**
		 * The meta object literal for the '<em><b>Langues</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CATALOGUE__LANGUES = eINSTANCE.getCatalogue_Langues();

		/**
		 * The meta object literal for the '<em><b>Categories</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CATALOGUE__CATEGORIES = eINSTANCE.getCatalogue_Categories();

		/**
		 * The meta object literal for the '<em><b>Signes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CATALOGUE__SIGNES = eINSTANCE.getCatalogue_Signes();

		/**
		 * The meta object literal for the '<em><b>Expressions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CATALOGUE__EXPRESSIONS = eINSTANCE.getCatalogue_Expressions();

		/**
		 * The meta object literal for the '{@link signaconnect.impl.LangueSignesImpl <em>Langue Signes</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see signaconnect.impl.LangueSignesImpl
		 * @see signaconnect.impl.SignaconnectPackageImpl#getLangueSignes()
		 * @generated
		 */
		EClass LANGUE_SIGNES = eINSTANCE.getLangueSignes();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LANGUE_SIGNES__NAME = eINSTANCE.getLangueSignes_Name();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LANGUE_SIGNES__NOM = eINSTANCE.getLangueSignes_Nom();

		/**
		 * The meta object literal for the '{@link signaconnect.impl.CategorieImpl <em>Categorie</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see signaconnect.impl.CategorieImpl
		 * @see signaconnect.impl.SignaconnectPackageImpl#getCategorie()
		 * @generated
		 */
		EClass CATEGORIE = eINSTANCE.getCategorie();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CATEGORIE__NAME = eINSTANCE.getCategorie_Name();

		/**
		 * The meta object literal for the '<em><b>Ordre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CATEGORIE__ORDRE = eINSTANCE.getCategorie_Ordre();

		/**
		 * The meta object literal for the '{@link signaconnect.impl.SigneImpl <em>Signe</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see signaconnect.impl.SigneImpl
		 * @see signaconnect.impl.SignaconnectPackageImpl#getSigne()
		 * @generated
		 */
		EClass SIGNE = eINSTANCE.getSigne();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNE__NAME = eINSTANCE.getSigne_Name();

		/**
		 * The meta object literal for the '<em><b>Mot Francais</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNE__MOT_FRANCAIS = eINSTANCE.getSigne_MotFrancais();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNE__DESCRIPTION = eINSTANCE.getSigne_Description();

		/**
		 * The meta object literal for the '<em><b>Langue</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNE__LANGUE = eINSTANCE.getSigne_Langue();

		/**
		 * The meta object literal for the '<em><b>Categorie</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNE__CATEGORIE = eINSTANCE.getSigne_Categorie();

		/**
		 * The meta object literal for the '<em><b>Ressources</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNE__RESSOURCES = eINSTANCE.getSigne_Ressources();

		/**
		 * The meta object literal for the '{@link signaconnect.impl.RessourceVideoImpl <em>Ressource Video</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see signaconnect.impl.RessourceVideoImpl
		 * @see signaconnect.impl.SignaconnectPackageImpl#getRessourceVideo()
		 * @generated
		 */
		EClass RESSOURCE_VIDEO = eINSTANCE.getRessourceVideo();

		/**
		 * The meta object literal for the '<em><b>Url</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESSOURCE_VIDEO__URL = eINSTANCE.getRessourceVideo_Url();

		/**
		 * The meta object literal for the '<em><b>Licence</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESSOURCE_VIDEO__LICENCE = eINSTANCE.getRessourceVideo_Licence();

		/**
		 * The meta object literal for the '<em><b>Statut</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESSOURCE_VIDEO__STATUT = eINSTANCE.getRessourceVideo_Statut();

		/**
		 * The meta object literal for the '{@link signaconnect.impl.ExpressionImpl <em>Expression</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see signaconnect.impl.ExpressionImpl
		 * @see signaconnect.impl.SignaconnectPackageImpl#getExpression()
		 * @generated
		 */
		EClass EXPRESSION = eINSTANCE.getExpression();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXPRESSION__NAME = eINSTANCE.getExpression_Name();

		/**
		 * The meta object literal for the '<em><b>Phrase Francaise</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXPRESSION__PHRASE_FRANCAISE = eINSTANCE.getExpression_PhraseFrancaise();

		/**
		 * The meta object literal for the '<em><b>Elements</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EXPRESSION__ELEMENTS = eINSTANCE.getExpression_Elements();

		/**
		 * The meta object literal for the '{@link signaconnect.impl.ElementExpressionImpl <em>Element Expression</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see signaconnect.impl.ElementExpressionImpl
		 * @see signaconnect.impl.SignaconnectPackageImpl#getElementExpression()
		 * @generated
		 */
		EClass ELEMENT_EXPRESSION = eINSTANCE.getElementExpression();

		/**
		 * The meta object literal for the '<em><b>Ordre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ELEMENT_EXPRESSION__ORDRE = eINSTANCE.getElementExpression_Ordre();

		/**
		 * The meta object literal for the '<em><b>Signe</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELEMENT_EXPRESSION__SIGNE = eINSTANCE.getElementExpression_Signe();

		/**
		 * The meta object literal for the '{@link signaconnect.StatutValidation <em>Statut Validation</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see signaconnect.StatutValidation
		 * @see signaconnect.impl.SignaconnectPackageImpl#getStatutValidation()
		 * @generated
		 */
		EEnum STATUT_VALIDATION = eINSTANCE.getStatutValidation();

	}

} //SignaconnectPackage
