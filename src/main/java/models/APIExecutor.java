package models;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class APIExecutor implements TransactionExecutor {
    public final RequestSpecification requestSec;

    public APIExecutor(RequestSpecification requestSec) {
        this.requestSec = requestSec;
    }



    @Override
    public String execute(ValidationScenario scenario) {
        RestAssured.given()
                .spec(requestSec)
                .body("")
                .when()
                .post("")
                .then()
                .statusCode(202)
                .extract()
                .path("transactionID");
        return null;
    }
}
