Feature: Issue delete edge cases

  Background:
    Given I create an issue with title "QA delete edge case issue" and description "Created by automated test"
    And the response status code should be 201

  @EdgeCase @Delete
  Scenario: Delete a non-existent issue
    When I attempt to delete issue with iid 999999999
    Then the response status code should be 404

  @EdgeCase @Delete
  Scenario: Delete the same issue twice
    Given I delete the issue
    And the response status code should be 204
    When I delete the issue
    Then the response status code should be 404