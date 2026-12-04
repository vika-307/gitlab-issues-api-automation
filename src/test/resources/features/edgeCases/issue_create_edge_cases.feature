Feature: Issue CRUD edge cases
  As a user of the GitLab Issues API
  I want invalid or unusual requests to be rejected correctly
  So that the API behaves predictably outside the happy path

  @EdgeCase @Create
  Scenario Outline: Attempt to create an issue with invalid title
    When I attempt to create an issue with title "<title>"
    Then the response status code should be <status>

    Examples:
      | title | status |
      |       | 400    |
      | a     | 201    |