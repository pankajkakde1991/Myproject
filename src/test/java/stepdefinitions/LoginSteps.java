package stepdefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import base.BaseTest;

public class LoginSteps extends BaseTest {

    LoginPage loginPage;

    @Given("User is on login page")
    public void user_is_on_login_page() {
        loginPage = new LoginPage(driver);
    }

    @When("User enters valid credentials")
    public void user_enters_valid_credentials() {
        loginPage.login(prop.getProperty("username"),
                prop.getProperty("password"));
    }

    @Then("User should see dashboard")
    public void user_should_see_dashboard() {
        System.out.println("Login Successful");
    }
}
