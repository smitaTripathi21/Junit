package mavenproject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			//expected variable values
			String fname="Srishti Raturi";
			String mail="SrishtiRaturi@gmail.com";
			String caddress="Talwade, Pune";
			String paddress="Clement town, Dehradun";
			
			WebDriver driver=new ChromeDriver();
			driver.get("http://demoqa.com/");
			driver.manage().window().maximize();
			WebElement cardElement=driver.findElement(By.xpath("//div[@class='card-body']"));
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("arguments[0].click();", cardElement);
			
			WebElement tbox=driver.findElement(By.xpath("//*[@id=\"item-0\"]"));
			tbox.click();
			
			WebElement fullName=driver.findElement(By.xpath("//*[@id=\"userName\"]"));
			if(fullName.isDisplayed() && fullName.isEnabled())
				fullName.sendKeys(fname);
			
			WebElement email=driver.findElement(By.id("userEmail"));
			email.sendKeys(mail);
			
			WebElement currentAddress=driver.findElement(By.xpath("//*[@id=\"currentAddress\"]"));
			currentAddress.sendKeys(caddress);
			
			WebElement permanentAddress=driver.findElement(By.xpath("//*[@id=\"permanentAddress\"]"));
			permanentAddress.sendKeys(paddress);
			
			WebElement submitted=driver.findElement(By.id("submit"));
			
//			submitted.click();
			js.executeScript("arguments[0].click()", submitted);
			
			WebElement name=driver.findElement(By.id("name"));
			
			String[] str=name.getText().split(":");
			
			if(fname.equalsIgnoreCase(str[1])) {
				System.out.println("Expected Values Matched");
			}
			else {
				System.out.println("Values not matched");
			}
			driver.quit();
	}

}
