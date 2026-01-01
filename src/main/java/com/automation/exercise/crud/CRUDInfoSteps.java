package com.automation.exercise.crud;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;

import java.util.Map;
import java.util.UUID;

public class CRUDInfoSteps {

    private Response response;

    /* ------------------ UTILITY (UNIQUE EMAIL) ------------------ */
    private String generateUniqueEmail() {
        return "user_" + UUID.randomUUID() + "@example.com";
    }

    /* ------------------ CREATE ACCOUNT ------------------ */
    @Step
    public void createAccountWithDetails(Map<String, String> userData) {

        String email = userData.get("email");
        if (email == null || email.equalsIgnoreCase("AUTO")) {
            email = generateUniqueEmail();
        }

        // Store for reuse in GET/PUT/DELETE
        Serenity.setSessionVariable("USER_EMAIL").to(email);
        Serenity.setSessionVariable("USER_PASSWORD").to(userData.get("password"));

        response = SerenityRest.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("name", userData.get("name"))
                .formParam("email", email)
                .formParam("password", userData.get("password"))
                .formParam("title", userData.get("title"))
                .formParam("birth_date", userData.get("birth_date"))
                .formParam("birth_month", userData.get("birth_month"))
                .formParam("birth_year", userData.get("birth_year"))
                .formParam("firstname", userData.get("firstname"))
                .formParam("lastname", userData.get("lastname"))
                .formParam("address1", userData.get("address1"))
                .formParam("country", userData.get("country"))
                .formParam("state", userData.get("state"))
                .formParam("city", userData.get("city"))
                .formParam("mobile_number", userData.get("mobile_number"))
                .formParam("zipcode", userData.get("zipcode"))
                .when()
                .post("https://automationexercise.com/api/createAccount");

        response.then().log().all();
    }

    @Step
    public void validateAccountCreatedSuccessfully() {
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(201, jsonPath.getInt("responseCode"));
        Assert.assertEquals("User created!", jsonPath.getString("message"));
    }

    /* ------------------ GET USER DETAILS ------------------ */
    @Step
    public void getUserDetailsByEmail() {

        String email = Serenity.sessionVariableCalled("USER_EMAIL");

        response = SerenityRest.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .queryParam("email", email)
                .when()
                .get("https://automationexercise.com/api/getUserDetailByEmail");

        response.then().log().all();
    }

    @Step
    public void validateUserDetails(String expectedName, String expectedCity) {
        JsonPath jsonPath = response.jsonPath();

        Assert.assertEquals(200, jsonPath.getInt("responseCode"));
        Assert.assertEquals(expectedName, jsonPath.getString("user.name"));
        Assert.assertEquals(expectedCity, jsonPath.getString("user.city"));
    }

    /* ------------------ UPDATE ACCOUNT ------------------ */
    @Step
    public void updateAccountWithDetails(Map<String, String> userData) {

        String email = Serenity.sessionVariableCalled("USER_EMAIL");
        String password = Serenity.sessionVariableCalled("USER_PASSWORD");

        response = SerenityRest.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("name", userData.get("name"))
                .formParam("email", email)
                .formParam("password", password)
                .formParam("title", userData.get("title"))
                .formParam("birth_date", userData.get("birth_date"))
                .formParam("birth_month", userData.get("birth_month"))
                .formParam("birth_year", userData.get("birth_year"))
                .formParam("firstname", userData.get("firstname"))
                .formParam("lastname", userData.get("lastname"))
                .formParam("company", userData.get("company"))
                .formParam("address1", userData.get("address1"))
                .formParam("address2", userData.get("address2"))
                .formParam("country", userData.get("country"))
                .formParam("zipcode", userData.get("zipcode"))
                .formParam("state", userData.get("state"))
                .formParam("city", userData.get("city"))
                .formParam("mobile_number", userData.get("mobile_number"))
                .when()
                .put("https://automationexercise.com/api/updateAccount");

        response.then().log().all();
    }

    @Step
    public void validateAccountUpdatedSuccessfully() {
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(200, jsonPath.getInt("responseCode"));
        Assert.assertEquals("User updated!", jsonPath.getString("message"));
    }

    /* ------------------ DELETE ACCOUNT ------------------ */
    @Step
    public void deleteAccount() {

        String email = Serenity.sessionVariableCalled("USER_EMAIL");
        String password = Serenity.sessionVariableCalled("USER_PASSWORD");

        response = SerenityRest.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .delete("https://automationexercise.com/api/deleteAccount");

        response.then().log().all();
    }

    @Step
    public void validateAccountDeletedSuccessfully() {
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(200, jsonPath.getInt("responseCode"));
        Assert.assertEquals("Account deleted!", jsonPath.getString("message"));
    }
}
