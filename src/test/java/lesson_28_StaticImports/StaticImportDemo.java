package lesson_28_StaticImports;

import org.hamcrest.Matchers;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;



public class StaticImportDemo {

	public static void main(String[] args) {


        baseURI = "https://jobs.postmanatwork.com/";
		
        given().queryParam("country","US")
		.when().get("/jobs")
		.then()
        .statusCode(200)
        .body("country[0]", equalTo("US"))
        .log().all();

	}

}
