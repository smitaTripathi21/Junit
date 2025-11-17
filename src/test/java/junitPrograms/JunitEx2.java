package junitPrograms;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class JunitEx2 {
	
	@Test
	public void login() {
		System.out.println("Login method");
	}
	
	@Test
	public void Checkout() {
		System.out.println("Checkout method");
	}
	
	@Test
	public void registration() {
		System.out.println("Registration");
	}
	@Test
	public void paymentProcessed() {
		System.out.println("Payment processed");
	}
	
	

}
