package tests.restfulDev;

import java.util.List;
import java.util.Map;

import org.hamcrest.Matchers;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.ResponseSpecification;

public class TestRestfulDev {
	ValidatableResponse response;
	private String URLReqRes = "https://reqres.in/api/users";
	
	@Test(dataProvider = "dp")
	public void testGetAll(int statusCode) {
		RestAssured.baseURI = "https://api.restful-api.dev";
		ResponseSpecification commonSpecs = new ResponseSpecBuilder()
				.expectContentType(ContentType.JSON)
				.expectStatusCode(statusCode)
				.build();
		
		@SuppressWarnings("unchecked")
		List<Map<String,Object>> items = RestAssured
		.given()
			.accept(ContentType.JSON)
		.when()
			.get("/objects")
		.then()
			.header("Content-Type", "application/json")
			.spec(commonSpecs)
			.extract().body().as(List.class);
		
		
		items.forEach(item-> System.out.println(item));
		
	}
	
	@DataProvider(name="dp")
	public Object[][] dp(){
		return new Object[][] {
			{200}
		};
	}
}
