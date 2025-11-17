package dimension;

import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PointEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.get("http://automationbykrishna.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		//to move browser window from one location to another, by default remains left side
		Point point=driver.manage().window().getPosition();
		System.out.println("org Point x"+point.getX());
		System.out.println("org Point y"+point.getY());
		driver.manage().window().setPosition(new Point(100,100));
		Point p=driver.manage().window().getPosition();
		
		System.out.println("new Point x"+p.getX());
		System.out.println("new Point y"+p.getY());
//		driver.quit();
	}

}
