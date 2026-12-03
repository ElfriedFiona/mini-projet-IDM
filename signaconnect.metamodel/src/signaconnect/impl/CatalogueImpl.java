/**
 */
package signaconnect.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import signaconnect.Catalogue;
import signaconnect.Categorie;
import signaconnect.Expression;
import signaconnect.LangueSignes;
import signaconnect.SignaconnectPackage;
import signaconnect.Signe;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Catalogue</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.impl.CatalogueImpl#getLangues <em>Langues</em>}</li>
 *   <li>{@link signaconnect.impl.CatalogueImpl#getCategories <em>Categories</em>}</li>
 *   <li>{@link signaconnect.impl.CatalogueImpl#getSignes <em>Signes</em>}</li>
 *   <li>{@link signaconnect.impl.CatalogueImpl#getExpressions <em>Expressions</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CatalogueImpl extends MinimalEObjectImpl.Container implements Catalogue {
	/**
	 * The cached value of the '{@link #getLangues() <em>Langues</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLangues()
	 * @generated
	 * @ordered
	 */
	protected EList<LangueSignes> langues;

	/**
	 * The cached value of the '{@link #getCategories() <em>Categories</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCategories()
	 * @generated
	 * @ordered
	 */
	protected EList<Categorie> categories;

	/**
	 * The cached value of the '{@link #getSignes() <em>Signes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSignes()
	 * @generated
	 * @ordered
	 */
	protected EList<Signe> signes;

	/**
	 * The cached value of the '{@link #getExpressions() <em>Expressions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExpressions()
	 * @generated
	 * @ordered
	 */
	protected EList<Expression> expressions;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CatalogueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SignaconnectPackage.Literals.CATALOGUE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<LangueSignes> getLangues() {
		if (langues == null) {
			langues = new EObjectContainmentEList<LangueSignes>(LangueSignes.class, this, SignaconnectPackage.CATALOGUE__LANGUES);
		}
		return langues;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Categorie> getCategories() {
		if (categories == null) {
			categories = new EObjectContainmentEList<Categorie>(Categorie.class, this, SignaconnectPackage.CATALOGUE__CATEGORIES);
		}
		return categories;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Signe> getSignes() {
		if (signes == null) {
			signes = new EObjectContainmentEList<Signe>(Signe.class, this, SignaconnectPackage.CATALOGUE__SIGNES);
		}
		return signes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Expression> getExpressions() {
		if (expressions == null) {
			expressions = new EObjectContainmentEList<Expression>(Expression.class, this, SignaconnectPackage.CATALOGUE__EXPRESSIONS);
		}
		return expressions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case SignaconnectPackage.CATALOGUE__LANGUES:
				return ((InternalEList<?>)getLangues()).basicRemove(otherEnd, msgs);
			case SignaconnectPackage.CATALOGUE__CATEGORIES:
				return ((InternalEList<?>)getCategories()).basicRemove(otherEnd, msgs);
			case SignaconnectPackage.CATALOGUE__SIGNES:
				return ((InternalEList<?>)getSignes()).basicRemove(otherEnd, msgs);
			case SignaconnectPackage.CATALOGUE__EXPRESSIONS:
				return ((InternalEList<?>)getExpressions()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case SignaconnectPackage.CATALOGUE__LANGUES:
				return getLangues();
			case SignaconnectPackage.CATALOGUE__CATEGORIES:
				return getCategories();
			case SignaconnectPackage.CATALOGUE__SIGNES:
				return getSignes();
			case SignaconnectPackage.CATALOGUE__EXPRESSIONS:
				return getExpressions();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case SignaconnectPackage.CATALOGUE__LANGUES:
				getLangues().clear();
				getLangues().addAll((Collection<? extends LangueSignes>)newValue);
				return;
			case SignaconnectPackage.CATALOGUE__CATEGORIES:
				getCategories().clear();
				getCategories().addAll((Collection<? extends Categorie>)newValue);
				return;
			case SignaconnectPackage.CATALOGUE__SIGNES:
				getSignes().clear();
				getSignes().addAll((Collection<? extends Signe>)newValue);
				return;
			case SignaconnectPackage.CATALOGUE__EXPRESSIONS:
				getExpressions().clear();
				getExpressions().addAll((Collection<? extends Expression>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case SignaconnectPackage.CATALOGUE__LANGUES:
				getLangues().clear();
				return;
			case SignaconnectPackage.CATALOGUE__CATEGORIES:
				getCategories().clear();
				return;
			case SignaconnectPackage.CATALOGUE__SIGNES:
				getSignes().clear();
				return;
			case SignaconnectPackage.CATALOGUE__EXPRESSIONS:
				getExpressions().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case SignaconnectPackage.CATALOGUE__LANGUES:
				return langues != null && !langues.isEmpty();
			case SignaconnectPackage.CATALOGUE__CATEGORIES:
				return categories != null && !categories.isEmpty();
			case SignaconnectPackage.CATALOGUE__SIGNES:
				return signes != null && !signes.isEmpty();
			case SignaconnectPackage.CATALOGUE__EXPRESSIONS:
				return expressions != null && !expressions.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //CatalogueImpl
