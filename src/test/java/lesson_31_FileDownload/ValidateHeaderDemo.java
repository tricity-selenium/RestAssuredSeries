package lesson_31_FileDownload;
import static io.restassured.RestAssured.*;

import io.restassured.response.Response;

public class ValidateHeaderDemo {

	public static void main(String[] args) {

	/*	Response response =
			    given()
			    .when()
			    .get("/download/invoice/101");

			Assert.assertEquals(response.getStatusCode(), 200);

			// Validate Content-Type
			Assert.assertEquals(
			    response.getHeader("Content-Type"),
			    "application/pdf"
			);

			// Validate Content-Disposition
			Assert.assertTrue(
			    response.getHeader("Content-Disposition"),
			        "attachement")
			);
		
		    //Validate File Not Empty 
			//“Take the complete response body and convert it into raw binary format (array of bytes).”
			//If length is 0 then API is broken.
			
			byte[] fileBytes = response.asByteArray();			
			Assert.assertTrue(fileBytes.length > 0);
			
			
			//Save the File & Validate
			//It will be saved in your current working directory
			//Root of the prohect
			Files.write(Paths.get("invoice101.pdf"), fileBytes);
			
			
			*/

	}

}
