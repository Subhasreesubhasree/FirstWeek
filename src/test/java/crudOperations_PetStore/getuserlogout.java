package crudOperations_PetStore;

import io.restassured.RestAssured;

public class getuserlogout {
public static void main(String[] args) {
	RestAssured.given()
	.when()
		.get("https://petstore.swagger.io/v2/user/logout")
	.then()
		.statusCode(200)
		.log().all();
}
}
