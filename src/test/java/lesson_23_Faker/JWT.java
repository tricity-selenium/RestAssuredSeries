package lesson_23_Faker;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.io.File;



public class JWT {

	public static void main(String[] args) {
		
		
		File file = new File("F:\\APITesting\\RestAssuredLessons\\src\\test\\resources\\MyTest.txt");

        given()
            .multiPart("file", file)
        .when()
            .post("https://file.io")
        .then()
            .statusCode(200)
            .log().all();
		
		
		
		
		

	}

}
