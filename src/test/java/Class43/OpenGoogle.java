package Class43;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenGoogle {
    static void main() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize(); // open and maximize
        driver.get("https://www.google.com/"); // going to url


        // WebDriver -> Interface
        // ChromeDriver -> Implementation

    }
}
