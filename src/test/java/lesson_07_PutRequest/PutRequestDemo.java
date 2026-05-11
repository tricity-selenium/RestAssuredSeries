package lesson_07_PutRequest;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PutRequestDemo {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
		.contentType("application/json")
		.body("{\r\n"
				+ "   \"name\": \"Apple SuperSonic25\",\r\n"
				+ "   \"data\": {\r\n"
				+ "      \"year\": 2026,\r\n"
				+ "      \"price\": 3049.99,\r\n"
				+ "      \"CPU model\": \"Intel Core i10\",\r\n"
				+ "      \"Hard disk size\": \"10 TB\",\r\n"
				+ "      \"color\": \"silver\"\r\n"
				+ "   }\r\n"
				+ "}")
		.when().put("objects/ff8081819782e69e019abf4968c50196")
		.then().log().all();
		
		
		

   }
	
}
