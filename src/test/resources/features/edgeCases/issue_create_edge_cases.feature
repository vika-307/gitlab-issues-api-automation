Feature: Issue create edge cases

  @EdgeCase @Create
  Scenario Outline: Attempt to create an issue with invalid title
    When I attempt to create an issue with title "<title>"
    Then the response status code should be <status>

    Examples:
      | title | status |
      |       | 400    |
      | a     | 201    |