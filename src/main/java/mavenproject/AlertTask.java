package mavenproject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertTask {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("http://automationbykrishna.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.findElement(By.id("basicelements")).click();
		WebElement btn=driver.findElement(By.id("javascriptPromp"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scroll(0,550);");
		btn.click();
		
		Alert alert = driver.switchTo().alert();
		Thread.sleep(3000);
		alert.sendKeys("Srishti");
		alert.accept();
	}

}
