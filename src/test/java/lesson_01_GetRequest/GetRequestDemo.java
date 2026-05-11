package lesson_01_GetRequest;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class GetRequestDemo {

	public static void main(String[] args) {
		
		
		RestAssured.baseURI = "https://jobs.postmanatwork.com/";
		
		//given - Inputs  when- Action   then - response
		
		 //given().pathParam("id", "br59u9Fu_IM_nwadYjRW7")
		//.when().get("/jobs/{id}")
		//.then().log().all().statusCode(200);
		
		given()
		.when().get("/jobs")
		.then().log().all().statusCode(202);

	}

}
