package mavenproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverEx5 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
			WebDriver driver =new ChromeDriver();
//			driver.get("https://www.google.com");
//			WebElement textBox=driver.findElement(By.id("APjFqb"));
//			textBox.sendKeys("Selenium");
//			
			driver.get("http://automationbykrishna.com");
//			WebElement registration=driver.findElement(By.id("registration2"));
//			WebElement registration=driver.findElement(By.linkText("Registration"));
			WebElement registration=driver.findElement(By.partialLinkText("Regis"));
			
			registration.click();
			Thread.sleep(2000);
			WebElement user= driver.findElement(By.id("unameSignin"));
			user.sendKeys("Srishti");
			WebElement password= driver.findElement(By.id("pwdSignin"));
			password.sendKeys("root");
			
			
			
			WebElement name=driver.findElement(By.name("fName"));
			name.sendKeys("Srishti");
			driver.quit();
			//if we want to identify with the help of class, we can user By.className
		
	}

}
