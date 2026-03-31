package testScript;

import org.testng.annotations.Test;

public class TestNG {

	@Test
	public void login() {
	System.out.println("login done");	
	}
	
	@Test
	public void vetUP() {	
	System.out.println("tier setUP");	
	}
	
	@Test
	public void uierDown() {
		System.out.println("tier down");
	}
	
	@Test(priority =1, dependsOnMethods = {"vetUP","uierDown"})
	public void quit() {
		System.out.println("quit");
	}
	
	
	
	
	
	
	
	
}
