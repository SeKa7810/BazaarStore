package stepdefinitions;

import io.cucumber.java.en.Then;
import pages.LoginPage;


public class US02_StepDefinitions {

    LoginPage loginPage;

    @Then("click on login button")
    public void click_on_login_button() {
        loginPage = new LoginPage();
        loginPage.loginButton.click();
    }

}

