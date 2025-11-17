package mavenproject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverEx3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromiumdriver().setup();
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--incognito","--start-maximized","--disable-popup-blocking");
		WebDriver driver=new ChromeDriver(option);
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", driver.findElement(By.id("tabButton")));
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getPageSource());
		if("DEMOQA".equalsIgnoreCase(driver.getTitle()))
			System.out.println("matched expected");
		else
			System.out.println("didn't match expected");
			
		driver.quit();
		}

}
