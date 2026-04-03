package automation;

import io.restassured.RestAssured;

public class getproducts {
public static void main(String[] args) {
	RestAssured.given()
	.when()
		.get(" https://automationexercise.com/api/productsList")
	.then()	
		.log().all();
}
}
