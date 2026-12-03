/**
 */
package signaconnect.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import signaconnect.RessourceVideo;
import signaconnect.SignaconnectPackage;
import signaconnect.StatutValidation;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Ressource Video</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.impl.RessourceVideoImpl#getUrl <em>Url</em>}</li>
 *   <li>{@link signaconnect.impl.RessourceVideoImpl#getLicence <em>Licence</em>}</li>
 *   <li>{@link signaconnect.impl.RessourceVideoImpl#getStatut <em>Statut</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RessourceVideoImpl extends MinimalEObjectImpl.Container implements RessourceVideo {
	/**
	 * The default value of the '{@link #getUrl() <em>Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUrl()
	 * @generated
	 * @ordered
	 */
	protected static final String URL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getUrl() <em>Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUrl()
	 * @generated
	 * @ordered
	 */
	protected String url = URL_EDEFAULT;

	/**
	 * The default value of the '{@link #getLicence() <em>Licence</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLicence()
	 * @generated
	 * @ordered
	 */
	protected static final String LICENCE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getLicence() <em>Licence</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLicence()
	 * @generated
	 * @ordered
	 */
	protected String licence = LICENCE_EDEFAULT;

	/**
	 * The default value of the '{@link #getStatut() <em>Statut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatut()
	 * @generated
	 * @ordered
	 */
	protected static final StatutValidation STATUT_EDEFAULT = StatutValidation.NON_VALIDE;

	/**
	 * The cached value of the '{@link #getStatut() <em>Statut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatut()
	 * @generated
	 * @ordered
	 */
	protected StatutValidation statut = STATUT_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RessourceVideoImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SignaconnectPackage.Literals.RESSOURCE_VIDEO;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getUrl() {
		return url;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setUrl(String newUrl) {
		String oldUrl = url;
		url = newUrl;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.RESSOURCE_VIDEO__URL, oldUrl, url));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLicence() {
		return licence;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLicence(String newLicence) {
		String oldLicence = licence;
		licence = newLicence;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.RESSOURCE_VIDEO__LICENCE, oldLicence, licence));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public StatutValidation getStatut() {
		return statut;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStatut(StatutValidation newStatut) {
		StatutValidation oldStatut = statut;
		statut = newStatut == null ? STATUT_EDEFAULT : newStatut;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.RESSOURCE_VIDEO__STATUT, oldStatut, statut));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case SignaconnectPackage.RESSOURCE_VIDEO__URL:
				return getUrl();
			case SignaconnectPackage.RESSOURCE_VIDEO__LICENCE:
				return getLicence();
			case SignaconnectPackage.RESSOURCE_VIDEO__STATUT:
				return getStatut();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case SignaconnectPackage.RESSOURCE_VIDEO__URL:
				setUrl((String)newValue);
				return;
			case SignaconnectPackage.RESSOURCE_VIDEO__LICENCE:
				setLicence((String)newValue);
				return;
			case SignaconnectPackage.RESSOURCE_VIDEO__STATUT:
				setStatut((StatutValidation)newValue);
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
			case SignaconnectPackage.RESSOURCE_VIDEO__URL:
				setUrl(URL_EDEFAULT);
				return;
			case SignaconnectPackage.RESSOURCE_VIDEO__LICENCE:
				setLicence(LICENCE_EDEFAULT);
				return;
			case SignaconnectPackage.RESSOURCE_VIDEO__STATUT:
				setStatut(STATUT_EDEFAULT);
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
			case SignaconnectPackage.RESSOURCE_VIDEO__URL:
				return URL_EDEFAULT == null ? url != null : !URL_EDEFAULT.equals(url);
			case SignaconnectPackage.RESSOURCE_VIDEO__LICENCE:
				return LICENCE_EDEFAULT == null ? licence != null : !LICENCE_EDEFAULT.equals(licence);
			case SignaconnectPackage.RESSOURCE_VIDEO__STATUT:
				return statut != STATUT_EDEFAULT;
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
		result.append(" (url: ");
		result.append(url);
		result.append(", licence: ");
		result.append(licence);
		result.append(", statut: ");
		result.append(statut);
		result.append(')');
		return result.toString();
	}

} //RessourceVideoImpl
