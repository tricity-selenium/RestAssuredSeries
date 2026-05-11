package lesson_03_PathParameter;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;

public class PathParamDemo2 {

	public static void main(String[] args) {

        RestAssured.baseURI = "https://api.restful-api.dev";
		
		//given - Inputs  when- Action   then - response
		
		 given()
		 .pathParam("id", "5")
		 .when().get("/objects/{id}")
		 .then()
		 .statusCode(200).log().all();
		  

	}

}
