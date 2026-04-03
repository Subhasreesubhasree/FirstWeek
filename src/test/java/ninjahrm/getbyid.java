package ninjahrm;

import io.restassured.RestAssured;

public class getbyid {

public static void main(String[] args) {

RestAssured.given()

.when()
    .get("http://49.249.28.218:8091/project/NH_PROJ_2914")

.then()
    .statusCode(200)
    .log().all();

}

}