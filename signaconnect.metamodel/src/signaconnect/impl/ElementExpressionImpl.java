/**
 */
package signaconnect.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import signaconnect.ElementExpression;
import signaconnect.SignaconnectPackage;
import signaconnect.Signe;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Element Expression</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.impl.ElementExpressionImpl#getOrdre <em>Ordre</em>}</li>
 *   <li>{@link signaconnect.impl.ElementExpressionImpl#getSigne <em>Signe</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ElementExpressionImpl extends MinimalEObjectImpl.Container implements ElementExpression {
	/**
	 * The default value of the '{@link #getOrdre() <em>Ordre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrdre()
	 * @generated
	 * @ordered
	 */
	protected static final int ORDRE_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getOrdre() <em>Ordre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrdre()
	 * @generated
	 * @ordered
	 */
	protected int ordre = ORDRE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getSigne() <em>Signe</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSigne()
	 * @generated
	 * @ordered
	 */
	protected Signe signe;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ElementExpressionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SignaconnectPackage.Literals.ELEMENT_EXPRESSION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getOrdre() {
		return ordre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOrdre(int newOrdre) {
		int oldOrdre = ordre;
		ordre = newOrdre;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.ELEMENT_EXPRESSION__ORDRE, oldOrdre, ordre));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Signe getSigne() {
		if (signe != null && signe.eIsProxy()) {
			InternalEObject oldSigne = (InternalEObject)signe;
			signe = (Signe)eResolveProxy(oldSigne);
			if (signe != oldSigne) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SignaconnectPackage.ELEMENT_EXPRESSION__SIGNE, oldSigne, signe));
			}
		}
		return signe;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Signe basicGetSigne() {
		return signe;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSigne(Signe newSigne) {
		Signe oldSigne = signe;
		signe = newSigne;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.ELEMENT_EXPRESSION__SIGNE, oldSigne, signe));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case SignaconnectPackage.ELEMENT_EXPRESSION__ORDRE:
				return getOrdre();
			case SignaconnectPackage.ELEMENT_EXPRESSION__SIGNE:
				if (resolve) return getSigne();
				return basicGetSigne();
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
			case SignaconnectPackage.ELEMENT_EXPRESSION__ORDRE:
				setOrdre((Integer)newValue);
				return;
			case SignaconnectPackage.ELEMENT_EXPRESSION__SIGNE:
				setSigne((Signe)newValue);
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
			case SignaconnectPackage.ELEMENT_EXPRESSION__ORDRE:
				setOrdre(ORDRE_EDEFAULT);
				return;
			case SignaconnectPackage.ELEMENT_EXPRESSION__SIGNE:
				setSigne((Signe)null);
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
			case SignaconnectPackage.ELEMENT_EXPRESSION__ORDRE:
				return ordre != ORDRE_EDEFAULT;
			case SignaconnectPackage.ELEMENT_EXPRESSION__SIGNE:
				return signe != null;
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
		result.append(" (ordre: ");
		result.append(ordre);
		result.append(')');
		return result.toString();
	}

} //ElementExpressionImpl
