package com.automation.exercise.productinfo;

import com.automation.exercise.constant.EndPoints;
import com.automation.exercise.utils.TestUtils;
import io.restassured.path.json.JsonPath;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;

import java.util.List;
import java.util.Map;

public class SearchProductSteps {

    private String response;
    private JsonPath jsonPath;
    private List<Object> brandsBefore;
    private List<Object> brandsAfter;

    @Step
    public void postSearchProduct(String searchValue) {
        if (searchValue != null) {
            response = SerenityRest.given()
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .formParam("search_product", searchValue)
                    .when()
                    .post(EndPoints.POST_SEARCH_PRODUCTS)
                    .then()
                    .statusCode(200)
                    .extract()
                    .asString();
        } else {
            // Missing parameter case
            response = SerenityRest.given()
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .when()
                    .post(EndPoints.POST_SEARCH_PRODUCTS)
                    .then()
                    .statusCode(200)
                    .extract()
                    .asString();
        }

        jsonPath = new JsonPath(response);
    }

    @Step
    public void validateSuccessResponse() {
        Assert.assertNotNull("responseCode is missing in response", jsonPath.get("responseCode"));
        List<Object> products = jsonPath.getList("products");
        Assert.assertNotNull("Products array is missing in response", products);
        Assert.assertTrue("Products array should not be empty", products.size() > 0);
    }

    @Step
    public void validateProductsWithKeywords(String[] searchKeywords) {
        List<Map<String, Object>> products = jsonPath.getList("products");

        for (Map<String, Object> product : products) {
            Assert.assertNotNull("Product id is missing", product.get("id"));
            Assert.assertNotNull("Product name is missing", product.get("name"));
            Assert.assertNotNull("Product price is missing", product.get("price"));
            Assert.assertNotNull("Product brand is missing", product.get("brand"));
            Assert.assertNotNull("Product category is missing", product.get("category"));

            String productName = product.get("name").toString().toLowerCase();
            boolean matchesKeyword = false;
            for (String keyword : searchKeywords) {
                if (productName.contains(keyword.toLowerCase())) {
                    matchesKeyword = true;
                    break;
                }
            }
            Assert.assertTrue("Product name does not match search keywords: " + productName, matchesKeyword);
        }
    }

    @Step
    public void validateMissingParameterError() {
        Assert.assertNotNull("responseCode is missing", jsonPath.get("responseCode"));
        Assert.assertEquals("Expected error code for missing parameter", 400, jsonPath.getInt("responseCode"));

        String message = jsonPath.getString("message");
        Assert.assertNotNull("Error message is missing", message);
        Assert.assertTrue("Unexpected error message",
                message.toLowerCase().contains("missing") || message.toLowerCase().contains("required"));
    }

    @Step
    public void validateEmptySearchResponse() {
        Assert.assertNotNull("responseCode is missing", jsonPath.get("responseCode"));
        List<Object> products = jsonPath.getList("products");
        Assert.assertNotNull("Products array is missing", products);
        Assert.assertTrue("Products array should be empty for empty search", products.isEmpty());
    }




        // ---------- PRECONDITION ----------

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
                    .statusCode(200).toString(); // API wraps 405 inside JSON
        }

        @Step
        public void validatePutMethodNotAllowedForBrands() {
            jsonPath = new JsonPath(response);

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

        // ---------- POST-CONDITION ----------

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
