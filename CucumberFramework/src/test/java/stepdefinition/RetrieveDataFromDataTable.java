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

public class RetrieveDataFromDataTable {

    WebDriver driver;

    @Given("the user is on login")
    public void the_user_is_on_login() {
        driver = new ChromeDriver();
        driver.get("https://testerbud.com/practice-login-form");
    }
    @When("the user enters valid username and password")
    public void the_user_enters_valid_username_and_password(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {

        List<List<String>> Credentials = dataTable.asLists(String.class);
        String Username = Credentials.get(0).get(0);
        String Password = Credentials.get(0).get(1);
        driver.findElement(By.id("formBasicEmail")).sendKeys(Username);
        driver.findElement(By.id("formBasicPassword")).sendKeys(Password);
        Thread.sleep(3000);
    }
    @And("click the login button")
    public void click_the_login_button() {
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
