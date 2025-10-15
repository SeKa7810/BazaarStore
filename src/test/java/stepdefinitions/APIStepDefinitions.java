package stepdefinitions;

import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static stepdefinitions.US01_StepDefinitions.fakeEmail;

public class APIStepDefinitions {

    @Then("assert that the user create vie API")
    public void assert_that_the_user_create_vie_apı() {

        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("email", fakeEmail);
        expectedData.put("password", "Password.123");

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(expectedData)
                .post("https://bazaarstores.com/post-sign-up");

        response.prettyPrint();

        response.then().statusCode(200);

    }
}
