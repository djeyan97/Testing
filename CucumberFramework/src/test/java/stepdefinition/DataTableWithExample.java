package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DataTableWithExample {

WebDriver driver;

    @Given("the user is on the login site")
    public void the_user_is_on_the_login_site() {
        driver = new ChromeDriver();
        driver.get("https://testerbud.com/practice-login-form");
    }

    @When("the user enters {string} and {string}")
    public void theUserEntersUsernameAndPassword(String username, String password) {
        driver.findElement(By.id("formBasicEmail")).sendKeys(username);
        driver.findElement(By.id("formBasicPassword")).sendKeys(password);
    }


    @And("clicks login")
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



