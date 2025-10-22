package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class ProductPage {
    public ProductPage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(xpath = "//div[@class='product-card' and .//h3[text()='Laptop']]")
    public WebElement laptopProductCard;

    @FindBy(xpath = "//div[@class='product-card' and .//h3[text()='Laptop']]//button[@class='add-to-cart']")
    public WebElement laptopAddToCartButton;

    @FindBy(css = "button.remove-item[data-product-id='210']")
    public WebElement removeLaptopButton;

    @FindBy(xpath = "//h3[text()='Jeans']/ancestor::div[@class='product-card']")
    public WebElement jeansProductCard;

    @FindBy(xpath = "//h3[text()='Jeans']/ancestor::div[@class='product-card']//button[@class='add-to-cart']")
    public WebElement jeansAddToCartButton;

    @FindBy(xpath = "//h3[text()='Jeans']/ancestor::div[@class='product-card']//div[contains(@class,'favorite-icon')]")
    public WebElement jeansFavoriteButton;

    @FindBy(xpath = "//h3[text()='Jeans']/ancestor::div[@class='product-card']//i[@class='fas fa-heart']")
    public WebElement jeansHeartIcon;

    @FindBy(xpath = "//h3[text()='Jeans']/ancestor::div[@class='product-card']//div[contains(@class, 'fav') and contains(@class, 'active')]")
    public WebElement jeansRemoveFromFavoritesButton;


    @FindBy(className = "fa-shopping-cart")
    public WebElement shoppingCartIcon;


    //@FindBy(css = "button.remove-item[data-product-id='210']")
    //public WebElement removeItemButton;

    @FindBy(css = "a.view-cart")
    public WebElement viewCartButton;

    @FindBy(id = "clear-all")
    public WebElement confirmCartButton;

    @FindBy(css = "button.swal2-confirm.swal2-styled")
    public WebElement okButton;

    @FindBy(css = "div.favorite.favorite-icon")
    public WebElement favoriteIcons;

    @FindBy(css = "a[href='https://bazaarstores.com/favorites']")
    public WebElement myFavoritesLink;

    @FindBy(css = "div.favorite.favorite-icon")
    public WebElement favoriteButtons;

    @FindBy(css = "div.fav.favorite-icon.active")
    public WebElement favoritedHeartButtons;




}
