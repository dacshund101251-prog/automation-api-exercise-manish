package com.automation.exercise.cucumber.steps;

import com.automation.exercise.brandinfo.BrandInfoSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class BrandStepDefinitions {

    @Steps
    BrandInfoSteps brandInfoSteps;

    @When("I request the brands list")
    public void iRequestTheBrandsList() {
        brandInfoSteps.getBrandsList();
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int statusCode) {
        brandInfoSteps.validateStatusCode(statusCode);
    }

    @Then("the brands list should exist and not be empty")
    public void theBrandsListShouldExistAndNotBeEmpty() {
        brandInfoSteps.validateBrandsListExistsAndNotEmpty();
    }

    @Then("each brand should have valid id and name")
    public void eachBrandShouldHaveValidIdAndName() {
        brandInfoSteps.validateBrandResponseTypes();
    }

    @Then("there should be no duplicate brand ids")
    public void thereShouldBeNoDuplicateBrandIds() {
        brandInfoSteps.validateNoDuplicateBrandIds();
    }

    // ---------- GIVEN ----------

    @Given("I store the current brands list")
    public void iStoreTheCurrentBrandsList() {
        brandInfoSteps.storeCurrentBrandsList();
    }

    // ---------- WHEN ----------

    @When("I send a PUT request to the brands list endpoint")
    public void iSendPutRequestToBrandsList() {
        brandInfoSteps.putBrandsList();
    }

    // ---------- THEN ----------

    @Then("the API should return method not allowed for brands")
    public void theApiShouldReturnMethodNotAllowedForBrands() {
        brandInfoSteps.validatePutMethodNotAllowedForBrands();
    }

    @And("the brands list should remain unchanged")
    public void theBrandsListShouldRemainUnchanged() {
        brandInfoSteps.validateBrandsListUnchanged();
    }
}
