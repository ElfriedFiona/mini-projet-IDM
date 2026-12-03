/**
 */
package signaconnect.tests;

import junit.framework.TestCase;

import junit.textui.TestRunner;

import signaconnect.RessourceVideo;
import signaconnect.SignaconnectFactory;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Ressource Video</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class RessourceVideoTest extends TestCase {

	/**
	 * The fixture for this Ressource Video test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RessourceVideo fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(RessourceVideoTest.class);
	}

	/**
	 * Constructs a new Ressource Video test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RessourceVideoTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Ressource Video test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(RessourceVideo fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Ressource Video test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RessourceVideo getFixture() {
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
		setFixture(SignaconnectFactory.eINSTANCE.createRessourceVideo());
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

} //RessourceVideoTest
