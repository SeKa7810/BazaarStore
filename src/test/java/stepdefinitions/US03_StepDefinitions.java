package stepdefinitions;

import io.cucumber.java.en.Then;
import pages.LogoutPage;

public class US03_StepDefinitions {

    LogoutPage logoutPage;


    @Then("click userIcon button")
    public void clickUserIconButton() {
        logoutPage = new LogoutPage();
        logoutPage.userIcon.click();
    }

    @Then("click on logout button")
    public void clickOnLogoutButton() {
        logoutPage = new LogoutPage();
        logoutPage.logoutLink.click();

    }
}



