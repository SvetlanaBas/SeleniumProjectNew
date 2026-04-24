package Class61_63_TBSPAProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class ArizonaStateDataEx {
    static void main() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://portal.tsbpa.texas.gov/php/fpl/frmlookup.php");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));

        int i =0;
        List<WebElement> listOfRows;

        do {

            WebElement state = driver.findElement(By.id("frmstate"));

            Select select = new Select(state);
            select.selectByVisibleText("Arizona");

            WebElement submitBtn = driver.findElement(By.name("submit"));
            submitBtn.click();

            Thread.sleep(Duration.ofSeconds(5));


          listOfRows = driver.findElements(By.xpath("//table[@id=\"results\"]/tbody/tr"));
            listOfRows.get(i).click();

//            listOfRows.size();

            List<WebElement> listOfData = driver.findElements(By.xpath("//table[@align=\"center\"]/tbody/tr/td[@colspan=\"2\"]"));

            for (WebElement data : listOfData) {
                System.out.print(data.getText() + " | ");
            }

            System.out.println();

            WebElement wCloseWindow = driver.findElement(By.xpath("//input[@type=\"submit\"]"));
            wCloseWindow.click();
            i++;

        }while(i <listOfRows.size());
        }
    }
