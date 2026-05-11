package lesson_08_PatchRequest;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class PatchRequestDemo {

	public static void main(String[] args) {
		
		//Step1 Create Product using Post Request
		//Step 2 Patch request
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
		.contentType("application/json")
		.body("{\r\n"
				+ "   \"name\": \"Apple MacBook Pro 27\"\r\n"
				+ "}")
		.when().patch("/objects/ff8081819c5368bb019cbb5fe14126ff")
		.then().log().all();
		

	}

}
