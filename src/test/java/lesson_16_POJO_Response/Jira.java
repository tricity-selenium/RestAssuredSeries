package lesson_16_POJO_Response;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class Jira {

	public static void main(String[] args) {
		String API_TOKEN="YOUR API TOKEN";
		RestAssured.baseURI = "https://tricityselenium-1726504058697.atlassian.net";
		
		 given()
		 .header("Authorization", "YOUR API TOKEN")
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "    \"fields\": {\r\n"
				+ "       \"project\":\r\n"
				+ "       {\r\n"
				+ "          \"key\": \"SCRUM\"\r\n"
				+ "       },\r\n"
				+ "       \"summary\": \"REST ye merry gentlemen.\",\r\n"
				+ "       \"issuetype\": {\r\n"
				+ "          \"name\": \"Bug\"\r\n"
				+ "       }\r\n"
				+ "   }\r\n"
				+ "}")
		 .when().post("/rest/api/3/issue")
		.then().statusCode(201).log().all();
		
	}

}
