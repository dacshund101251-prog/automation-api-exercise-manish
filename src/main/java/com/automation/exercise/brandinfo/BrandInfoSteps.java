package com.automation.exercise.brandinfo;
import com.automation.exercise.constant.EndPoints;
import com.automation.exercise.utils.TestUtils;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class BrandInfoSteps {

    private ValidatableResponse response;
    private JsonPath jsonPath;
    private List<Object> brandsBefore;
    private List<Object> brandsAfter;


    @Step
    public void getBrandsList() {
        response = SerenityRest.given()
                .when()
                .get(EndPoints.GET_BRANDS_LIST)
                .then();
    }

    @Step
    public void validateStatusCode(int expectedStatusCode) {
                response
                .log().all()
                .statusCode(expectedStatusCode);
    }

    @Step
    public void validateBrandsListExistsAndNotEmpty() {
        String responseBody = response
                .log().all()
                .extract()
                .asString();

        jsonPath = TestUtils.toJsonPath(responseBody);

        List<Object> brands = jsonPath.getList("brands");

        Assert.assertNotNull("Brands array is null", brands);
        Assert.assertFalse("Brands array is empty", brands.isEmpty());
    }

    @Step
    public void validateBrandResponseTypes() {
        List<Map<String, Object>> brands = jsonPath.getList("brands");

        for (Map<String, Object> brand : brands) {
            Assert.assertTrue("Brand id is not Integer",
                    brand.get("id") instanceof Integer);
            Assert.assertTrue("Brand name is not String",
                    brand.get("brand") instanceof String);
        }
    }

    @Step
    public void validateNoDuplicateBrandIds() {
        List<Integer> brandIds = jsonPath.getList("brands.id");
        Set<Integer> uniqueIds = new HashSet<>(brandIds);

        Assert.assertEquals(
                "Duplicate brand IDs found",
                brandIds.size(),
                uniqueIds.size()
        );
    }
    @Step
    public void storeCurrentBrandsList() {
        String responseBody = SerenityRest.given()
                .when()
                .get(EndPoints.GET_BRANDS_LIST)
                .then()
                .statusCode(200)
                .extract()
                .asString();

        brandsBefore = TestUtils.toJsonPath(responseBody).getList("brands");
    }

    // ---------- PUT ----------

    @Step
    public void putBrandsList() {
        response = SerenityRest.given()
                .when()
                .put(EndPoints.PUT_BRANDS_LIST)
                .then()
                .log().all()
                .statusCode(200); // API wraps 405 inside JSON
    }

    @Step
    public void validatePutMethodNotAllowedForBrands() {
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
        );
    }

    @Step
    public void validateBrandsListUnchanged() {
        String responseBody = SerenityRest.given()
                .when()
                .get(EndPoints.GET_BRANDS_LIST)
                .then()
                .statusCode(200)
                .extract()
                .asString();

        brandsAfter = TestUtils.toJsonPath(responseBody).getList("brands");

        Assert.assertEquals(
                "Brands list changed after PUT!",
                brandsBefore,
                brandsAfter
        );
    }

}

