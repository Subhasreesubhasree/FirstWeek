package crudOperations_PetStore;

import io.restassured.RestAssured; //static

public class GetAllDetailsOfPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//preconditions
		RestAssured.given()
		
		//we are doing method chaining
		//http methods
		.when()
			.get("https://petstore.swagger.io/v2/pet/1")
		
		//response
		.then()
			.statusCode(200)
			.log().all();
	}

}
