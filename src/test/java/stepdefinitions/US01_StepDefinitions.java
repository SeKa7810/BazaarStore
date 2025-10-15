package stepdefinitions;

import com.github.javafaker.Faker;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.AddUserPage;
import utilities.Driver;

public class US01_StepDefinitions {

    AddUserPage addUserPage;
    public static String fakeEmail;

    @When("enter email {string}")
    public void enter_email(String email) {
        addUserPage = new AddUserPage();
        fakeEmail = Faker.instance().internet().emailAddress();
        addUserPage.emailInput.sendKeys(fakeEmail);

    }

    @When("enter name {string}")
    public void enter_name(String name) {
        addUserPage = new AddUserPage();
        addUserPage.nameInput.sendKeys(name);
    }

    @When("enter password {string}")
    public void enter_password(String password) {
        addUserPage = new AddUserPage();
        addUserPage.passwordInput.sendKeys(password);
    }

    @When("enter password confirmation {string}")
    public void enter_password_confirmation(String passwordconfirmation) {
        addUserPage = new AddUserPage();
        addUserPage.confirmPasswordInput.sendKeys(passwordconfirmation);

    }

    @When("click on signUpButton")
    public void click_on_sign_up_button() {
        addUserPage = new AddUserPage();
        addUserPage.signUpButton.click();
    }

    @Then("assert that error message contains {string}")
    public void assertThatErrorMessageContains(String arg0) throws InterruptedException {
        Thread.sleep(3000);
        WebElement error = Driver.getDriver().findElement(By.xpath("//div[contains(@class, 'alert-danger')]//li"));
    }

    @When("enter invalid email {string}")
    public void enterInvalidEmail(String email) {
        addUserPage = new AddUserPage();
        addUserPage.emailInput.sendKeys(email);

    }
}
