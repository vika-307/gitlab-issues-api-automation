package com.abnamro.assignment.context;

import io.cucumber.java.Scenario;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds state shared across step definitions within a single Cucumber scenario.
 * A fresh instance is created per scenario and injected via PicoContainer.
 */
public class ScenarioContext {

    private Scenario scenario;
    private Response lastResponse;
    private final List<Integer> createdIssueIids = new ArrayList<>();

    public Scenario getScenario() {
        return scenario;
    }

    public void setScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    public Response getLastResponse() {
        return lastResponse;
    }

    public void setLastResponse(Response response) {
        this.lastResponse = response;
    }

    public void trackCreatedIssue(int issueIid) {
        createdIssueIids.add(issueIid);
    }

    public List<Integer> getCreatedIssueIids() {
        return createdIssueIids;
    }

    public Integer getLastCreatedIssueIid() {
        return createdIssueIids.isEmpty() ? null : createdIssueIids.get(createdIssueIids.size() - 1);
    }
}