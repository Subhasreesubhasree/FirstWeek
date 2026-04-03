package ninjahrm;

import io.restassured.RestAssured;

public class deleteproject {
public static void main(String[] args) {
	RestAssured.given()
	.when()
		.delete("http://49.249.28.218:8091/project/NH_PROJ_2914")
	.then()
		.log().all();
}
}
