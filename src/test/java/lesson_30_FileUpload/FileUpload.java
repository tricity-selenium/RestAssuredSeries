package lesson_30_FileUpload;

import java.io.File;
import static io.restassured.RestAssured.given;

public class FileUpload {

	public static void main(String[] args) {
		
		File file = new File("F:\\TestData\\SampleData.xlsx");
		
		given()
        .baseUri("https://example.com")
        .multiPart("file", file)   // "file" = parameter name in API
        .when()
        .post("/uploadFile")
        .then()
        .statusCode(200);
		
		

	}

}
