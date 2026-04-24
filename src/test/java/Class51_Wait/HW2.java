package Class51_Wait;


/*
Open Website  https://www.tsbpa.texas.gov/php/fpl/frmlookup.php
Select state
Click on Submit Search
 */
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HW2 {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.tsbpa.texas.gov/php/fpl/frmlookup.php");

        WebElement dropDown3 = driver.findElement(By.id("frmstate"));
        Select select3 = new Select(dropDown3);
        select3.selectByVisibleText("Arizona");

        WebElement searchBtn = driver.findElement(By.xpath("//input[@value=\"Submit Search\"]"));
        searchBtn.click();
        driver.quit();
    }
}
