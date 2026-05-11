package lesson_11_AuthorizationAPIKey;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class APIKeyDemo {

	public static void main(String[] args) {
		
		
		RestAssured.baseURI = "https://api.openweathermap.org";
		
		given()
		.queryParam("q", "Chandigarh")
		.queryParam("appid", "YOUR API KEY")
		.when().get("/data/2.5/weather")
		.then().statusCode(200).log().all();
			
   }

}
