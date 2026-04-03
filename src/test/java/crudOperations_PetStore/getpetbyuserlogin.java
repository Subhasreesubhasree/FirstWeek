package crudOperations_PetStore;

import io.restassured.RestAssured;

public class getpetbyuserlogin {
public static void main(String[] args) {
	RestAssured.given()
	.when()
		.get("https://petstore.swagger.io/v2/user/login/?username=user1&password=user1")
	.then()
		.statusCode(200)
		.log().all();
}
}
