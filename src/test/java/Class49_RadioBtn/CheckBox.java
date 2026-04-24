package Class49_RadioBtn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CheckBox {
    static void main() {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000)); //--> dynamic wait
        driver.get("https://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");


        //Checkbox
        WebElement opt1Btn = driver.findElement(By.xpath("//input[@value=\"option-1\"]"));
        System.out.println(opt1Btn.isSelected()); //false
        opt1Btn.click();
        System.out.println(opt1Btn.isSelected()); //true

        WebElement opt2Btn = driver.findElement(By.xpath("//input[@value=\"option-2\"]"));
        System.out.println(opt2Btn.isSelected()); //false
        opt2Btn.click();
        System.out.println(opt2Btn.isSelected()); //true

        WebElement opt3Btn = driver.findElement(By.xpath("//input[@value=\"option-3\"]"));
        if (opt3Btn.isSelected()) {
            opt3Btn.click();
        }
    }
}

