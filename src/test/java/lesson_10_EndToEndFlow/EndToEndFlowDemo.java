package lesson_10_EndToEndFlow;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class EndToEndFlowDemo {

	public static void main(String[] args) {
		
       
		//Create Product (POST)
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		String createProductResponse = 
				given()	
		.contentType("application/json")
		.body("{\r\n"
				+ "   \"name\": \"Apple MacBook Pro 66\",\r\n"
				+ "   \"data\": {\r\n"
				+ "      \"year\": 2019,\r\n"
				+ "      \"price\": 1849.99,\r\n"
				+ "      \"CPU model\": \"Intel Core i9\",\r\n"
				+ "      \"Hard disk size\": \"1 TB\"\r\n"
				+ "   }\r\n"
				+ "}")
		.when().post("/objects")
		.then().statusCode(200)
		.log().all().extract().response().asString();
		
		//Extract Product ID
		JsonPath jpath = new JsonPath(createProductResponse);
		String productID = jpath.getString("id");
		
		//Validation of Product by its ID using GET method
		given()
		.when().get("objects/"+productID)
	    .then().statusCode(200)
	    .body("id", equalTo(productID))
	    .log().all();
		
		
		//Update product using PUT request
		
		given()
		.contentType("application/json")
		.body("{\r\n"
				+ "   \"name\": \"Apple MacBook Pro 77\",\r\n"
				+ "   \"data\": {\r\n"
				+ "      \"year\": 2019,\r\n"
				+ "      \"price\": 1849.99,\r\n"
				+ "      \"CPU model\": \"Intel Core i9\",\r\n"
				+ "      \"Hard disk size\": \"1 TB\"\r\n"
				+ "   }\r\n"
				+ "}")
		.when().put("objects/"+productID)
		.then().statusCode(200)
		.body("name", equalTo("Apple MacBook Pro 77"))
		.log().all();
		
		
		//Delete product using Delete Method
		given()
		.when().delete("objects/"+productID)
		.then().statusCode(200)
		.log().all();
		
		
		//Confirm product deletion
		given()
		.when().get("objects/"+productID)
		.then().statusCode(404)
		.log().all();
		
		
		
		
		

	}

}
