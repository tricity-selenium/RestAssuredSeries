package lesson_24_Scenario;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class APIChainingTest {

	public static void main(String[] args) {
		
		//Deserialize response into UserResponse object
		UserResponse api1Response =
			    given()
			        .when()
			        .get("/api/user/1")
			        .then()
			        .extract()
			        .as(UserResponse.class);

		
		//Mapped fields from api1Response to UserUpdateRequest object using mapping method
			UserUpdateRequest api2Request = UserMapper.mapping(api1Response);

			
	   //Now pass the mapped UserUpdateRequest object to the body of API2
			given()
			    .contentType("application/json")
			    .body(api2Request)
			.when()
			    .post("/api/user/update")
			.then()
			    .statusCode(200);


	}

}
