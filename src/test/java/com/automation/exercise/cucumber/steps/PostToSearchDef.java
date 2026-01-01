package com.automation.exercise.cucumber.steps;

import com.automation.exercise.productinfo.SearchProductSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.annotations.Steps;

public class PostToSearchDef {
    @Steps
    SearchProductSteps searchProductSteps;

       @Given("I search product with value {string}")
     public void i_search_product_with_value(String value) {
        searchProductSteps.postSearchProduct(value);
    }

    @Then("I validate success response and products list exists and not empty")
    public void i_validate_success_response_and_products_list_exists_and_not_empty() {
        searchProductSteps.validateSuccessResponse();
    }

             @And("I validate each product matches search keywords")
    public void i_validate_each_product_matches_search_keywords() {
        String[] keywords = {"tshirt", "t-shirt", "t shirt"};
        searchProductSteps.validateProductsWithKeywords(keywords);
    }

    @Then("I validate missing parameter returns proper error")
    public void i_validate_missing_parameter_returns_proper_error() {
        searchProductSteps.validateMissingParameterError();
    }

      @Then("I validate empty search value returns empty products")
    public void i_validate_empty_search_value_returns_empty_products() {
        searchProductSteps.validateEmptySearchResponse();
    }
}
