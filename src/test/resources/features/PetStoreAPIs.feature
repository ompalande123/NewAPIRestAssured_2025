Feature: Test Pet Store APIs

@SearchPets
Scenario: To get Pet details
	Given user triggers a GET request with PET ID 2
	When user receives successful response code as 200
	Then user validates the response headers
	And user validates the response body
	And user generates extent report