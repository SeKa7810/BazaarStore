package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.w3c.dom.html.HTMLInputElement;
import utilities.Driver;

import java.util.List;


public class LoginPage {


    public LoginPage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(name = "email")
    public WebElement emailInput;

    @FindBy(name = "password")
    public WebElement passwordInput;

    //@FindBy(xpath = "//button[contains(@class, 'btn-primary') and text()='Log in']")
    //public WebElement loginButton;

    @FindBy(xpath = "//button[text()='Log in']")
    public WebElement loginButton;

    @FindBy(xpath = "//a[normalize-space(text())='Sign up']")
    public WebElement signup;

    @FindBy(xpath = "//button[text()='Sign Up']")
    WebElement signUpButton;

    @FindBy(xpath = "//div[contains(@class, 'alert-danger')]//li")
    List<WebElement> errorMessages;




}
