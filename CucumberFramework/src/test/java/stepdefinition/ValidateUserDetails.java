package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

public class ValidateUserDetails {

    @Given("the user enters a valid Email {string}")
    public void the_user_enters_a_valid_email(String string) {
        System.out.println("The user enters a valid Email: " + string);

    }
    @And("the user enters a valid phone number {long}")
    public void the_user_enters_a_valid_phone_number(long int1) {
        System.out.println("The user enters a valid phone number: " + int1);

    }
    @And("the user enters a valid PAN {string}")
    public void the_user_enters_a_valid_pan(String string) {
        System.out.println("The user enters a valid PAN: " + string);

    }

}
