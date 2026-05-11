package lesson_30_FileUpload;

import java.io.File;
import static io.restassured.RestAssured.given;

public class MultipleFileUpload {

	public static void main(String[] args) {
		
		File file = new File("F:\\TestData\\SampleData.xlsx");
		File file2 = new File("F:\\TestData\\SampleData22.xlsx");
		File file3 = new File("F:\\TestData\\SampleData33.xlsx");
		
		given()
        .baseUri("https://example.com")
        .multiPart("file", file)   // "file" = parameter name in API
        .multiPart("file", file2)
        .multiPart("file", file3)
        .when()
        .post("/uploadFile")
        .then()
        .statusCode(200);
		
		

	}

}
