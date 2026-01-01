package com.automation.exercise.productinfo;

import com.automation.exercise.constant.EndPoints;
import com.automation.exercise.utils.TestUtils;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ProductInfoSteps {
    private JsonPath jsonPath;
    private ValidatableResponse response;

        @Step
        public void getProductsList() {
            response = SerenityRest.given()
                    .when()
                    .get(EndPoints.GET_PRODUCTS_LIST)
                    .then();
        }

    @Step
    public void validateStatusCode(int expectedStatusCode) {
        response
                .log().all()
                .statusCode(expectedStatusCode);
    }

        @Step
        public void validateProductsListExistsAndNotEmpty() {

            // Log and extract response body
            String responseBody = response
                    .log().all()
                    .extract()
                    .asString();

            // Convert to JsonPath
            jsonPath = TestUtils.toJsonPath(responseBody);

            // Validate products array
            List<Object> products = jsonPath.getList("products");

            Assert.assertNotNull("Products array is null", products);
            Assert.assertFalse("Products array is empty", products.isEmpty());
        }


    @Test
    public void validateProductResponseTypes() {
        // Log and extract response body
        String responseBody = response
                .log().all()
                .extract()
                .asString();

        // Convert to JsonPath
        jsonPath = TestUtils.toJsonPath(responseBody);

        List<Map<String, Object>> products = jsonPath.getList("products");

        for (Map<String, Object> product : products) {
            Assert.assertTrue(product.get("id") instanceof Integer);
            Assert.assertTrue(product.get("name") instanceof String);
            Assert.assertTrue(product.get("price") instanceof String);
            Assert.assertTrue(product.get("brand") instanceof String);

            Map<String, Object> category = (Map<String, Object>) product.get("category");
            Assert.assertNotNull("Category is null", category);

            Map<String, Object> usertype = (Map<String, Object>) category.get("usertype");
            Assert.assertNotNull("Usertype is null", usertype);

            Assert.assertTrue(usertype.get("usertype") instanceof String);
            Assert.assertTrue(category.get("category") instanceof String);
        }
    }

    @Test
    public void validateNoDuplicateIdsAndMandatoryFields() {
        // Log and extract response body
        String responseBody = response
                .log().all()
                .extract()
                .asString();

        // Convert to JsonPath
        jsonPath = TestUtils.toJsonPath(responseBody);
        List<Map<String, Object>> products = jsonPath.getList("products");

        // Validate no duplicate product IDs
        List<Integer> productIds = jsonPath.getList("products.id");
        Set<Integer> uniqueIds = new HashSet<>(productIds);
        Assert.assertEquals("Duplicate product IDs found",
                productIds.size(), uniqueIds.size());

        // Validate mandatory fields
        for (int i = 0; i < products.size(); i++) {
            Assert.assertNotNull("Product id is null at index " + i,
                    jsonPath.getInt("products[" + i + "].id"));
            Assert.assertNotNull("Product name is null at index " + i,
                    jsonPath.getString("products[" + i + "].name"));
            Assert.assertNotNull("Product price is null at index " + i,
                    jsonPath.getString("products[" + i + "].price"));
            Assert.assertNotNull("Product brand is null at index " + i,
                    jsonPath.getString("products[" + i + "].brand"));
            Assert.assertNotNull("Product category is null at index " + i,
                    jsonPath.getMap("products[" + i + "].category"));
            Assert.assertNotNull("Product usertype is null at index " + i,
                    jsonPath.getString("products[" + i + "].category.usertype.usertype"));
            Assert.assertNotNull("Product category name is null at index " + i,
                    jsonPath.getString("products[" + i + "].category.category"));
        }
    }
    @Step
    public void postProductsList() {
        response = SerenityRest.given()
                .when()
                .post(EndPoints.POST_PRODUCTS_LIST)
                .then()
                .log().all()
                .statusCode(200); // API wraps 405 inside JSON
    }

    @Step
    public void validateMethodNotAllowedResponse() {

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
    public void postSearchProductWithoutParameter() {
        response = SerenityRest.given()
                .when()
                .post(EndPoints.POST_SEARCH_PRODUCTS)
                .then()
                .log().all()
                .statusCode(200); // API wraps 400 inside JSON
    }

    @Step
    public void validateSearchProductBadRequestResponse() {
        JsonPath jsonPath = response.extract().jsonPath();

        Assert.assertEquals(
                "Response code should be 400",
                400,
                jsonPath.getInt("responseCode")
        );

        Assert.assertEquals(
                "Message mismatch",
                "Bad request, search_product parameter is missing in POST request.",
                jsonPath.getString("message")
        );
    }


}
