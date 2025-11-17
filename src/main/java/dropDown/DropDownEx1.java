package dropDown;
 
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
 
public class DropDownEx1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://automationbykrishna.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.findElement(By.id("basicelements")).click();
		WebElement drop = driver.findElement(By.xpath("//select[@class='form-control m-bot15']"));
		Select sel = new Select(drop);
//		sel.selectByIndex(2);
//		sel.selectByVisibleText("5");
		//sel.deselectByValue("2");

		List<WebElement> allOptions = sel.getOptions();

		if (sel.isMultiple()) {
		    for (int i = 0; i < allOptions.size(); i++) {
		        sel.selectByIndex(i);
		    }
		} else {
		    System.out.println("Dropdown does not support multiple selections.");
		}

	
	}
}