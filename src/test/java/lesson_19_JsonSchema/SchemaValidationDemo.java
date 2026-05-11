package lesson_19_JsonSchema;

import static io.restassured.RestAssured.given;
import io.restassured.RestAssured;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidationDemo {

	public static void main(String[] args) {
		
         RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
		.when().get("/objects/7")
		.then()
		.statusCode(200)
		.body(matchesJsonSchemaInClasspath("productSchema.json"))
		.log().all();
	}

}
