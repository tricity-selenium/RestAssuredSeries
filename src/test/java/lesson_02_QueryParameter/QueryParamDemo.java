package lesson_02_QueryParameter;

import io.restassured.RestAssured;

import static org.hamcrest.Matchers.*;

public class QueryParamDemo {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://jobs.postmanatwork.com/";
		
		RestAssured
		.given()
		.queryParam("country","US")
		.when().get("/jobs")
		.then()
        .statusCode(200)
        .body("country[0]", equalTo("US"))
        .log().all();

	}

}
