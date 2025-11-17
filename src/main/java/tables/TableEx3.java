package tables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableEx3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

		driver.get("https://demoqa.com/webtables/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		JavascriptExecutor js = (JavascriptExecutor)driver;
//
		js.executeScript("arguments[0].scrollIntoView();",  driver.findElement(By.cssSelector(".rt-table")));


		WebElement rec=driver.findElement(By.xpath("//div[@class='rt-tbody']/div[@class='rt-tr-group']/div[@role='row']//div[text()='Compliance']//following-sibling::div/div/span[@id='edit-record-2']/child::node()"));
		rec.click();
		WebElement editSal=driver.findElement(By.id("salary"));
		editSal.clear();
		editSal.sendKeys("25000");
		
		WebElement submitBtn=driver.findElement(By.id("submit"));
		submitBtn.click();
		
//		JavascriptExecutor scrollUp=(JavascriptExecutor)driver;
//		scrollUp.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.id("addNewRecordButton")));
//		
	
	
		WebElement addBtn=driver.findElement(By.id("addNewRecordButton"));
		addBtn.click();
		
		driver.findElement(By.id("firstName")).sendKeys("Srishti");
		driver.findElement(By.id("lastName")).sendKeys("Raturi");
		driver.findElement(By.id("userEmail")).sendKeys("SrishtiRaturi@gmail.com");
		driver.findElement(By.id("age")).sendKeys("23");
		driver.findElement(By.id("salary")).sendKeys("24000");
		driver.findElement(By.id("department")).sendKeys("Teaching");
		driver.findElement(By.id("submit")).click();
		//now for verification
		
//		List<WebElement> records=driver.findElements(By.xpath("//div[@class='rt-tbody']/div[@class='rt-tr-group']/div[@role='row']"));
//		for(int i=1;i<records.size();i++) {
//			
//		}
	
	}

}
