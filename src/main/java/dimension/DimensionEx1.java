package dimension;

import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DimensionEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.get("http://automationbykrishna.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Dimension dim=driver.manage().window().getSize();
		System.out.println("Height: "+dim.getHeight());
		System.out.println("width: "+dim.getWidth());
		driver.manage().window().setSize(new Dimension(400,899));
//		driver.quit();
	}

}
