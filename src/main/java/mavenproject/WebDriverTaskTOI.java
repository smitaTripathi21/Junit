package mavenproject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverTaskTOI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
//		driver.get("https://timesofindia.indiatimes.com/");
//		
//		WebElement links=driver.findElement(By.xpath("@class=\"contentwrapper  \"]//li[2]"));
//		String str=links.getText();
//		System.out.println(str);
		
		driver.get("https://demoqa.com/");
		List<WebElement> allElements=driver.findElements(By.xpath("//div[@class=\"card-body\"]/h5"));
		for(WebElement ele: allElements){
			System.out.println(ele.getText());
		}
		
		driver.quit();
	}

}
