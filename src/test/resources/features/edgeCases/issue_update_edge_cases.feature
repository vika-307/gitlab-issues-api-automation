Feature: Issue update edge cases

  Background:
    Given I create an issue with title "QA update edge case issue" and description "Created by automated test"
    And the response status code should be 201

  @EdgeCase @Update
  Scenario: Update a non-existent issue
    When I update issue with iid 999999999 title to "Should not work"
    Then the response status code should be 404

  @EdgeCase @Update
  Scenario: Update issue with a blank title
    When I update the issue title to ""
    Then the response status code should be 400