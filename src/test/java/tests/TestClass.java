package tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class TestClass {
	String tokenTestFire = "";
	String URLTestFire = "https://demo.testfire.net/api";
	String URLReqRes = "https://reqres.in/api/users";
	@Test
	public void testGet() {
		RestAssured.baseURI = URLReqRes;
		int response = RestAssured
			.given()
			.queryParam("page", 2)
			.when()
			.get()
			.then()
			.extract()
			.jsonPath().getInt("data[0].id");
		System.out.println(response);
	}
	
	@Test
	public void getToken() {
		RestAssured.baseURI = URLTestFire;	
		tokenTestFire = RestAssured.given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"username\": \"jsmith\",\r\n"
				+ "  \"password\": \"demo1234\"\r\n"
				+ "}")
		.when()
		.post("/login")
		.then()
		.extract()
		.jsonPath().getString("Authorization");
		
		assertEquals(tokenTestFire.getClass(), String.class);
	}
	
	@Test(dependsOnMethods={"getToken"})
	public void testPost() {
		RestAssured.baseURI = URLTestFire;
			
		boolean isLoggedIn = RestAssured
			.given()
			.contentType(ContentType.JSON)
			.header("Authorization", tokenTestFire)
			.when()
			.get("/login")
			.then()
			.extract()
			.jsonPath().getString("loggedin").equals("true");
		
		assertEquals(isLoggedIn, true);

	}
}
