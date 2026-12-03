/**
 */
package signaconnect.tests;

import junit.framework.TestCase;

import junit.textui.TestRunner;

import signaconnect.LangueSignes;
import signaconnect.SignaconnectFactory;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Langue Signes</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class LangueSignesTest extends TestCase {

	/**
	 * The fixture for this Langue Signes test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LangueSignes fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(LangueSignesTest.class);
	}

	/**
	 * Constructs a new Langue Signes test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LangueSignesTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Langue Signes test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(LangueSignes fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Langue Signes test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LangueSignes getFixture() {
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
		setFixture(SignaconnectFactory.eINSTANCE.createLangueSignes());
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

} //LangueSignesTest
