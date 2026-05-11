package lesson_01_GetRequest;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class GetRequestNav {

	public static void main(String[] args) {

        RestAssured.baseURI = "https://api.restful-api.dev";
        
        //Given - Input    When - Action/ Method and End Point     Then - Response
        
        given()
        .when().get("/objects")
        .then().log().all().statusCode(200);
        
        

	}

}
