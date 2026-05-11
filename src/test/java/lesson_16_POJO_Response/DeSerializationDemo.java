package lesson_16_POJO_Response;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class DeSerializationDemo {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://jobs.postmanatwork.com";
		
		JobData[] joblist =
		given()
		.when().get("/jobs")
		.then().statusCode(200).log().all().extract().as(JobData[].class);
		
		System.out.println(joblist.length);
		System.out.println(joblist[23].getId());
		System.out.println(joblist[23].getTitle());
		
		

	}

}
