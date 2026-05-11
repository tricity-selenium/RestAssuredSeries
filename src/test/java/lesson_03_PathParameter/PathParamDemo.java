package lesson_03_PathParameter;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;

public class PathParamDemo {

	public static void main(String[] args) {

        RestAssured.baseURI = "https://jobs.postmanatwork.com/";
		
		//given - Inputs  when- Action   then - response
		
		 given()
		 .pathParam("qa", "63HSo2B7Wq6E8tnpS7B4l")
		.when().get("/jobs/{qa}")
		.then().log().all().statusCode(200);
		  

	}

}
