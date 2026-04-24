package Class51_Wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWaitEg1 {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));  //explicit wait


        driver.get("https://the-internet.herokuapp.com/dynamic_loading");

        WebElement example2 = driver.findElement(By.partialLinkText("Example 1"));
        example2.click();

        WebElement startBtn = driver.findElement(By.xpath("//button[text()=\"Start\"]"));
        startBtn.click();

        WebElement textOnWebsite = driver.findElement(By.xpath("//div[@id=\"finish\"]/h4"));



        wait.until(ExpectedConditions.visibilityOf(textOnWebsite)); //Explicit Wait

        System.out.println(textOnWebsite.getText());
    }
}
