package Class50_ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DragAndDrop {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));

        Actions actions = new Actions(driver);

        WebElement from1 = driver.findElement(By.xpath("//a[text()=\" BANK \"]"));
        WebElement to1 = driver.findElement(By.id("bank"));
        actions.dragAndDrop(from1, to1).build().perform();

        WebElement from2 = driver.findElement(By.xpath("//a[text()=\" SALES \"]"));
        WebElement to2 = driver.findElement(By.id("loan"));
        actions.dragAndDrop(from2, to2).build().perform();

        WebElement from3 = driver.findElement(By.xpath("//a[text()=\" 5000 \"]"));
        WebElement to3 = driver.findElement(By.id("amt7"));
        actions.dragAndDrop(from3, to3).build().perform();

        WebElement from4 = driver.findElement(By.xpath("//a[text()=\" 5000\"]"));
        WebElement to4 = driver.findElement(By.id("amt8"));
        actions.dragAndDrop(from4, to4).build().perform();
    }
}
