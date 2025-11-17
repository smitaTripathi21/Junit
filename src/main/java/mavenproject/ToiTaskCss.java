package mavenproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToiTaskCss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

        driver.get("http://timesofindia.indiatimes.com/");
		WebElement headline = driver.findElement(By.cssSelector("section.I1dVQ > ul > li:first-child div[data-type='in_view'] div.CRKrj.style_change.edCAE"));
		System.out.println(headline.getText());
	}

}
