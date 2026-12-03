/**
 */
package signaconnect.tests;

import junit.framework.TestCase;

import junit.textui.TestRunner;

import signaconnect.Categorie;
import signaconnect.SignaconnectFactory;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Categorie</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class CategorieTest extends TestCase {

	/**
	 * The fixture for this Categorie test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Categorie fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(CategorieTest.class);
	}

	/**
	 * Constructs a new Categorie test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CategorieTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Categorie test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(Categorie fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Categorie test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Categorie getFixture() {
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
		setFixture(SignaconnectFactory.eINSTANCE.createCategorie());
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

} //CategorieTest
