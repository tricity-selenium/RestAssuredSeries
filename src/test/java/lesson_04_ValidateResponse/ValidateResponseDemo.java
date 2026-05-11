package lesson_04_ValidateResponse;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.*;

public class ValidateResponseDemo {

	public static void main(String[] args) {
		
		ResponseSpecBuilder builder = new ResponseSpecBuilder();
		builder
		.expectStatusCode(200)
		.expectStatusLine("HTTP/1.1 200 OK")
		.expectResponseTime(lessThan(5000L));
		
		
		ResponseSpecification responsespec = builder.build();
		
        RestAssured.baseURI = "https://api.restful-api.dev";
		
		//given - Inputs  when- Action   then - response
		
		 given()
		.when().get("/objects/7")
		.then().log().all()
		.spec(responsespec);
		

	}

}
