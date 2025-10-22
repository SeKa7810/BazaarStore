package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.LoginPage;
import pages.ProductPage;
import utilities.Driver;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class US04_StepDefinitions {

    ProductPage productPage;

    @Then("select product {string}")
    public void selectProduct(String arg0) {
        productPage = new ProductPage();
        productPage.laptopProductCard.click();
    }

    @Then("add product {string} to card")
    public void addProductToCard(String arg0) {
        productPage = new ProductPage();
        productPage.laptopAddToCartButton.click();
    }

    @And("remove product {string} from card")
    public void removeProductFromCard(String arg0) {
        productPage = new ProductPage();
        productPage.removeLaptopButton.click();
    }

    //@Then("select random product card")
    //public void selectRandomProductCard() {
        //List<WebElement> products = Driver.getDriver().findElements(By.cssSelector(".product-card"));

    //int randomIndex = ThreadLocalRandom.current().nextInt(products.size());
    //  WebElement selectedProduct = products.get(randomIndex);

    //  String name = selectedProduct.findElement(By.cssSelector(".product-name")).getText();
    //  String price = selectedProduct.findElement(By.cssSelector(".current-price")).getText();

    //  System.out.println("Selected Product " + name + " - " + price);

    //  selectedProduct.findElement(By.cssSelector(".add-to-cart")).click();
    //  System.out.println("Added to Cart");
    //}

    //@Then("add random product to card")
    //public void addRandomProductToCard()  throws InterruptedException {
    //  Thread.sleep(5000);

    // }

    // @And("remove random product from card")
    //public void removeRandomProductFromCard() throws InterruptedException {
    //  Thread.sleep(5000);

    //  List<WebElement> removeButtons = Driver.getDriver().findElements(By.cssSelector("button.remove-item"));

    //  for (WebElement button : removeButtons) {
    //      String id = button.getAttribute("data-product-id");
    //      String productId = "";
    //      if (id.equals(productId)) {
    //          button.click();
    //          System.out.println("Product ID " + productId + " removed from cart.");
    //          return;
    //      }
    //}


    //}

   
}

