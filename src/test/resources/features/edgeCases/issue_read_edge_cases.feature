Feature: Issue read edge cases

  @EdgeCase @Read
  Scenario: Get a non-existent issue
    When I get issue with iid 999999999
    Then the response status code should be 404