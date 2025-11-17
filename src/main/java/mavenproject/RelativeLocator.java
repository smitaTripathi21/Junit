package mavenproject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class RelativeLocator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

        driver.get("http://automationbykrishna.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.id("registration2")).click();
        
        WebElement ele=driver.findElement(By.id("fullName"));
        WebElement aboveEle=driver.findElement(with(By.tagName("p")).above(ele));
        System.out.println(aboveEle.getText());
        
        WebElement belowEle=driver.findElement(with(By.tagName("input")).below(ele));
        System.out.println(belowEle.getAttribute("placeHolder"));
        
        WebElement leftEle=driver.findElement(with(By.tagName("input")).toLeftOf(belowEle));
        System.out.println(leftEle.getAttribute("placeHolder"));

        WebElement rightEle=driver.findElement(with(By.tagName("input")).toRightOf(ele));
        System.out.println(rightEle.getAttribute("placeHolder"));
//
        WebElement nearEle=driver.findElement(with(By.tagName("input")).near(ele));
        System.out.println(nearEle.getAttribute("placeHolder"));

        driver.quit();
        
	}

}
