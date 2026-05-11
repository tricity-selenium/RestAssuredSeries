package lesson_20_GitHubRepo;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class GitHubDemo {

	public static void main(String[] args) {
		
		String token = "YOUR GITHUB TOKEN";
		
		RestAssured.baseURI = "https://api.github.com";
		
		given()
		.header("Accept", "application/vnd.github+json")
		.header("Authorization", "Bearer "+ token)
		.header("X-GitHub-Api-Version", "2022-11-28")
		.body("{\"name\":\"RepoFromRestAssured\",\r\n"
				+ "  \"description\":\"This is your first repo!\",\r\n"
				+ "   \"homepage\":\"https://github.com\",\r\n"
				+ "   \"private\":false,\r\n"
				+ "   \"is_template\":true}")
		.when().post("/user/repos")
		.then().statusCode(201).log().all();
		

	}

}
