package dummyRestApi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class updateEmployee {
public static void main(String[] args) {
	RestAssured.given()
		.contentType(ContentType.JSON)
		.body("{\\r\\n\"\r\n"
				+ "				+ \"    \\\"status\\\": \\\"success\\\",\\r\\n\"\r\n"
				+ "				+ \"    \\\"data\\\": {\\r\\n\"\r\n"
				+ "				+ \"        \\\"name\\\": \\\"alina\\\",\\r\\n\"\r\n"
				+ "				+ \"        \\\"salary\\\": \\\"1290000\\\",\\r\\n\"\r\n"
				+ "				+ \"        \\\"age\\\": \\\"21\\\",\\r\\n\"\r\n"
				+ "				+ \"        \\\"id\\\": 55\\r\\n\"\r\n"
				+ "				+ \"    }\\r\\n\"\r\n"
				+ "				+ \"}")
	.when()
		.put("https://dummy.restapiexample.com/api/v1/update/257")
	.then()
		.log().all();
}
}
