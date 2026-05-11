package lesson_14_POJOPayLoad;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

public class POJODemo {

	public static void main(String[] args) {
        
		//Serialization - convert java object in to JSON
		UserData ud = new UserData();
		
		ud.setName("praveen");
		ud.setGender("male");
		ud.setEmail("praveen@test.com");
		ud.setStatus("active");
		
		
		

		RestAssured.baseURI = "https://gorest.co.in";
		
		given()
		.header("content-type", "application/json")
		.header("authorization", "YOUR BEARER TOKEN")
		.body(ud)
		.when().post("/public/v2/users")
		.then().statusCode(200).log().all();
		
		

	}

}
