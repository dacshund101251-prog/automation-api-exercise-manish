package com.automation.exercise.cucumber.steps;

import com.automation.exercise.logininfo.LoginInfoSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class LoginStepsDefinition {

        @Steps
    LoginInfoSteps loginInfoSteps;

        @When("I send a POST request to verify login with email {string} and password {string}")
        public void iSendPostRequestToVerifyLogin(String email, String password) {
            loginInfoSteps.postVerifyLogin(email, password);
        }

        @Then("the API should return user exists message")
        public void theApiShouldReturnUserExistsMessage() {
            loginInfoSteps.validateVerifyLoginSuccessResponse();
        }

    @When("I send a POST request to verify login without email parameter and password {string}")
    public void iSendPostRequestToVerifyLoginWithoutEmail(String password) {
        loginInfoSteps.postVerifyLoginWithoutEmail(password);
    }

    @Then("the API should return missing email or password error")
    public void theApiShouldReturnMissingEmailOrPasswordError() {
        loginInfoSteps.validateVerifyLoginMissingEmailResponse();
    }

    @When("I send a DELETE request to verify login with email {string} and password {string}")
    public void iSendDeleteRequestToVerifyLogin(String email, String password) {
        loginInfoSteps.deleteVerifyLogin(email, password);
    }

    @Then("the API should return method not allowed error")
    public void theApiShouldReturnMethodNotAllowedError() {
        loginInfoSteps.validateVerifyLoginMethodNotAllowedResponse();
    }
    @Then("the API should return user not found error")
    public void theApiShouldReturnUserNotFoundError() {
        loginInfoSteps.validateVerifyLoginUserNotFoundResponse();
    }

}
