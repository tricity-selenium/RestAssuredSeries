package lesson_21_JsonObjectClass;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;

import io.restassured.RestAssured;

public class JsonObjectClassDemo {

	public static void main(String[] args) {
	
		JSONObject obj1 = new JSONObject();
		obj1.put("name", "pawan");
		obj1.put("gender", "male");
		obj1.put("email", "pawan@qatest.com");
		obj1.put("status", "active");
		
		       	
		RestAssured.baseURI = "https://gorest.co.in";
		
		given()
		.header("Accept", "Application/json")
		.header("Content-Type", "application/json")
		.header("Authorization", "YOUR BEARER TOKEN")
		.body(obj1.toString())
		.when().post("/public/v2/users")
		.then().statusCode(201).log().all();

	}

}
