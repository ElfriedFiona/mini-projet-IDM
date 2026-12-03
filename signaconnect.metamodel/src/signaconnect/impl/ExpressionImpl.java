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

import signaconnect.ElementExpression;
import signaconnect.Expression;
import signaconnect.SignaconnectPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Expression</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link signaconnect.impl.ExpressionImpl#getName <em>Name</em>}</li>
 *   <li>{@link signaconnect.impl.ExpressionImpl#getPhraseFrancaise <em>Phrase Francaise</em>}</li>
 *   <li>{@link signaconnect.impl.ExpressionImpl#getElements <em>Elements</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ExpressionImpl extends MinimalEObjectImpl.Container implements Expression {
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
	 * The default value of the '{@link #getPhraseFrancaise() <em>Phrase Francaise</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPhraseFrancaise()
	 * @generated
	 * @ordered
	 */
	protected static final String PHRASE_FRANCAISE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getPhraseFrancaise() <em>Phrase Francaise</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPhraseFrancaise()
	 * @generated
	 * @ordered
	 */
	protected String phraseFrancaise = PHRASE_FRANCAISE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getElements() <em>Elements</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getElements()
	 * @generated
	 * @ordered
	 */
	protected EList<ElementExpression> elements;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ExpressionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SignaconnectPackage.Literals.EXPRESSION;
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
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.EXPRESSION__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getPhraseFrancaise() {
		return phraseFrancaise;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPhraseFrancaise(String newPhraseFrancaise) {
		String oldPhraseFrancaise = phraseFrancaise;
		phraseFrancaise = newPhraseFrancaise;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SignaconnectPackage.EXPRESSION__PHRASE_FRANCAISE, oldPhraseFrancaise, phraseFrancaise));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ElementExpression> getElements() {
		if (elements == null) {
			elements = new EObjectContainmentEList<ElementExpression>(ElementExpression.class, this, SignaconnectPackage.EXPRESSION__ELEMENTS);
		}
		return elements;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case SignaconnectPackage.EXPRESSION__ELEMENTS:
				return ((InternalEList<?>)getElements()).basicRemove(otherEnd, msgs);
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
			case SignaconnectPackage.EXPRESSION__NAME:
				return getName();
			case SignaconnectPackage.EXPRESSION__PHRASE_FRANCAISE:
				return getPhraseFrancaise();
			case SignaconnectPackage.EXPRESSION__ELEMENTS:
				return getElements();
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
			case SignaconnectPackage.EXPRESSION__NAME:
				setName((String)newValue);
				return;
			case SignaconnectPackage.EXPRESSION__PHRASE_FRANCAISE:
				setPhraseFrancaise((String)newValue);
				return;
			case SignaconnectPackage.EXPRESSION__ELEMENTS:
				getElements().clear();
				getElements().addAll((Collection<? extends ElementExpression>)newValue);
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
			case SignaconnectPackage.EXPRESSION__NAME:
				setName(NAME_EDEFAULT);
				return;
			case SignaconnectPackage.EXPRESSION__PHRASE_FRANCAISE:
				setPhraseFrancaise(PHRASE_FRANCAISE_EDEFAULT);
				return;
			case SignaconnectPackage.EXPRESSION__ELEMENTS:
				getElements().clear();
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
			case SignaconnectPackage.EXPRESSION__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case SignaconnectPackage.EXPRESSION__PHRASE_FRANCAISE:
				return PHRASE_FRANCAISE_EDEFAULT == null ? phraseFrancaise != null : !PHRASE_FRANCAISE_EDEFAULT.equals(phraseFrancaise);
			case SignaconnectPackage.EXPRESSION__ELEMENTS:
				return elements != null && !elements.isEmpty();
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
		result.append(", phraseFrancaise: ");
		result.append(phraseFrancaise);
		result.append(')');
		return result.toString();
	}

} //ExpressionImpl
