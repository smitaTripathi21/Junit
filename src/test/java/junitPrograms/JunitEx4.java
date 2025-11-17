package junitPrograms;

import org.junit.Test;

public class JunitEx4 {
	//timeout helps in only running this function for 10 millisec here which is why
	//the num can't be printed till 10
	@Test(timeout=10)
	public void printNumbers() {
		for(int i=0;i<=20000;i++)
			System.out.println(i);
	}
	
}
