package com.abnamro.assignment.stepdefinitions;

import com.abnamro.assignment.config.GitLabConfig;
import com.abnamro.assignment.context.ScenarioContext;
import com.abnamro.assignment.support.ApiSpec;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.cucumber.java.en.Given;

import java.util.HashMap;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class IssueCrudSteps {

    private final GitLabConfig config;
    private final ScenarioContext scenarioContext;

    public IssueCrudSteps(GitLabConfig config, ScenarioContext scenarioContext) {
        this.config = config;
        this.scenarioContext = scenarioContext;
    }

    @When("I list issues for the project")
    public void iListIssuesForTheProject() {
        Response response = given()
                .spec(ApiSpec.build(config))
                .when()
                .get("/projects/" + config.projectId() + "/issues");

        scenarioContext.setLastResponse(response);

        scenarioContext.getScenario().log(
                "GET /projects/" + config.projectId() + "/issues\n"
                        + "Status: " + response.statusCode() + "\n"
                        + "Response body:\n" + response.getBody().asPrettyString()
        );
    }

    @Given("I create an issue with title {string} and description {string}")
    public void iCreateAnIssueWithTitleAndDescription(String title, String description) {
        Map<String, String> body = new HashMap<>();
        body.put("title", title);
        body.put("description", description);

        Response response = given()
                .spec(ApiSpec.build(config))
                .body(body)
                .when()
                .post("/projects/" + config.projectId() + "/issues");

        scenarioContext.setLastResponse(response);
        int issueIid = response.jsonPath().getInt("iid");
        scenarioContext.trackCreatedIssue(issueIid);

        scenarioContext.getScenario().log(
                "POST /projects/" + config.projectId() + "/issues\n"
                        + "Status: " + response.statusCode() + "\n"
                        + "Response body:\n" + response.getBody().asPrettyString()
        );
    }

    @When("I update the issue title to {string}")
    public void iUpdateTheIssueTitleTo(String newTitle) {
        int issueIid = scenarioContext.getLastCreatedIssueIid();

        Map<String, String> body = new HashMap<>();
        body.put("title", newTitle);

        Response response = given()
                .spec(ApiSpec.build(config))
                .body(body)
                .when()
                .put("/projects/" + config.projectId() + "/issues/" + issueIid);

        scenarioContext.setLastResponse(response);

        scenarioContext.getScenario().log(
                "PUT /projects/" + config.projectId() + "/issues/" + issueIid + "\n"
                        + "Status: " + response.statusCode() + "\n"
                        + "Response body:\n" + response.getBody().asPrettyString()
        );
    }

    @When("I delete the issue")
    public void iDeleteTheIssue() {
        int issueIid = scenarioContext.getLastCreatedIssueIid();

        Response response = given()
                .spec(ApiSpec.build(config))
                .when()
                .delete("/projects/" + config.projectId() + "/issues/" + issueIid);

        scenarioContext.setLastResponse(response);

        scenarioContext.getScenario().log(
                "DELETE /projects/" + config.projectId() + "/issues/" + issueIid + "\n"
                        + "Status: " + response.statusCode()
        );
    }


    @When("I get the created issue")
    public void iGetTheCreatedIssue() {
        int issueIid = scenarioContext.getLastCreatedIssueIid();

        Response response = given()
                .spec(ApiSpec.build(config))
                .when()
                .get("/projects/" + config.projectId() + "/issues/" + issueIid);

        scenarioContext.setLastResponse(response);

        scenarioContext.getScenario().log(
                "GET /projects/" + config.projectId() + "/issues/" + issueIid + "\n"
                        + "Status: " + response.statusCode() + "\n"
                        + "Response body:\n" + response.getBody().asPrettyString()
        );
    }

    @When("I attempt to create an issue with title {string}")
    public void iAttemptToCreateAnIssueWithTitle(String title) {
        Map<String, String> body = new HashMap<>();
        body.put("title", title);

        Response response = given()
                .spec(ApiSpec.build(config))
                .body(body)
                .when()
                .post("/projects/" + config.projectId() + "/issues");

        scenarioContext.setLastResponse(response);

        if (response.statusCode() == 201) {
            int issueIid = response.jsonPath().getInt("iid");
            scenarioContext.trackCreatedIssue(issueIid);
        }

        scenarioContext.getScenario().log(
                "POST /projects/" + config.projectId() + "/issues\n"
                        + "Status: " + response.statusCode() + "\n"
                        + "Response body:\n" + response.getBody().asPrettyString()
        );
    }

    @When("I get issue with iid {int}")
    public void iGetIssueWithIid(int issueIid) {
        Response response = given()
                .spec(ApiSpec.build(config))
                .when()
                .get("/projects/" + config.projectId() + "/issues/" + issueIid);

        scenarioContext.setLastResponse(response);

        scenarioContext.getScenario().log(
                "GET /projects/" + config.projectId() + "/issues/" + issueIid + "\n"
                        + "Status: " + response.statusCode() + "\n"
                        + "Response body:\n" + response.getBody().asPrettyString()
        );
    }

    @When("I update issue with iid {int} title to {string}")
    public void iUpdateIssueWithIidTitleTo(int issueIid, String newTitle) {
        Map<String, String> body = new HashMap<>();
        body.put("title", newTitle);

        Response response = given()
                .spec(ApiSpec.build(config))
                .body(body)
                .when()
                .put("/projects/" + config.projectId() + "/issues/" + issueIid);

        scenarioContext.setLastResponse(response);

        scenarioContext.getScenario().log(
                "PUT /projects/" + config.projectId() + "/issues/" + issueIid + "\n"
                        + "Status: " + response.statusCode() + "\n"
                        + "Response body:\n" + response.getBody().asPrettyString()
        );
    }

    @When("I attempt to delete issue with iid {int}")
    public void iAttemptToDeleteIssueWithIid(int issueIid) {
        Response response = given()
                .spec(ApiSpec.build(config))
                .when()
                .delete("/projects/" + config.projectId() + "/issues/" + issueIid);

        scenarioContext.setLastResponse(response);

        scenarioContext.getScenario().log(
                "DELETE /projects/" + config.projectId() + "/issues/" + issueIid + "\n"
                        + "Status: " + response.statusCode()
        );
    }
}