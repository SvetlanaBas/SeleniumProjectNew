package Class60_JSExecutore_CaptureSS_FileUploadDow;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class JSExecutor {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://ebay.co.uk");
        driver.manage().window().maximize();    //maximize chrome
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));

        JavascriptExecutor js = (JavascriptExecutor) driver;


//
//        js.executeScript("window.scrollTo(0, document.body.scrollHeight);"); //to go down to bottom of the page
//
//
//        js.executeScript("document.body.style.zoom='50%'"); // to zoom out/zoom in


        WebElement searchBar = driver.findElement(By.id("gh-ac"));

        js.executeScript("arguments[0].style.border='3px solid yellow'", searchBar);

        WebElement declineCookies = driver.findElement(By.id("gdpr-banner-decline"));
        declineCookies.click();
    }
}
