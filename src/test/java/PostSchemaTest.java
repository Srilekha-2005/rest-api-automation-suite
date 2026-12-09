
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.lessThan;
public class PostSchemaTest extends BaseTest {

    @Test
    public void getPostWithSchemaValidation() {

        given()
                .spec(requestSpec)
                .when()
                .get("/posts/1")
                .then()
                .spec(ResponseSpecs.commonResponseSpec())
                .body(matchesJsonSchemaInClasspath(
                        "schemas/post-schema.json"
                ));
    }
    @Test
    public void checkResponseTime() {

        given()
                .spec(requestSpec)
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .time(lessThan(3000L));
    }
}
