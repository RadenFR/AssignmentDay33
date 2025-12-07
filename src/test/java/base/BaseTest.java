package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import utilss.ConfigReader;

public class BaseTest {
    @BeforeClass
    public void setUp() {
        String baseUrl = ConfigReader.getProperty("baseUrl");
        RestAssured.baseURI = baseUrl;
    }
}
