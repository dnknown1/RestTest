Feature: Test Cucumber
	Scenario:Test test get users
	Given User requests for allUsers
	Then User should get responseCode as 200 
	And user validates first_name of 0 user is Michael
	