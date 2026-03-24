package api;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class BaseClass {

    @Test
    public void testBaseURI() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        System.out.println("Base URI set successfully");
    }
}
