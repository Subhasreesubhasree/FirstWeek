package ninjahrm;

import io.restassured.RestAssured;

public class getallprojects {
public static void main(String[] args) {
	RestAssured.given()
	.when()
		.get("http://49.249.28.218:8091/projects")
	.then()
		.log().all();
}
}
