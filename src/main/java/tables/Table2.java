package tables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table2 {
	public static void main(String args[]) {
		WebDriver driver = new ChromeDriver();

		driver.get("http://cosmocode.io/automation-practice-webtable/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		JavascriptExecutor js = (JavascriptExecutor)driver;

		js.executeScript("arguments[0].scrollIntoView();",  driver.findElement(By.id("countries")));

		WebElement table=driver.findElement(By.id("countries"));
		List<WebElement> rows=driver.findElements(By.cssSelector("#countries tbody tr"));
		List<WebElement> cols=driver.findElements(By.cssSelector("#countries tbody tr td"));
		System.out.println("total rows: "+ rows.size());
		System.out.println("total columns: "+cols.size());
		
//		for(int i=1;i<rows.size();i++) {
//					WebElement rec=driver.findElement(By.xpath("//table[@id='countries']/tbody/tr["+i+"]/td[4]"));
//			if(rec.getText().equals("Euro")) {
//				WebElement chkbox=driver.findElement(By.xpath("//table[@id='countries']/tbody/tr["+i+"]/td[1]/input"));
//				chkbox.click();
//			}
//			
//			
////			
//		}
		
		
			List<WebElement> rec=driver.findElements(By.xpath("//table/tbody/tr/td[text()='Euro']//preceding-sibling::td/input"));
			
		for(int i=0;i<rec.size();i++) {
			
			rec.get(i).click();
		}
		
		
	}
}
