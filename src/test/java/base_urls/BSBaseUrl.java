package base_urls;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BSBaseUrl {
    public static RequestSpecification spec;

    static {
        spec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setBaseUri("https://bazaarstores.com/api/login")
                .build();
    }



}
