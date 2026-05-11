package lesson_25_JsonObjectNestedJSON;

import org.json.JSONObject;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class JsonObjectNestedJsonDemo {

	public static void main(String[] args) {
		
		JSONObject Data = new JSONObject();
		Data.put("year", 2026);
		Data.put("price", 555.55);
		Data.put("CPU Model", "i55");
		Data.put("Hard disk size", "55 TB");
		
		JSONObject Product = new JSONObject();
		Product.put("name", "Dell Aura");
		Product.put("data", Data);
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		
		given()
		.header("Content-Type", "application/json")
		.body(Product.toString())
		.when().post("/objects")
		.then().statusCode(200).log().all();	
		
		
	}

}
