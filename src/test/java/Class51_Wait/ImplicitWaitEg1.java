package Class51_Wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ImplicitWaitEg1 {
    static void main() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));
        driver.get("https://the-internet.herokuapp.com/dynamic_loading");

        WebElement example2 = driver.findElement(By.partialLinkText("Example 2"));
        example2.click();

        WebElement startBtn = driver.findElement(By.xpath("//button[text()=\"Start\"]"));
        startBtn.click();

        WebElement textOnWebsite = driver.findElement(By.xpath("//div[@id=\"finish\"]/h4"));
        System.out.println(textOnWebsite.getText());
    }
}
