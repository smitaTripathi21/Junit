package mavenproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
public class WebDriverEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriverManager.chromedriver().setup();
		ChromeOptions option=new ChromeOptions();
//		option.addArguments("--headless");
		option.addArguments("--incognito");
		option.addArguments("--start-maximized");
		option.addArguments("--disable-popup-blocking");
		WebDriver driver =new ChromeDriver(option);
		driver.get("https://www.google.com");
		
//		WebDriver driver1=new ChromeDriver(option);
//		driver1.get("https://www.google.com");
		driver.manage().window().maximize();
		driver.close();
		driver.quit();
		//what is the difference between close and quit
		
		
	}

}
