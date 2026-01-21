package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginTest {

    WebDriver driver;

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        driver = new ChromeDriver();
        driver.get("https://testerbud.com/practice-login-form");
    }

    @When("the user enters a valid username")
    public void theUserEntersAValidUsername() {
        WebElement userName = driver.findElement(By.id("formBasicEmail"));
        userName.sendKeys("user@premiumbank.com");
    }

    @And("the user enters a valid password")
    public void theUserEntersAValidPassword() throws InterruptedException {
        WebElement password = driver.findElement(By.id("formBasicPassword"));
        password.sendKeys("Bank@123");
        Thread.sleep(3000);
    }

    @And("clicks the login button")
    public void clicksTheLoginButton() {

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

    @Then("the user should be redirected to the dashboard")
    public void theUserShouldBeRedirectedToTheDashboard() {
       String message = driver.findElement(By.xpath("//*[@id=\"root\"]/div[3]/div[1]/div/div/div/div[3]")).getText();
        System.out.println(message);
    }

    }




