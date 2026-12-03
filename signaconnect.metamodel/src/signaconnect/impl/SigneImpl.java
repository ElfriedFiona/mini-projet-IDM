/**
 */
package signaconnect.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import signaconnect.Categorie;
import signaconnect.LangueSignes;
import signaconnect.RessourceVideo;
import signaconnect.SignaconnectPackage;
import signaconnect.Signe;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Signe</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.impl.SigneImpl#getName <em>Name</em>}</li>
 *   <li>{@link signaconnect.impl.SigneImpl#getMotFrancais <em>Mot Francais</em>}</li>
 *   <li>{@link signaconnect.impl.SigneImpl#getDescription <em>Description</em>}</li>
 *   <li>{@link signaconnect.impl.SigneImpl#getLangue <em>Langue</em>}</li>
 *   <li>{@link signaconnect.impl.SigneImpl#getCategorie <em>Categorie</em>}</li>
 *   <li>{@link signaconnect.impl.SigneImpl#getRessources <em>Ressources</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SigneImpl extends MinimalEObjectImpl.Container implements Signe {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getMotFrancais() <em>Mot Francais</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMotFrancais()
	 * @generated
	 * @ordered
	 */
	protected static final String MOT_FRANCAIS_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMotFrancais() <em>Mot Francais</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMotFrancais()
	 * @generated
	 * @ordered
	 */
	protected String motFrancais = MOT_FRANCAIS_EDEFAULT;

	/**
	 * The default value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected static final String DESCRIPTION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected String description = DESCRIPTION_EDEFAULT;

	/**
	 * The cached value of the '{@link #getLangue() <em>Langue</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLangue()
	 * @generated
	 * @ordered
	 */
	protected LangueSignes langue;

	/**
	 * The cached value of the '{@link #getCategorie() <em>Categorie</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCategorie()
	 * @generated
	 * @ordered
	 */
	protected Categorie categorie;

	/**
	 * The cached value of the '{@link #getRessources() <em>Ressources</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRessources()
	 * @generated
	 * @ordered
	 */
	protected EList<RessourceVideo> ressources;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SigneImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SignaconnectPackage.Literals.SIGNE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.SIGNE__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMotFrancais() {
		return motFrancais;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMotFrancais(String newMotFrancais) {
		String oldMotFrancais = motFrancais;
		motFrancais = newMotFrancais;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.SIGNE__MOT_FRANCAIS, oldMotFrancais, motFrancais));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getDescription() {
		return description;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDescription(String newDescription) {
		String oldDescription = description;
		description = newDescription;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.SIGNE__DESCRIPTION, oldDescription, description));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LangueSignes getLangue() {
		if (langue != null && langue.eIsProxy()) {
			InternalEObject oldLangue = (InternalEObject)langue;
			langue = (LangueSignes)eResolveProxy(oldLangue);
			if (langue != oldLangue) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SignaconnectPackage.SIGNE__LANGUE, oldLangue, langue));
			}
		}
		return langue;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LangueSignes basicGetLangue() {
		return langue;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLangue(LangueSignes newLangue) {
		LangueSignes oldLangue = langue;
		langue = newLangue;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.SIGNE__LANGUE, oldLangue, langue));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Categorie getCategorie() {
		if (categorie != null && categorie.eIsProxy()) {
			InternalEObject oldCategorie = (InternalEObject)categorie;
			categorie = (Categorie)eResolveProxy(oldCategorie);
			if (categorie != oldCategorie) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SignaconnectPackage.SIGNE__CATEGORIE, oldCategorie, categorie));
			}
		}
		return categorie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Categorie basicGetCategorie() {
		return categorie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCategorie(Categorie newCategorie) {
		Categorie oldCategorie = categorie;
		categorie = newCategorie;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.SIGNE__CATEGORIE, oldCategorie, categorie));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<RessourceVideo> getRessources() {
		if (ressources == null) {
			ressources = new EObjectContainmentEList<RessourceVideo>(RessourceVideo.class, this, SignaconnectPackage.SIGNE__RESSOURCES);
		}
		return ressources;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case SignaconnectPackage.SIGNE__RESSOURCES:
				return ((InternalEList<?>)getRessources()).basicRemove(otherEnd, msgs);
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
			case SignaconnectPackage.SIGNE__NAME:
				return getName();
			case SignaconnectPackage.SIGNE__MOT_FRANCAIS:
				return getMotFrancais();
			case SignaconnectPackage.SIGNE__DESCRIPTION:
				return getDescription();
			case SignaconnectPackage.SIGNE__LANGUE:
				if (resolve) return getLangue();
				return basicGetLangue();
			case SignaconnectPackage.SIGNE__CATEGORIE:
				if (resolve) return getCategorie();
				return basicGetCategorie();
			case SignaconnectPackage.SIGNE__RESSOURCES:
				return getRessources();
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
			case SignaconnectPackage.SIGNE__NAME:
				setName((String)newValue);
				return;
			case SignaconnectPackage.SIGNE__MOT_FRANCAIS:
				setMotFrancais((String)newValue);
				return;
			case SignaconnectPackage.SIGNE__DESCRIPTION:
				setDescription((String)newValue);
				return;
			case SignaconnectPackage.SIGNE__LANGUE:
				setLangue((LangueSignes)newValue);
				return;
			case SignaconnectPackage.SIGNE__CATEGORIE:
				setCategorie((Categorie)newValue);
				return;
			case SignaconnectPackage.SIGNE__RESSOURCES:
				getRessources().clear();
				getRessources().addAll((Collection<? extends RessourceVideo>)newValue);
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
			case SignaconnectPackage.SIGNE__NAME:
				setName(NAME_EDEFAULT);
				return;
			case SignaconnectPackage.SIGNE__MOT_FRANCAIS:
				setMotFrancais(MOT_FRANCAIS_EDEFAULT);
				return;
			case SignaconnectPackage.SIGNE__DESCRIPTION:
				setDescription(DESCRIPTION_EDEFAULT);
				return;
			case SignaconnectPackage.SIGNE__LANGUE:
				setLangue((LangueSignes)null);
				return;
			case SignaconnectPackage.SIGNE__CATEGORIE:
				setCategorie((Categorie)null);
				return;
			case SignaconnectPackage.SIGNE__RESSOURCES:
				getRessources().clear();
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
			case SignaconnectPackage.SIGNE__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case SignaconnectPackage.SIGNE__MOT_FRANCAIS:
				return MOT_FRANCAIS_EDEFAULT == null ? motFrancais != null : !MOT_FRANCAIS_EDEFAULT.equals(motFrancais);
			case SignaconnectPackage.SIGNE__DESCRIPTION:
				return DESCRIPTION_EDEFAULT == null ? description != null : !DESCRIPTION_EDEFAULT.equals(description);
			case SignaconnectPackage.SIGNE__LANGUE:
				return langue != null;
			case SignaconnectPackage.SIGNE__CATEGORIE:
				return categorie != null;
			case SignaconnectPackage.SIGNE__RESSOURCES:
				return ressources != null && !ressources.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(", motFrancais: ");
		result.append(motFrancais);
		result.append(", description: ");
		result.append(description);
		result.append(')');
		return result.toString();
	}

} //SigneImpl
