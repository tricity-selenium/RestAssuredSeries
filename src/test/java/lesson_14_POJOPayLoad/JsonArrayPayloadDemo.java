package lesson_14_POJOPayLoad;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;


public class JsonArrayPayloadDemo {

	public static void main(String[] args) {
		
		UserData user = new UserData();
		user.setName("kapil");
		user.setGender("male");
		user.setEmail("kapil123@test.com");
		user.setStatus("active");
		
		UserData user2 = new UserData();
		user2.setName("Pankaj");
		user2.setGender("male");
		user2.setEmail("pankaj123@test.com");
		user2.setStatus("active");
		
		UserData user3 = new UserData();
		user3.setName("Pawan");
		user3.setGender("male");
		user3.setEmail("pawn123@test.com");
		user3.setStatus("active");
		
		List<UserData> userlist = new ArrayList<UserData>();
		userlist.add(user);
		userlist.add(user2);
		userlist.add(user3);		
		
		
		for(UserData ud : userlist)
		
		{
		RestAssured.baseURI = "https://gorest.co.in";
		
		given()
		.header("Accept", "Application/json")
		.header("Content-Type", "application/json")
		.header("Authorization", "YOUR BEARER TOKEN")
		.body(ud)
		.when().post("/public/v2/users")
		.then().statusCode(201).log().all();
		
		}
		
	}

}
