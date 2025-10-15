package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.util.List;

public class AddUserPage {

    public AddUserPage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(name = "email")
    public WebElement emailInput;

    @FindBy(name = "name")
    public WebElement nameInput;

    @FindBy(name = "password")
    public WebElement passwordInput;

    @FindBy(name = "password_confirmation")
    public WebElement confirmPasswordInput;

    @FindBy(xpath = "//button[text()='Sign Up']")
    public WebElement signUpButton;

    //@FindBy(xpath = "ul.error-messages li")
    //public WebElement nameErrorMessage;

    @FindBy(xpath = "//div[contains(@class, 'alert-danger')]//li")
    List<WebElement> errorMessages;

}