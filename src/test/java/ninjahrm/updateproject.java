package ninjahrm;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class updateproject {
public static void main(String[] args) {
	RestAssured.given()
		.contentType(ContentType.JSON)
		.body("{\n"
	            + "\"createdBy\":\"subhadows\",\n"
	            + "\"projectName\":\"twinklingwatermelon\",\n"
	            + "\"status\":\"Created\",\n"
	            + "\"teamSize\":0\n"
	            + "}")
	
	.when()
		.patch("http://49.249.28.218:8091/project/NH_PROJ_2914")
	.then()
		.log().all();
}
}
