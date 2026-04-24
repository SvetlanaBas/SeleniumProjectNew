package Class42;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {
    static void main(String[] args) {
        System.out.println("Hello");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize(); // open and maximize
        driver.get("https://www.google.com/"); // going to url


        // WebDriver -> Interface
        // ChromeDriver -> Implementation


    }
}
