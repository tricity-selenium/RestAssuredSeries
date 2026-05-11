package lesson_15_POJO_NestedJSON;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class NestedJSONDemo {

	public static void main(String[] args) {
		
		Product product = new Product();
		product.setName("Dell SkyScraper");
		
		Data data = new Data();
		data.setYear(2025);
		data.setPrice(1355.99);
		data.setCPUmodel("i10");
		data.setHarddisksize("5 TB");
		
		product.setData(data);
		
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
		.contentType("application/json")
		.body(product)
		.when().post("/objects")
		.then().log().all();
		
		
		

	}

}
