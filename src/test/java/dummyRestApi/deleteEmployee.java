package dummyRestApi;

import io.restassured.RestAssured;

public class deleteEmployee {
public static void main(String[] args) {
	RestAssured.given()
	.when()
		.delete("https://dummy.restapiexample.com/api/v1/delete/257")
	.then()
		.log().all();
}
}
