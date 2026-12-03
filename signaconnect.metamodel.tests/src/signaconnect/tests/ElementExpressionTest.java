/**
 */
package signaconnect.tests;

import junit.framework.TestCase;

import junit.textui.TestRunner;

import signaconnect.ElementExpression;
import signaconnect.SignaconnectFactory;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Element Expression</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class ElementExpressionTest extends TestCase {

	/**
	 * The fixture for this Element Expression test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ElementExpression fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(ElementExpressionTest.class);
	}

	/**
	 * Constructs a new Element Expression test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ElementExpressionTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Element Expression test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(ElementExpression fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Element Expression test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ElementExpression getFixture() {
		return fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(SignaconnectFactory.eINSTANCE.createElementExpression());
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#tearDown()
	 * @generated
	 */
	@Override
	protected void tearDown() throws Exception {
		setFixture(null);
	}

} //ElementExpressionTest
