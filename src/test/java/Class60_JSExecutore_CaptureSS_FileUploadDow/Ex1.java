package Class60_JSExecutore_CaptureSS_FileUploadDow;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ex1 {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.globalsqa.com/demo-site/datepicker/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));

        WebElement iFrame = driver.findElement(By.xpath("//div[@class=\"attention closable\"]/a[@class=\"close_img\"]/../following-sibling::p/iframe[@class=\"demo-frame\"]"));
        driver.switchTo().frame(iFrame);

        WebElement datePicker = driver.findElement(By.id("datepicker"));
        datePicker.sendKeys("06/26/2026");

        Thread.sleep(Duration.ofSeconds(3));



//        WebDriver driver = new ChromeDriver();
//        driver.get("https://www.globalsqa.com/demo-site/datepicker/");
//        driver.manage().window().maximize();
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//// switch to the first datepicker demo iframe
//        WebElement frame = wait.until(ExpectedConditions.presenceOfElementLocated(
//                By.xpath("(//iframe[contains(@src,'datepicker')])[1]")
//        ));
//        driver.switchTo().frame(frame);
//
//// open datepicker
//        WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("datepicker")));
//        dateInput.click();
//
//// move month until August appears
//        while (true) {
//            WebElement month = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                    By.className("ui-datepicker-month")
//            ));
//
//            if (month.getText().equals("August")) {
//                break;
//            }
//
//            WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//a[@data-handler='next']")
//            ));
//            nextButton.click();
//        }
//
//// click day 26
//        WebElement day26 = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//a[text()='26']")
//        ));
//        day26.click();

    }
}