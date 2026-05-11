package lesson_09_DeleteRequest;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class DeleteRequestDemo {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
		.when().delete("/objects/ff8081819c5368bb019cbb58eaa826f5")
		.then().log().all();
		
		
	}

}
