package lesson_22_APIChaining;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import org.json.JSONObject;

public class APIChainingDemo {

	public static void main(String[] args) {
		
		String token = "YOUR GITHUB TOKEN";
		String ownername = "YOUR GITHUB OWNER NAME";
		
		JSONObject json = new JSONObject();
		json.put("name", "DemoRepoName3");
		
	   // Step 1 - Create Repo	
	   RestAssured.baseURI = "https://api.github.com";
	   
	   String createRepoResponse = given()
	   .header("Authorization", "Bearer "+token)
	   .body(json.toString())
	   .when().post("/user/repos")
	   .then().statusCode(201).log().all().extract().asString();
	   
	   JsonPath jpath = new JsonPath(createRepoResponse);
	   String createdRepoName = jpath.getString("name");
	   
	   //Step 2 - Delete the same repo as create in above step
	   	   
	   given()
	   .header("Authorization", "Bearer "+token)
	   .pathParam("owner", ownername)
	   .pathParam("repo", createdRepoName)
	   .when().delete("/repos/{owner}/{repo}")
	   .then().statusCode(204).log().all();
	   
	   
	   // Get Request to confirm Repo Deletion
	   given()
	   .header("Authorization", "Bearer "+token)
	   .pathParam("owner", ownername)
	   .pathParam("repo", createdRepoName)
	   .when().get("/repos/{owner}/{repo}")
	   .then().statusCode(404).log().all();
	   
	   
		
	}

}
