package seleniumq3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumQ3 {

    public static void main(String[] args) throws InterruptedException {

        // 1) Tell Selenium where ChromeDriver is located
        System.setProperty("webdriver.chrome.driver", "C:\\DRIVERS\\chromedriver\\chromedriver.exe");

        // 2) Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // 3) Open Wikipedia
        driver.get("https://www.wikipedia.org/");
        driver.manage().window().maximize();

        System.out.println("Title: " + driver.getTitle());

        // 4) Locate search box
        WebElement searchBox = driver.findElement(By.id("searchInput"));
        searchBox.sendKeys("Selenium (software)");

        // 5) Click search button
        WebElement searchButton = driver.findElement(By.xpath("//button[@type='submit']"));
        searchButton.click();

        // Wait for the page to load (3 seconds)
        Thread.sleep(3000);

        // 6) Print result page title
        System.out.println("Result Title: " + driver.getTitle());

        // 7) Check if the article heading is visible
        WebElement heading = driver.findElement(By.id("firstHeading"));
        System.out.println("Heading Visible: " + heading.isDisplayed());

        // 8) Close the browser
        driver.quit();
    }
}
