package lesson_23_Faker;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import com.github.javafaker.Faker;

public class JsonArrayPayloadDemo {

	public static void main(String[] args) { 
		
		Faker faker = new Faker();
		
		UserData user = new UserData();
		user.setName(faker.name().fullName());
		user.setGender("male");
		user.setEmail(faker.internet().emailAddress());
		user.setStatus("active");
				
		RestAssured.baseURI = "https://gorest.co.in";
		
		given()
		.header("Accept", "Application/json")
		.header("Content-Type", "application/json")
		.header("Authorization", "Bearer c0819b83f0541f2e211f5789b935c69b3bfcb4472b9679da68d67045aaf5123e")
		.body(user)
		.when().post("/public/v2/users")
		.then().statusCode(201).log().all();
		
		}
		
	}


