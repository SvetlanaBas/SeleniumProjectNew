package Class45_LocatorStategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg2 {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.co.uk/");
        Thread.sleep(3000);
//        driver.findElement(By.id("gh-ac")).sendKeys("Laptop");
//        Thread.sleep(3000);
//        driver.findElement(By.className("gh-search-button__label")).click();


//         driver.findElement(By.linkText("Sign in")).click(); //Text should be under <a> "test" </a>
//        driver.findElement(By.partialLinkText("Sign")).click();
//        Thread.sleep(3000);

       // driver.findElement(By.xpath("//input[@id =\"gh-ac\"]")).sendKeys("laptop bag");

        driver.findElement(By.xpath("//li[@data-currenttabindex=\"1\"]/a/span")).click();

        Thread.sleep(3000);
        driver.quit();
    }
}
