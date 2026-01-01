package com.automation.exercise.testsuite;

import com.automation.exercise.constant.EndPoints;
import com.automation.exercise.testbase.TestBase;
import com.automation.exercise.utils.TestUtils;
import io.restassured.path.json.JsonPath;
import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(SerenityRunner.class)
public class PostProductsListTest extends TestBase {

    @Test
    public void postProductsListShouldReturn405() {

        // Act
        String response = SerenityRest.given()
                .when()
                .post(EndPoints.POST_PRODUCTS_LIST)
                .then()
                .log().all()
                .statusCode(200) // API wraps 405 inside JSON
                .extract()
                .asString();

        // Convert response to JsonPath using utility
        JsonPath jsonPath = TestUtils.toJsonPath(response);

        // Assert
        Assert.assertEquals("Response code should be 405",
                405, jsonPath.getInt("responseCode"));

        Assert.assertEquals("Message mismatch",
                "This request method is not supported.",
                jsonPath.getString("message"));
    }
}
