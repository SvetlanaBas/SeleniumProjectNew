package Class45_LocatorStategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HW3 {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.co.uk/b/bn_1839171");

        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()=\"Paintings\"]")).click();
        Thread.sleep(2000);

        driver.quit();

    }
}
