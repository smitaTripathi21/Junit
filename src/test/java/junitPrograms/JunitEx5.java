package junitPrograms;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class JunitEx5 {
	@Test
	public void login() {
		String user="user1";
		String pwd="123";
		if(user.equals("user1")) {
//			assertTrue(true);
			assertTrue("Logged in Successfully",true);//coming from junit so won't print in console
//			System.out.println("Login Successfully");
		}
		else {
			assertFalse(false);
			System.out.println("Not Login in");
		}
	}
}
//assertions -?