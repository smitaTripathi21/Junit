package junitPrograms;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

public class JunitEx3 {
	@BeforeClass
	public static void openBrowser() {
		System.out.println("Browser Opened");
	}
	@AfterClass
	public static void closeBrowser() {
		System.out.println("Browser Closed");
	}
	@Before
	public void login() {
		System.out.println("Login to Application");
	}
	
	@Test @Ignore
	public void selectProduct() {
		System.out.println("Product selected");
	}
	@After
	public void logout() {
		System.out.println("Logout from Application");
	}
	@Test
	public void checkout() {
		System.out.println("Checkout");
	}
	@Test
	public void updatingAddress() {
		System.out.println("Address");
	}
}
