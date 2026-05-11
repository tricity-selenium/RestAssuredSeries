package lesson_29_POJO_ComplexResponse;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class ComplexResponseDemo {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "api.example.com";
		
		Address add = new Address();
		add.setCity("Delhi");
		
		UserData ud = new UserData();
		ud.setId(123);
		ud.setAddress(add);
		
		
		
		APIResponse response = given()
		.when()
		.get("users/101")
		.then()
		.statusCode(200)
		.extract().as(APIResponse.class);
		
		System.out.println(response.getStatus()); //success
		
		System.out.println(response.getUserdata().getEmail()); //
		
		System.out.println(response.getUserdata().getRoles().get(1));		
		
		System.out.println(response.getUserdata().getAddress().getCity()); //Mumbai
		
		System.out.println(response.getMeta().getApiVersion()); // 1.0
		

	}

}
