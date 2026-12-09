
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.filter.log.LogDetail.ALL;

public class BaseTest {

    protected RequestSpecification requestSpec;

    @BeforeClass
    public void setupRequest() {

        requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://jsonplaceholder.typicode.com")
                .setContentType("application/json")
                .log(ALL)
                .build();
    }
}
