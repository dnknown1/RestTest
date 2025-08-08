package tests.reqres.stepDefinitions;

import org.hamcrest.Matchers;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;

public class FirstOne {
	ValidatableResponse response;
	private String URLReqRes = "https://reqres.in/api/users";
	

@Given("User requests for allUsers")
public void user_requests_for_all_users() {
    // Write code here that turns the phrase above into concrete actions
	RestAssured.baseURI = URLReqRes ;
	 response = RestAssured.given()
		.queryParam("page", 2)
		.when().get().then();
		//.extract()
		//.jsonPath().getInt("data[0].id");
	//System.out.println(response);
}

@Then("User should get responseCode as {int}")
public void user_should_get_response_code_as(Integer statusCode) {
    // Write code here that turns the phrase above into concrete actions
    response.assertThat().statusCode(statusCode);
}

@Then("^user validates (.*) of (.*) user is (.*)$")
public void validateUser(String field, String location, String user) {
	response.body(String.format("data[%s].%s",location, field), Matchers.equalTo(user));
}
}
