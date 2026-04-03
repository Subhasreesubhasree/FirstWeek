package ninjahrm;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class postaddproject {

public static void main(String[] args) {

RestAssured.given()
    .contentType(ContentType.JSON)
    .body("{\n"
            + "\"createdBy\":\"subha\",\n"
            + "\"projectName\":\"shadowandbone\",\n"
            + "\"status\":\"Created\",\n"
            + "\"teamSize\":0\n"
            + "}")

.when()
    .post("http://49.249.28.218:8091/addProject")

.then()
    .statusCode(201)
    .log().all();

}
}