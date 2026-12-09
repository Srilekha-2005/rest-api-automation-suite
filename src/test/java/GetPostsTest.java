
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetPostsTest {

    @Test
    public void testGetPost() {

        given()
                .when()
                .get("https://jsonplaceholder.typicode.com/posts/1")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("userId", equalTo(1))
                .body("id", equalTo(1));
    }
}
