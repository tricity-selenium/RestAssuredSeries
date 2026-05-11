package lesson_06_PostRequest;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostRequestDemo2 {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
		.contentType("application/json")
		.body("{\r\n"
				+ "  \"name\": \"Apple MacBook Pro 26\",\r\n"
				+ "  \"data\": {\r\n"
				+ "    \"year\": 2027,\r\n"
				+ "    \"price\": 1849.99,\r\n"
				+ "    \"CPU model\": \"Intel Core i9\",\r\n"
				+ "    \"Hard disk size\": \"5 TB\"\r\n"
				+ "  }\r\n"
				+ "}")
		.when().post("/objects")
		.then().statusCode(200).log().all();
			
	}

}
