package lesson_31_FileDownload;
import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import io.restassured.response.Response;

public class FileDownloadDemo {

	public static void main(String[] args) throws IOException {
		
		Response response =
			    given()
			    .when()
			    .get("/download/invoice");

			byte[] fileBytes = response.asByteArray();

			
		
	}

}
