package mavenproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverEx4 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromiumdriver().setup();
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--incognito","--start-maximized","--disable-popup-blocking");
		WebDriver driver=new ChromeDriver(option);
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.navigate().back();
		System.out.println("After clicking on back button: Tititle"+driver.getTitle());
		Thread.sleep(2000);
		driver.navigate().forward();
		System.out.println("After clicking on back button: Tititle"+driver.getTitle());
		Thread.sleep(2000);
		driver.navigate().refresh();
		System.out.println("After clicking on back button: Tititle"+driver.getTitle());
		
		driver.quit();
		
	}

}
