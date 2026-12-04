package com.abnamro.assignment.stepdefinitions;

import com.abnamro.assignment.context.ScenarioContext;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

/**
 * Reusable assertion steps that apply across all feature files.
 */
public class CommonSteps {

    private final ScenarioContext scenarioContext;

    public CommonSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        Response response = scenarioContext.getLastResponse();
        int actualStatusCode = response.statusCode();

        scenarioContext.getScenario().log(
                "Expected status: " + expectedStatusCode + "\n"
                        + "Actual status: " + actualStatusCode + "\n"
                        + "Response body:\n" + response.getBody().asPrettyString()
        );

        assertThat(actualStatusCode, equalTo(expectedStatusCode));
    }
}