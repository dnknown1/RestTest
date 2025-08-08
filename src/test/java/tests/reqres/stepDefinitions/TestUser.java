package tests.reqres.stepDefinitions;

import org.hamcrest.Matchers;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;

public class TestUser {
	ValidatableResponse response;
	private String URLReqRes = "https://reqres.in/api/users";
	
	@Given("user retrieves all users from page {int}")
	public void user_retrieves_all_users_from_page(Integer idx) {
	    // Write code here that turns the phrase above into concrete actions
		RestAssured.baseURI = URLReqRes ;
		 response = RestAssured.given()
			.queryParam("page", idx)
			.when().get().then();
	}

	@When("User validates status code as {int}")
	public void user_validates_status_code_as(Integer statusCode) {
	    // Write code here that turns the phrase above into concrete actions
		response.assertThat().statusCode(statusCode);
	}

	@Then("User validates user {int} has {string} of {string}")
	public void user_validates_user_has_of(Integer location, String field, String user) {
	    // Write code here that turns the phrase above into concrete actions
		response.body(String.format("data[%d].%s",location, field), Matchers.equalTo(user));
	}

}
