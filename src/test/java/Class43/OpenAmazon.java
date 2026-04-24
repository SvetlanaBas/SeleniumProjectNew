package Class43;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenAmazon {
    static void main() throws InterruptedException {  // exception handling


        //Open Amazon
        WebDriver driver = new ChromeDriver();  // getting driver
        driver.manage().window().maximize(); // open and maximize chrom
        driver.get("https://www.amazon.com"); // get the URL

        Thread.sleep(3000);// wait for 3 sec


        //driver.close(); // will close the current tab
        driver.quit(); // will close all the tab



    }
}

