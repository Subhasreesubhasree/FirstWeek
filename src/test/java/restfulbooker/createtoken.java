package restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class createtoken {

public static void main(String[] args) {

RestAssured.given()
    .contentType(ContentType.JSON)
    .body("{\n"
            + "\"username\":\"admin\",\n"
            + "\"password\":\"password123\"\n"
            + "}")

.when()
    .post("https://restful-booker.herokuapp.com/auth")

.then()
    .log().all();

}
}