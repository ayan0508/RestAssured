Feature: Validating Place API's
Scenario: Vaerifiy if the Place is beiing Succesfully added using AddPlaceAPI
	Given Add place Payload
	When user calls "AddPlaceAPI" with Post Http request
	Then the API call is success with status code 200
	And "status" in response body is "Ok" 
	And "scope" in response body "APP"