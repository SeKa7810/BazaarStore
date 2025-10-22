package stepdefinitions;

import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

import java.util.HashMap;
import java.util.Map;

import static base_urls.BSBaseUrl.spec;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static stepdefinitions.US01_StepDefinitions.fakeEmail;

public class APIStepDefinitions {

    @Then("assert that the user create vie API")
    public void assert_that_the_user_create_vie_api() {

        spec.pathParams("first", "users", "second", "login");

        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("email", fakeEmail);
        expectedData.put("password", "Password.123");

        Response response = given(spec).body(expectedData).post("{first}/{second}");

        response.prettyPrint();

        response.then().statusCode(200).body("user.email", equalTo(fakeEmail));

    }

}
