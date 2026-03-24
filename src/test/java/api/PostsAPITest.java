package api;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

import static io.restassured.RestAssured.given;

public class PostsAPITest {

    private static ExtentReports extent;
    private ExtentTest test;

    // ===================== REPORT SETUP =====================

    @BeforeSuite
    public void setupReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("APITestReport.html");
        spark.config().setReportName("API Automation Report");
        spark.config().setDocumentTitle("Rest Assured Test Results");

        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @AfterSuite
    public void tearDownReport() {
        extent.flush();
    }

    // ===================== BASE URI SETUP =====================

    @BeforeClass
    public void setupBaseURI() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    // ===================== FAILURE HANDLING =====================

    @AfterMethod
    public void getTestResult(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail("Test Failed: " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        }
    }

    // ===================== GET TEST =====================

    @Test(priority = 1)
    public void testGETPosts() {

        test = extent.createTest("GET /posts Test");

        Response response = given()
                .log().all()   // log request
                .when()
                .get("/posts")
                .then()
                .log().all()   // log response
                .extract()
                .response();

        test.info("Status Code: " + response.getStatusCode());
        test.info("Response Time: " + response.getTime() + " ms");
        test.info("Response Body:<pre>" + response.asPrettyString() + "</pre>");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.asString().contains("userId"));
    }

    // ===================== POST TEST =====================

    @Test(priority = 2)
    public void testPOSTPost() {

        test = extent.createTest("POST /posts Test");

        String requestBody = """
                {
                  "title": "My New Post",
                  "body": "This is a sample post",
                  "userId": 1
                }
                """;

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .log().all()
                .when()
                .post("/posts")
                .then()
                .log().all()
                .extract()
                .response();

        test.info("Status Code: " + response.getStatusCode());
        test.info("Response Time: " + response.getTime() + " ms");
        test.info("Response Body:<pre>" + response.asPrettyString() + "</pre>");

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertTrue(response.asString().contains("id"));
    }

    // ===================== PUT TEST =====================

    @Test(priority = 3)
    public void testPUTPost() {

        test = extent.createTest("PUT /posts/1 Test");

        String requestBody = """
                {
                  "id": 1,
                  "title": "Updated Post",
                  "body": "This post has been updated",
                  "userId": 1
                }
                """;

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .log().all()
                .when()
                .put("/posts/1")
                .then()
                .log().all()
                .extract()
                .response();

        test.info("Status Code: " + response.getStatusCode());
        test.info("Response Time: " + response.getTime() + " ms");
        test.info("Response Body:<pre>" + response.asPrettyString() + "</pre>");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.asString().contains("Updated Post"));
    }

    // ===================== DELETE TEST =====================

    @Test(priority = 4)
    public void testDELETEPost() {

        test = extent.createTest("DELETE /posts/1 Test");

        Response response = given()
                .log().all()
                .when()
                .delete("/posts/1")
                .then()
                .log().all()
                .extract()
                .response();

        String responseBody = response.getBody().asString().trim();

        test.info("Status Code: " + response.getStatusCode());
        test.info("Response Time: " + response.getTime() + " ms");
        test.info("Response Body:<pre>" + responseBody + "</pre>");

        Assert.assertEquals(response.getStatusCode(), 200);

        boolean isEmpty = "{}".equals(responseBody) || "[]".equals(responseBody);
        Assert.assertTrue(isEmpty, "Response body should be empty but found: " + responseBody);
    }
}
