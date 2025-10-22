package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;


public class LogoutPage {
    public LogoutPage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(xpath = "//i[contains(@class, 'fa-user')]")
    public WebElement userIcon;

    @FindBy(className = "logout")
    public WebElement logoutLink;



}
