package Class45_LocatorStategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {
    static void main() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@id=\"gh-search-btn\"]")).click();
        Thread.sleep(2000);
        driver.quit();







    }
}
