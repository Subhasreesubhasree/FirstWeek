package dummyRestApi;

import io.restassured.RestAssured;

public class getEmployee {
public static void main(String[] args) {
	RestAssured.given()
	.when()
		.get("https://dummy.restapiexample.com/api/v1/employees")
	.then()
		.log().all();
}
}
