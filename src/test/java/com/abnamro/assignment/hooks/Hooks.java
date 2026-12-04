package com.abnamro.assignment.hooks;

import com.abnamro.assignment.config.GitLabConfig;
import com.abnamro.assignment.context.ScenarioContext;
import com.abnamro.assignment.support.ApiSpec;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import static io.restassured.RestAssured.given;

/**
 * Captures the running scenario for report logging, and deletes any issues
 * created during the scenario so the sandbox project doesn't accumulate test data.
 */
public class Hooks {

    private final GitLabConfig config;
    private final ScenarioContext scenarioContext;

    public Hooks(GitLabConfig config, ScenarioContext scenarioContext) {
        this.config = config;
        this.scenarioContext = scenarioContext;
    }

    @Before
    public void captureScenario(Scenario scenario) {
        scenarioContext.setScenario(scenario);
    }

    @After
    public void cleanupCreatedIssues() {
        for (Integer issueIid : scenarioContext.getCreatedIssueIids()) {
            // Intentionally disabled: keeps created issues visible in GitLab for manual review.
            // Uncomment to auto-delete every issue created during the scenario.

//            given()
//                    .spec(ApiSpec.build(config))
//                    .when()
//                    .delete("/projects/" + config.projectId() + "/issues/" + issueIid);
        }
    }
}