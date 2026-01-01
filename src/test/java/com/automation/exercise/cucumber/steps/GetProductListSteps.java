package com.automation.exercise.cucumber.steps;

import com.automation.exercise.productinfo.ProductInfoSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;



public class GetProductListSteps {
    @Steps
    ProductInfoSteps productInfoSteps;

    @Given("I will get the response of product api")
    public void i_will_get_the_response_of_product_api() {
        productInfoSteps.getProductsList();
    }

    @And("validate the success response")
    public void validate_the_success_response() {
        productInfoSteps.validateStatusCode(200);
    }

    @Then("validate products list exists and not empty")
    public void validate_products_list_exists_and_not_empty() {
        productInfoSteps.validateProductsListExistsAndNotEmpty();
    }

    @Then("validate product response types")
    public void validateProductResponseTypes() {
        productInfoSteps.validateProductResponseTypes();
    }

    @And("validate no duplicate ids and mandatory fields")
    public void validateNoDuplicateIdsAndMandatoryFields() {
        productInfoSteps.validateNoDuplicateIdsAndMandatoryFields();
    }

    @Given("I send a POST request to products api")
    public void i_send_a_post_request_to_products_api() {
        productInfoSteps.postProductsList();
    }

    @Then("validate method not allowed response")
    public void validate_method_not_allowed_response() {
        productInfoSteps.validateMethodNotAllowedResponse();
    }
    @When("I send a POST request to search products without search parameter")
    public void iSendPostRequestToSearchProductsWithoutSearchParameter() {
        productInfoSteps.postSearchProductWithoutParameter();
    }

    @Then("the API should return bad request error for search product")
    public void theApiShouldReturnBadRequestErrorForSearchProduct() {
        productInfoSteps.validateSearchProductBadRequestResponse();
    }

}
