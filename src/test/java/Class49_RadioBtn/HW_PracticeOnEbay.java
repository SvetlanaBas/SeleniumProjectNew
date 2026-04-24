package Class49_RadioBtn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class HW_PracticeOnEbay {
    static void main() {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000)); //--> dynamic wait
        driver.get("https://www.ebay.co.uk/");

        WebElement advanceBtn = driver.findElement(By.xpath("//a[@class=\"gh-search-button__advanced-link\"]"));
        advanceBtn.click();

        WebElement keywords = driver.findElement(By.id("_nkw"));
        keywords.sendKeys("books");

        WebElement dropDown1 = driver.findElement(By.name("_in_kw"));
        Select select1 = new Select(dropDown1);
        select1.selectByIndex(3);

        WebElement exclwords = driver.findElement(By.id("_ex_kw"));
        exclwords.sendKeys("Harry Potter");

        WebElement dropDown2 = driver.findElement(By.id("s0-1-20-4[0]-7[3]-_sacat"));
        Select select2 = new Select(dropDown2);
        select2.selectByValue("267");

        WebElement titleBtn = driver.findElement(By.id("s0-1-20-5[1]-[0]-LH_TitleDesc"));
        System.out.println(titleBtn.isSelected());
        titleBtn.click();
        System.out.println(titleBtn.isSelected());


        WebElement priceFrom = driver.findElement(By.id("s0-1-20-5[2]-@range-comp[]-@range-textbox[]-textbox"));
        priceFrom.sendKeys("10");

        WebElement priceTo = driver.findElement(By.id("s0-1-20-5[2]-@range-comp[]-@range-textbox[]_1-textbox"));
        priceTo.sendKeys("100");

        WebElement buyForm = driver.findElement(By.xpath("//input[@value=\"LH_BIN\"]"));
        buyForm.click();

        WebElement cond = driver.findElement(By.xpath("//input[@value=\"LH_ItemCondition\"]"));
        cond.click();


        WebElement freeRet = driver.findElement(By.xpath("//input[@id=\"s0-1-20-5[5]-[0]-LH_FR\"]"));
        freeRet.click();

        WebElement deals = driver.findElement(By.xpath("//input[@id = \"s0-1-20-5[5]-[3]-LH_Savings\"]"));
        deals.click();


        WebElement dropDown3 = driver.findElement(By.xpath("//select[@id = \"s0-1-20-5[5]-3[@field[]]-1[0]-_ftrt\"]"));
        Select select3 = new Select(dropDown3);
        select3.selectByValue("903");

        WebElement dropDown4 = driver.findElement(By.xpath("//select[@id= \"s0-1-20-5[5]-3[@field[]]-1[1]-_ftrv\"]"));
        Select select4 = new Select(dropDown4);
        select4.selectByVisibleText("5 days");


        WebElement numOfBidsMin = driver.findElement(By.xpath("//input[@id=\"s0-1-20-5[5]-@range-comp[]-@range-textbox[]-textbox\"]"));
        numOfBidsMin.sendKeys("1");

        WebElement numOfBidsMax = driver.findElement(By.xpath("//input[@id=\"s0-1-20-5[5]-@range-comp[]-@range-textbox[]_1-textbox\"]"));
        numOfBidsMax.sendKeys("10");


        WebElement multipleItemsFrom = driver.findElement(By.xpath("//input[@id=\"s0-1-20-5[5]-@range-comp[]_1-@range-textbox[]-textbox\"]"));
        multipleItemsFrom.sendKeys("1");

        WebElement multipleItemsTo = driver.findElement(By.xpath("//input[@id=\"s0-1-20-5[5]-@range-comp[]_1-@range-textbox[]_1-textbox\"]"));
        multipleItemsTo.sendKeys("15");

        WebElement freePost = driver.findElement(By.xpath("//input[@id=\"s0-1-20-5[6]-[0]-LH_FS\"]"));
        freePost.click();

        WebElement dropDown5 = driver.findElement(By.xpath("//select[@id=\"s0-1-20-6[7]-5[@field[]]-_salic\"]"));
        Select select5 = new Select(dropDown5);
        select5.selectByVisibleText("Canada");


        WebElement dropDown6 = driver.findElement(By.xpath("//select[@id=\"s0-1-20-7[8]-7[0[@adv-seller]]-_saslop\"]"));
        Select select6 = new Select(dropDown6);
        select6.selectByIndex(0);


        WebElement sellers = driver.findElement(By.id("s0-1-20-7[8]-_sasl"));
        sellers.sendKeys("Rowling");

        WebElement dropDown7 = driver.findElement(By.xpath("//select[@id=\"s0-1-20-8[9]-1[0]-_sop\"]"));
        Select select7 = new Select(dropDown7);
        select7.selectByIndex(8);

        WebElement dropDown8 = driver.findElement(By.xpath("//select[@id=\"s0-1-20-8[9]-1[1]-_dmd\"]"));
        Select select8 = new Select(dropDown8);
        select8.selectByVisibleText("Gallery view");

        WebElement dropDown9 = driver.findElement(By.xpath("//select[@id=\"s0-1-20-8[9]-1[2]-_ipg\"]"));
        Select select9 = new Select(dropDown9);
        select9.selectByVisibleText("120");

        WebElement searchBtn = driver.findElement(By.xpath("(//button[text()=\"Search\"])[2]"));
        searchBtn.click();

    }
}
