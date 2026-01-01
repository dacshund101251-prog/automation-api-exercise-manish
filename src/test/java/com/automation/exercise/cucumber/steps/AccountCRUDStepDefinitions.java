package com.automation.exercise.cucumber.steps;

import com.automation.exercise.crud.CRUDInfoSteps;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import java.util.Map;

public class AccountCRUDStepDefinitions {
    @Steps
    CRUDInfoSteps crudInfoSteps;
    @When("I send a POST request to create account with the following details")
    public void iSendPostRequestToCreateAccountWithDetails(DataTable dataTable) {

        Map<String, String> userData =
                dataTable.asMap(String.class, String.class);

        crudInfoSteps.createAccountWithDetails(userData);
//        crudInfoSteps.validateHttpStatusCode(200);
    }

    @Then("the account should be created successfully")
    public void theAccountShouldBeCreatedSuccessfully() {
        crudInfoSteps.validateAccountCreatedSuccessfully();
    }

    @When("I send a PUT request to update account with the following details")
    public void iSendPutRequestToUpdateAccountWithDetails(DataTable dataTable) {

        Map<String, String> userData =
                dataTable.asMap(String.class, String.class);

        crudInfoSteps.updateAccountWithDetails(userData);
    }

    @Then("the account should be updated successfully")
    public void theAccountShouldBeUpdatedSuccessfully() {
       crudInfoSteps.validateAccountUpdatedSuccessfully();
    }

    @When("I send a GET request to retrieve user details by email")
    public void iSendGETRequestToRetrieveUserDetails() {
        crudInfoSteps.getUserDetailsByEmail();
    }

    @Then("the response should contain name {string} and city {string}")
    public void theResponseShouldContainNameAndCity(String name, String city) {
        crudInfoSteps.validateUserDetails(name, city);
    }
    @When("I send a DELETE request to delete the account")
    public void iSendADELETERequestToDeleteTheAccount() {
        crudInfoSteps.deleteAccount();
    }

    @Then("the account should be deleted successfully")
    public void theAccountShouldBeDeletedSuccessfully() {
       crudInfoSteps.validateAccountDeletedSuccessfully();
    }


}
