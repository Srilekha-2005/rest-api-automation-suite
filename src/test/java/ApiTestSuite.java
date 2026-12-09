
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@Listeners(TestListener.class)
public class ApiTestSuite extends BaseTest {

    // POSTS: 5 test cases
    @DataProvider(name = "postCases")
    public Object[][] postCases() {
        return new Object[][] {
                {"First post", 1, 200},
                {"Last post", 100, 200},
                {"Invalid zero", 0, 404},
                {"Beyond range", 101, 404},
                {"Middle post", 50, 200}
        };
    }

    @Test(dataProvider = "postCases", groups = {"posts"})
    public void testPosts(String scenario, int id, int status) {
        checkEndpoint("/posts/", id, status);
    }

    // USERS: 5 test cases
    @DataProvider(name = "userCases")
    public Object[][] userCases() {
        return new Object[][] {
                {"First user", 1, 200},
                {"Last user", 10, 200},
                {"Invalid zero", 0, 404},
                {"Beyond range", 11, 404},
                {"Middle user", 5, 200}
        };
    }

    @Test(dataProvider = "userCases", groups = {"users"})
    public void testUsers(String scenario, int id, int status) {
        checkEndpoint("/users/", id, status);
    }

    // COMMENTS: 5 test cases
    @DataProvider(name = "commentCases")
    public Object[][] commentCases() {
        return new Object[][] {
                {"First comment", 1, 200},
                {"Comment 100", 100, 200},
                {"Invalid zero", 0, 404},
                {"Beyond range", 501, 404},
                {"Last comment", 500, 200}
        };
    }

    @Test(dataProvider = "commentCases", groups = {"comments"})
    public void testComments(String scenario, int id, int status) {
        checkEndpoint("/comments/", id, status);
    }

    // COMMON VALIDATION METHOD
    public void checkEndpoint(String endpoint, int id, int status) {

        if (status == 200) {
            given()
                    .spec(requestSpec)
                    .when()
                    .get(endpoint + id)
                    .then()
                    .spec(ResponseSpecs.commonResponseSpec())
                    .body("id", equalTo(id));
        } else {
            given()
                    .spec(requestSpec)
                    .when()
                    .get(endpoint + id)
                    .then()
                    .statusCode(status);
        }
    }
}
