package mavenproject;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://automationbykrishna.com/");
        driver.manage().window().maximize();

        Set<String> allLinks = new HashSet<>();

        // Get all clickable elements dynamically
        List<WebElement> clickableElements = driver.findElements(By.xpath("//a"));

        for (int i = 0; i < clickableElements.size(); i++) {
            WebElement element = clickableElements.get(i);
            String text = element.getText().trim();
            String href = element.getAttribute("href");

            if (!text.isEmpty() && href != null) {
                allLinks.add(text + " -> " + href);
            }

            // If element is a dropdown trigger (has href='#' or similar), click it
            if (href != null && href.endsWith("#")) {
                try {
                    element.click();
                    Thread.sleep(1000); // wait for dropdown to expand

                    // Fetch new links inside expanded section
                    List<WebElement> newLinks = driver.findElements(By.xpath("//a"));
                    for (WebElement newLink : newLinks) {
                        String newText = newLink.getText().trim();
                        String newHref = newLink.getAttribute("href");
                        if (!newText.isEmpty() && newHref != null) {
                            allLinks.add(newText + " -> " + newHref);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Could not click: " + text);
                }
            }
        }

        // Print all collected links
        System.out.println("All Links on the Page:");
        for (String link : allLinks) {
            System.out.println(link);
        }

        driver.quit();
    }
}