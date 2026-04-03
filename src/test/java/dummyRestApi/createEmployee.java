package dummyRestApi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class createEmployee {
public static void main(String[] args) {
	RestAssured.given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "    \"status\": \"success\",\r\n"
				+ "    \"data\": {\r\n"
				+ "        \"name\": \"alina\",\r\n"
				+ "        \"salary\": \"1200000\",\r\n"
				+ "        \"age\": \"23\",\r\n"
				+ "        \"id\": 25\r\n"
				+ "    }\r\n"
				+ "}")
	.when()
		.post("https://dummy.restapiexample.com/api/v1/create")
	.then()
		.log().all();
}
}
