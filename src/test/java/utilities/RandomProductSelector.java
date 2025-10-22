package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class RandomProductSelector {

    public static void selectRandomProduct(WebDriver driver) {
        driver.get("https://bazaarstores.com/customer");

        List<WebElement> products = driver.findElements(By.cssSelector(".product-card"));

        if (products.isEmpty()) {
            System.out.println("Product not found");
            return;
        }

        int index = ThreadLocalRandom.current().nextInt(products.size());
        WebElement selectedProduct = products.get(index);

        String name = selectedProduct.findElement(By.cssSelector(".product-name")).getText();
        String price = selectedProduct.findElement(By.cssSelector(".current-price")).getText();
        String imageUrl = selectedProduct.findElement(By.cssSelector("img.product-image")).getAttribute("src");

        System.out.println("Selected Random Product");
        System.out.println("Name   : " + name);
        System.out.println("Price : " + price);

        try {
            WebElement addToCartBtn = selectedProduct.findElement(By.cssSelector(".add-to-cart"));
            addToCartBtn.click();
            System.out.println("Added to Card");
        } catch (Exception e) {
            System.out.println("Failed to add to cart" + e.getMessage());
        }
    }
}


