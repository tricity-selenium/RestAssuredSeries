package lesson_12_BearerToken;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;


public class BearerTokenDemo {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given()
		.contentType("application/json")
		.header("Authorization", "YOUR BEARER TOKEN")
		.body("{\"name\":\"QALets Learn QA\", \r\n"
				+ "               \"gender\":\"male\", \r\n"
				+ "               \"email\":\"qaqaletslearnqa@15ce.com\", \r\n"
				+ "               \"status\":\"active\"\r\n"
				+ "             }")
		.when().post("/public/v2/users")
		.then().statusCode(201).log().all();
		
		

	}

}
