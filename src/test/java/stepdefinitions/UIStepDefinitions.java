package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;
import pages.LoginPage;
import utilities.ConfigReader;
import utilities.Driver;

public class UIStepDefinitions {

    LoginPage loginPage;

    @Given("user goes to loginpage")
    public void user_goes_to_loginpage() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
    }

    @When("user enter valid credential")
    public void userEnterValidCredential() {
        loginPage = new LoginPage();
        loginPage.emailInput.sendKeys(ConfigReader.getProperty("email"));
        loginPage.passwordInput.sendKeys(ConfigReader.getProperty("password")+ Keys.ENTER);

    }


    @And("close browser")
    public void closeBrowser() {
        Driver.closeDriver();
    }

    @When("click on sign up")
    public void clickOnSignUp() {
        loginPage = new LoginPage();
        loginPage.signup.click();
    }
}
