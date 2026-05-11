package lesson_13_OAuth;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class OAuthDemo {

	public static void main(String[] args) {
		
		String clientID = "YOUR CLIENT ID";
		String clientSecret = "YOUR CLIENT SECRET";

		
		
		RestAssured.baseURI = "https://api-m.sandbox.paypal.com";
		
		String responsestring =given()
		.auth().preemptive().basic(clientID, clientSecret)
		.param("grant_type", "client_credentials")
		.when().post("/v1/oauth2/token")
		.then().statusCode(200).log().all().extract().asString();
		
		JsonPath jpath = new JsonPath(responsestring);
		String accesstoken = jpath.getString("access_token");
		String tokentype = jpath.getString("token_type");
		
		System.out.println(accesstoken);
		System.out.println(tokentype);
		
		//API for Invoice List
		given()
		.contentType("application/json")
		.header("Authorization", tokentype + " " + accesstoken)
		.when().get("/v1/invoicing/invoices")
		.then().statusCode(200).log().all();
		
		
	
		}

}
