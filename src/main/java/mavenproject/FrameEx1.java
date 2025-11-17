package mavenproject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("http://automationbykrishna.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.findElement(By.id("iframes")).click();
		//now from switching to frame we use switchTo().frame()
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='site1']")));
		driver.findElement(By.cssSelector(".navbar-toggler-icon")).click();
		//to get out in the main page we have defaultContent()
		driver.switchTo().defaultContent();
		driver.findElement(By.id("basicelements")).click();
		//if we have nested frames then to get out of that we use switchTo().parentFrame();
//		
		
	}

}
