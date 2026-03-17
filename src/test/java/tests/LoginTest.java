package tests;

import base.BaseAPI;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static base.BaseAPI.setup;
import static io.restassured.RestAssured.given;

public class LoginTest extends BaseAPI{

    @BeforeClass
    public void setupTest() {
        setup();
    }

    @Test
    public void loginAPI() {

        String requestBody = "{\n" +
                "\"mobile\":\"8811111112\",\n" +
                "\"password\":\"LocalByPass\"\n" +
                "}";

        RequestSpecification rs = RestAssured.given();

        rs.contentType(ContentType.JSON);

        rs.body(requestBody).log().all();

        Response response = rs.post("/api/gtw/v2/auth/login");
        System.out.println(response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }}