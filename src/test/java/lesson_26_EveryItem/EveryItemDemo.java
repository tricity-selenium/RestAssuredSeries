package lesson_26_EveryItem;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class EveryItemDemo {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://jobs.postmanatwork.com/";
		
		given()
		 .queryParam("country","US")
		.when().get("/jobs")
		.then()
		.log().all()
		.body("country", everyItem(equalTo("CA")));
		
		
		

	}

}
