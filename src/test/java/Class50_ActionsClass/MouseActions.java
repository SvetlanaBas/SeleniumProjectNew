package Class50_ActionsClass;


 //Hover to mouse

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MouseActions {
    static void main() {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));

        //1.Hover Mouse
        Actions actions = new Actions(driver);
        driver.get("https://www.ebay.co.uk/");

        WebElement homeBtn = driver.findElement(By.xpath(" //span[text()=\"Home\"]"));
        actions.moveToElement(homeBtn).build().perform(); //hovering the mouse

        WebElement dinningBtn = driver.findElement(By.linkText("Dining room"));
        dinningBtn.click();

        //2.Scroll

        for (int i = 0; i < 10; i++) {
            actions.pause(Duration.ofMillis(4000)).scrollByAmount(300,300).build().perform();
        }  // scroll down


        //3. Click


        actions.doubleClick().build().perform(); // double click
        actions.contextClick().build().perform(); //right click
        driver.quit();


    }
}
