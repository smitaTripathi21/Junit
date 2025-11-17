package junitPrograms;

import org.junit.Test;

public class JunitEx1 {

	@Test
	public void m1() {
		System.out.println("M1 method");
	}
	//whatever functions we want to test just put @Test annotation above that method and that method will be run
	@Test
	public void m2() {
		System.out.println("M2 method");
		throw new RuntimeException();
	}
	@Test
	public void m3() {
		int a=10;
		int b=0;
		System.out.println(a/b);
	}

}
//Annotations
