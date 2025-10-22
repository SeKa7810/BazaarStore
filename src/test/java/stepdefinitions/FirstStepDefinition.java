package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import utilities.ConfigReader;

public class FirstStepDefinition {

    @Given("hello world")
    public void hello_world() {
        System.out.println("Hello World");
    }

    @When("go to url")
    public void goToUrl() {
        System.out.println(ConfigReader.getProperty("url"));
    }

    @And("test fails")
    public void testFails() {
        //assert false;
    }
}
