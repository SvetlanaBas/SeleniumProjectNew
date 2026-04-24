package Class58_iFrameAndMultipleWindowHandles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class MultipleWindowHandled {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.salesforce.com/in/?ir=1");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebElement startFreeTrial = driver.findElement(By.xpath("//p[@class=\"notification__text\"]"));
        startFreeTrial.click();

//        System.out.println(driver.getWindowHandles());//window original ID

       String originalWindowID = driver.getWindowHandle(); //getting original window ID
        Set <String> listWindowIDs = driver.getWindowHandles(); //getting All window IDs

        for (String newWindowID : listWindowIDs){
            if(!originalWindowID.equals(newWindowID)) {
                driver.switchTo().window(newWindowID);

            }
        }

        WebElement firstName = driver.findElement(By.xpath("//input[contains(@id, 'UserFirstName')]"));
        firstName.sendKeys("Svetlana");


        WebElement lastName = driver.findElement(By.xpath("//input[contains(@id, 'UserLastName')]"));
        lastName.sendKeys("Basanova");


        WebElement jobTitle = driver.findElement(By.xpath("//input[contains(@id, 'UserTitle')]"));
        jobTitle.sendKeys("QA");


        WebElement nextBtn = driver.findElement(By.xpath(" //span[text() ='Next']"));
        nextBtn.click();


    }
}
