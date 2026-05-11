package lesson_18_RequestSpec;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class RequestSpecDemo {

	public static void main(String[] args) {
		
		RequestSpecBuilder requestbuilder = new RequestSpecBuilder();
		requestbuilder
		.setBaseUri("https://jobs.postmanatwork.com")
		.setBasePath("/jobs")
		.setContentType("application/json");
		
		RequestSpecification requestspec = requestbuilder.build();
		
		//List of all jobs
		given()
		.spec(requestspec)
		.when().get()
		.then().statusCode(200).log().all();
		
		//List of Jobs from Canada
		given()
		.spec(requestspec)
		.queryParam("country", "CA")
		.when().get()
		.then().statusCode(200).log().all();
		
		
		

	}

}
