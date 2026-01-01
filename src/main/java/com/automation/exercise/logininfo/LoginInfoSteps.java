package com.automation.exercise.logininfo;

import com.automation.exercise.constant.EndPoints;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;

public class LoginInfoSteps {
    private ValidatableResponse response;
    private ValidatableResponse responseput;
    private JsonPath jsonPath;
    @Step
    public void postVerifyLogin(String email, String password) {
        response = SerenityRest.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .post(EndPoints.POST_EMAIL_CHECK) // Make sure EndPoints class has this constant
                .then()
                .log().all()
                .statusCode(200); // API wraps success/error inside JSON
    }

    @Step
    public void validateVerifyLoginSuccessResponse() {
        JsonPath jsonPath = response.extract().jsonPath();

        Assert.assertEquals(
                "Response code should be 200",
                200,
                jsonPath.getInt("responseCode")
        );

        Assert.assertEquals(
                "Message mismatch",
                "User exists!",
                jsonPath.getString("message")
        );
    }

    @Step
    public void postVerifyLoginWithoutEmail(String password) {
        response = SerenityRest.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                // No email parameter
                .formParam("password", password)
                .when()
                .post(EndPoints.POST_EMAIL_CHECK)
                .then()
                .log().all()
                .statusCode(200); // API wraps error in JSON
    }

    @Step
    public void validateVerifyLoginMissingEmailResponse() {
        JsonPath jsonPath = response.extract().jsonPath();

        Assert.assertEquals(
                "Response code should be 400",
                400,
                jsonPath.getInt("responseCode"));

        Assert.assertEquals(
                "Message mismatch",
                "Bad request, email or password parameter is missing in POST request.",
                jsonPath.getString("message")
        );  }

    @Step
    public void deleteVerifyLogin(String email, String password) {
        response = SerenityRest.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .delete(EndPoints.POST_EMAIL_CHECK)
                .then()
                .log().all()
                .statusCode(200); // API wraps 405 inside JSON
    }

    @Step
    public void validateVerifyLoginMethodNotAllowedResponse() {
        JsonPath jsonPath = response.extract().jsonPath();

        Assert.assertEquals(
                "Response code should be 405",
                405,
                jsonPath.getInt("responseCode")
        );

        Assert.assertEquals(
                "Message mismatch",
                "This request method is not supported.",
                jsonPath.getString("message")
        );    }
    @Step
    public void validateVerifyLoginUserNotFoundResponse() {
        JsonPath jsonPath = response.extract().jsonPath();

        Assert.assertEquals(
                "Response code should be 404",
                404,
                jsonPath.getInt("responseCode")
        );

        Assert.assertEquals(
                "Message mismatch",
                "User not found!",
                jsonPath.getString("message")
        );
    }

}
