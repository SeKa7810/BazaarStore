package stepdefinitions;

import io.cucumber.java.en.Then;
import pages.ProductPage;

public class US05_Wishlist {

    ProductPage productPage;


    @Then("click confirm card button")
    public void clickConfirmCardButton() throws InterruptedException {
        Thread.sleep(3000);
        productPage = new ProductPage();
        productPage.confirmCartButton.click();
    }

    @Then("click on ok button")
    public void clickOnOkButton() throws InterruptedException {
        Thread.sleep(3000);
        productPage = new ProductPage();
        productPage.okButton.click();
    }

    @Then("click on shopping cart icon")
    public void clickOnShoppingCartIcon() throws InterruptedException {
        Thread.sleep(3000);
        productPage = new ProductPage();
        productPage.shoppingCartIcon.click();
    }

    @Then("click on view cart icon")
    public void clickOnViewCartIcon() throws InterruptedException {
        Thread.sleep(3000);

        productPage = new ProductPage();
        productPage.viewCartButton.click();
    }

    @Then("click on my favorites button")
    public void clickOnMyFavoritesButton() throws InterruptedException {
        Thread.sleep(3000);
        productPage = new ProductPage();
        productPage.myFavoritesLink.click();
    }

    @Then("select product as {string}")
    public void selectProductAs(String arg0) {
        productPage = new ProductPage();
        productPage.jeansProductCard.click();
    }

    @Then("click on product {string} favorite icons button")
    public void clickOnProductFavoriteIconsButton(String arg0) {
        productPage = new ProductPage();
        productPage.jeansFavoriteButton.click();
    }

    @Then("add product as {string} to card")
    public void addProductAsToCard(String arg0) {
        productPage = new ProductPage();
        productPage.jeansAddToCartButton.click();
    }

    @Then("click on remove favorite button")
    public void clickOnRemoveFavoriteButton() throws InterruptedException {
        Thread.sleep(3000);
        productPage = new ProductPage();
        productPage.jeansRemoveFromFavoritesButton.click();
    }
}

