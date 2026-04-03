package automation;

import io.restassured.RestAssured;

public class deleteproduct {
public static void main(String[] args) {
	RestAssured.given()
	.when()
		.delete("https://automationexercise.com/api/verifyLogin")
	.then()
		.log().all();
}
}
