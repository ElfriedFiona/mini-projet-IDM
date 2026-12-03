/**
 */
package signaconnect.tests;

import junit.framework.TestCase;

import junit.textui.TestRunner;

import signaconnect.SignaconnectFactory;
import signaconnect.Signe;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Signe</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class SigneTest extends TestCase {

	/**
	 * The fixture for this Signe test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Signe fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(SigneTest.class);
	}

	/**
	 * Constructs a new Signe test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SigneTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Signe test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(Signe fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Signe test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Signe getFixture() {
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
		setFixture(SignaconnectFactory.eINSTANCE.createSigne());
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

} //SigneTest
