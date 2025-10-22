package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utilities.JDBCUtils;

import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.Assert.assertEquals;

public class DBStepDefinitions {
    @Given("user can create product")
    public void user_can_create_product() {
        //Selenium -> Create a product with the name "Car"

    }
    @Then("assert that product is created vie API")
    public void assert_that_product_is_created_vie_api() {
        //Assert via API Get Request

    }
    @Then("assert that product is created vie JDBC")
    public void assert_that_product_is_created_vie_jdbc() throws SQLException {

        ResultSet resultSet = JDBCUtils.getProductByName("Car");
        String Description = resultSet.getString("Description");
        String Manufacturer = resultSet.getString("Manufacturer");

        assertEquals("<p>Hello World</p>", Description);
        assertEquals("abdc", Manufacturer);




    }


}
