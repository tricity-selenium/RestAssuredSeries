package lesson_30_FileUpload;

import java.io.File;
import static io.restassured.RestAssured.given;

public class FileUploadFormData {

	public static void main(String[] args) {
		
		File file = new File("F:\\TestData\\SampleData.xlsx");
		
		given()
        .baseUri("https://example.com")
        .multiPart("file", file)   // "file" = parameter name in API
        .formParam("userId", "12345")
        .formParam("documentType", "PAN")
        .formParam("branchcode", "HDFC12345")
        .when()
        .post("/uploadFile")
        .then()
        .statusCode(200);
		
		

	}

}
