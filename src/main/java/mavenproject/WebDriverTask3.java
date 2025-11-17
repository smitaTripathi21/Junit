package mavenproject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverTask3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("http://automationbykrishna.com/");
		List<WebElement> allElements=driver.findElements(By.xpath("//a"));
		for(WebElement ele: allElements){
			System.out.println(ele.getAttribute("innerText")+ " "+ ele.getAttribute("href"));
		}
		
//		driver.quit();
	}

}