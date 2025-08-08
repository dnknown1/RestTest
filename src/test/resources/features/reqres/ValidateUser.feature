Feature: Test Validate user
	@t2
	Scenario Outline: Test User
		Given user retrieves all users from page <pageNo>
		When User validates status code as <statusCode> 
		Then User validates user <idx> has "<fieldName>" of "<fieldValue>"

	Examples:
		|pageNo|statusCode|idx|fieldName|fieldValue|
		|2|200|0|first_name|Michael|
		|1|200|1|first_name|Janet|
