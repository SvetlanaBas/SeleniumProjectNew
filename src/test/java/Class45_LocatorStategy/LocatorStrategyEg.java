package Class45_LocatorStategy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorStrategyEg {
    static void main() throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
        driver.findElement(By.name("username")).sendKeys("Admin");
        Thread.sleep(3000);
        driver.findElement(By.name("password")).sendKeys("admin123");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
       // driver.findElement(By.name("oxd-button oxd-button--medium oxd-button--main orangehrm-login-button")).click();

        driver.quit();
    }
}
