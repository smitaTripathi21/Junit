package mavenproject;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverEx7 {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("http://automationbykrishna.com/");
        WebElement registration = driver.findElement(By.id("registration2"));
        registration.click();

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        WebElement user = driver.findElement(By.id("unameSignin"));
        if (user.isDisplayed() && user.isEnabled()) {
            user.sendKeys("Srishti");
        }

        // Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement userPwd = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("pwdSignin")));
        userPwd.sendKeys("Radhika");

        // Fluent wait
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(5))
                .ignoring(NoSuchElementException.class);

        WebElement element = fluentWait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                WebElement el = driver.findElement(By.id("fullName"));
                return el.isDisplayed() ? el : null;
            }
        });
        
        element.sendKeys("Srishti Raturi");
        driver.quit();
    }
}
