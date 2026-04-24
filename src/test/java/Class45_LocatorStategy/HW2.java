package Class45_LocatorStategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HW2 {
    static void main() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.linkedin.com/checkpoint/rm/sign-in-another-account?fromSignIn=true&trk=guest_homepage-basic_nav-header-signin");
        Thread.sleep(2000);
        driver.findElement(By.xpath(" //input[@id=\"username\"]")).sendKeys("username");

        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys("password");

        Thread.sleep(2000);
        driver.findElement(By.xpath(" //button[@type=\"submit\"]")).click();
        Thread.sleep(2000);
        driver.quit();

    }
}
