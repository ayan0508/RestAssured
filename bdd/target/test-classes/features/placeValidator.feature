Feature: Place API Validations

  Scenario: Validating Add Place API response
    Given Add Place Payload
    When user calls AddPlaceAPI with Post http request
    Then the API call got success with status code 200
    And status in response body is OK
