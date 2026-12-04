Feature: Issue CRUD operations
  As a user of the GitLab Issues API
  I want to create, read, update, and delete issues
  So that I can manage work items in a project

  Background:
    Given I create an issue with title "QA automation test issue" and description "Created by automated test"
    And the response status code should be 201

  @CRUD @Read
  Scenario: Read the created issue
    When I get the created issue
    Then the response status code should be 200

  @CRUD @Update
  Scenario: Update the created issue
    When I update the issue title to "Updated issue title"
    Then the response status code should be 200

  @CRUD @Delete
  Scenario: Delete the created issue
    When I delete the issue
    Then the response status code should be 204