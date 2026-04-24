package Class48_XpathFunctionsAndRelations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class EbayEg {
    static void main() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000)); //--> dynamic wait
        driver.get("https://www.ebay.co.uk/");


        Thread.sleep(5000); // static wait

        WebElement advanceBtn = driver.findElement(By.xpath("//a[@class=\"gh-search-button__advanced-link\"]"));
        advanceBtn.click();
        Thread.sleep(5000);

        WebElement searchBtn= driver.findElement(By.xpath("//button[@class=\"btn btn--primary\"]"));
        searchBtn.click();

        Thread.sleep(5000);
        WebElement painting = driver.findElement(By.xpath("//span[text()=\"Paintings\"]"));
        painting.click();


        WebElement wallArt = driver.findElement(By.xpath("//span[text()=\"Wall art\"]"));
        wallArt.click();
   ;

       WebElement firstProductLink = driver.findElement(By.xpath("//img[@alt=\"The Strokes Music Album Poster / A5 A4 A3 Unframed The Full Collection - Image 1 of 4\"]"));
       firstProductLink.click();


        String originalWindowID = driver.getWindowHandle();
        Set<String> listOfWindowIDs = driver.getWindowHandles();
        for (String newWindowID : listOfWindowIDs) {
            if (!originalWindowID.equals(newWindowID)) {
                driver.switchTo().window(newWindowID);
            }
        }

        WebElement sellerInfo = driver.findElement(By.xpath("//span[@class=\"ux-textspans ux-textspans--DEFAULT\"]"));
        sellerInfo.click();


        WebElement phoneNumber = driver.findElement(By.xpath("//span[text()=\"+44 7961655459\"]"));
        System.out.println(phoneNumber.getText());

        //span[text()="Phone"]/../following-sibling::div[1]/span

        WebElement email = driver.findElement(By.xpath("  //span[text()=\"kgprintboutique@outlook.com\"]"));
        System.out.println(email.getText());




//        driver.quit();
    }
}
