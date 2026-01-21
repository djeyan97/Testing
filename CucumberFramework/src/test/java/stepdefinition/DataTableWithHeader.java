package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class DataTableWithHeader {

    WebDriver driver;

    @Given("the user is on login site")
    public void the_user_is_on_login_site() {
        driver = new ChromeDriver();
        driver.get("https://testerbud.com/practice-login-form");
    }
    @When("the user enters his\\/her valid username and password")
    public void the_user_enters_his_her_valid_username_and_password(io.cucumber.datatable.DataTable dataTable) {
      List<Map<String,String>> key = dataTable.asMaps(String.class, String.class);
      String Username = key.get(0).get("Username");
      String Password = key.get(0).get("Password");

      driver.findElement(By.id("formBasicEmail")).sendKeys(Username);
      driver.findElement(By.id("formBasicPassword")).sendKeys(Password);

    }

    @And("clicks login.")
    public void clicks_login() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By loginBtn = By.xpath("/html/body/div/div[3]/div[1]/div/div/div/form/button");

        // Wait for button visibility
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(loginBtn));

        // Scroll the button into view centered
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);

        // Wait for button to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(button));

        try {
            // Try normal click
            button.click();
        } catch (ElementClickInterceptedException e) {
            // If intercepted, fallback to Javascript click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        }
    }

}
