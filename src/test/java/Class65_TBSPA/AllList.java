package Class65_TBSPA;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class AllList {
    static void main() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://portal.tsbpa.texas.gov/php/fpl/frmlookup.php");

        WebElement stateDropDown = driver.findElement(By.id("frmstate"));
        Select select = new Select(stateDropDown);

        List<WebElement> allStates = select.getOptions();

        for (int i = 1; i < allStates.size(); i++) {

            stateDropDown = driver.findElement(By.id("frmstate"));
            select = new Select(stateDropDown);

            String stateName = select.getOptions().get(i).getText();

            if (stateName.equalsIgnoreCase("Select a State")) {
                continue;
            }

            select.selectByVisibleText(stateName);

            WebElement submitBtn = driver.findElement(By.name("submit"));
            submitBtn.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@id='results']")));

            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='results']/tbody/tr"));

            int firmCount = 0;

            if (rows.size() == 1) {
                String rowText = rows.get(0).getText().trim().toLowerCase();

                if (rowText.contains("no records") || rowText.contains("no firm") || rowText.isEmpty()) {
                    firmCount = 0;
                } else {
                    firmCount = 1;
                }
            } else {
                firmCount = rows.size();
            }

            System.out.println(stateName + " - " + firmCount + " firm");

            driver.navigate().back();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("frmstate")));
        }

        driver.quit();
    }
}