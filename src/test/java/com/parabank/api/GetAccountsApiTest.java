package com.parabank.api;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetAccountsApiTest {

    @BeforeClass
    public void init() {
        RestAssured.baseURI = "https://parabank.parasoft.com";
        RestAssured.basePath = "/parabank/services/bank";
    }

    @Test
    public void getAccountsForCustomer() {
        given()
            .pathParam("id", 12212)
        .when()
            .get("/customers/{id}/accounts")
        .then()
            .statusCode(200)
            .body("size()", greaterThanOrEqualTo(0));
    }
}
