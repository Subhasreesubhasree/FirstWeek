package dummyRestApi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class getEmployeeById {
public static void main(String[] args) {
	RestAssured.given()
	.when()
		.get("https://dummy.restapiexample.com/api/v1/employee/257")
	.then()
		.log().all();
}
}
