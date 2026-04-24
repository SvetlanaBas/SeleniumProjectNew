package Class45_LocatorStategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HW1 {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys("email");

        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("password");

        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()=\"Log in\"]")).click();
        Thread.sleep(2000);

        driver.quit();

    }
}
