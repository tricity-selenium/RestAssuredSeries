package lesson_17_ResponseSpec;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;


public class ResponseSpecDemo2 {

	public static void main(String[] args) {
		
		//Create Object of ResponseSpecBuilder
		ResponseSpecBuilder responsebuider = new ResponseSpecBuilder();
		
		 responsebuider
		.expectStatusCode(200)
		.expectStatusLine("HTTP/1.1 200 OK")
		.expectContentType("application/json");
		 
		 	
		ResponseSpecification responsespec = responsebuider.build();
		
		
		RestAssured.baseURI = "https://jobs.postmanatwork.com";		
		//List All Jobs
		given()
		.when().get("/jobs")
		.then().spec(responsespec)		
		.log().all();		
		
		//List Jobs from Canada country
		given()
		.queryParam("country", "CA")
		.when().get("/jobs")
		.then().spec(responsespec)		
		.log().all();
	}

}
