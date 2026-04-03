package crudOperations_PetStore;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class putpet {
public static void main(String[] args) {
	RestAssured.given()
	.contentType(ContentType.JSON)
	.body("{"
            + "\"id\": 1,"
            + "\"category\": {"
            + "\"id\": 1,"
            + "\"name\": \"subha\""
            + "},"
            + "\"name\": \"doggie\","
            + "\"photoUrls\": ["
            + "\"subhsss\""
            + "],"
            + "\"tags\": ["
            + "{"
            + "\"id\": 1,"
            + "\"name\": \"subha\""
            + "}"
            + "],"
            + "\"status\": \"Instock\""
            + "}")
	.when()	
		.put("https://petstore.swagger.io/v2/pet")
	.then()
		.statusCode(200)
		.log().all();
}
}
