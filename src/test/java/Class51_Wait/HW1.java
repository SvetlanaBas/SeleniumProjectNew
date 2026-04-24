package Class51_Wait;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HW1 {
    static void main() {
        String email = "basanov" + System.currentTimeMillis() + "@gmail.com";

        WebDriver driver = new ChromeDriver();

        try {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://www.minted.com/");

        Actions actions = new Actions(driver);
        for (int i = 0; i < 5; i++) {
            actions.pause(Duration.ofMillis(500)).scrollByAmount(300, 300).perform();
        }

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder=\"Email address\"]")));
        emailInput.sendKeys(email);

        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'20% off')]")));
        button.click();

        WebElement hearAboutDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//select[@name='babygate_discover']")));
        Select select2 = new Select(hearAboutDropdown);
        select2.selectByVisibleText("TikTok");

        WebElement shoppingDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//select[@name='babygate_intent']")));
        Select select3 = new Select(shoppingDropdown);
        select3.selectByVisibleText("Art");

        WebElement button2 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()=\"shop with 20% off\"]")));
        button2.click();

        WebElement promoCode = driver.findElement(By.xpath("//span[@class=\"coupon\"]"));
        wait.until(ExpectedConditions.visibilityOf(promoCode));
        System.out.println("Promo code: " + promoCode.getText());
        } catch (TimeoutException e) {
            System.out.println("Element not found: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
