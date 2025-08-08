package tests.petStore;


import org.hamcrest.Matchers;
import org.testng.Assert;

import static org.testng.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class TestPetStore {

	public final String baseUrl = "https://petstore.swagger.io/v2";
	public final File requestBody = new File("src/test/resources/petStore/"+"addDoggie.json");
	private Long createdPetId;
	
	@BeforeClass
	public void classSetup() throws IOException {
		RestAssured.baseURI = baseUrl;
		createdPetId = Long.parseLong(Files.readString(Path.of("src/test/resources/petStore/data.txt")));
	}
	
	@AfterMethod
	public void persistData() throws IOException {
		Files.writeString(Path.of("src/test/resources/petStore/data.txt"), createdPetId.toString());
	}
	
	@Test
	public void TestAddDoggie() {
		createdPetId = RestAssured.given()
				.contentType(ContentType.JSON)
				.body(requestBody)
				.when().post("/pet")
				.then().log().body()
				.statusCode(200)
				.extract().jsonPath().getLong("id");
		Assert.assertNotNull(createdPetId);
	}
	
	@Test
	public void TestUpdateDoggie() {		
		String requestBody = "{\r\n"
				+ "  \"name\": \"boggie\",\r\n"
				+ "  \"photoUrls\": [\r\n"
				+ "    \"string\",\r\n"
				+ "    \"string\"\r\n"
				+ "  ],\r\n"
				+ "  \"id\": \""+createdPetId+"\",\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 1117,\r\n"
				+ "    \"name\": \"string\"\r\n"
				+ "  },\r\n"
				+ "  \"tags\": [\r\n"
				+ "    {\r\n"
				+ "      \"id\": 3885,\r\n"
				+ "      \"name\": \"string\"\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"id\": 6187,\r\n"
				+ "      \"name\": \"string\"\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"status\": \"available\"\r\n"
				+ "}";
		
		Object updatedPetId = RestAssured.given()
		.contentType(ContentType.JSON)
		.body(requestBody)
		.log().all()
		.when().put("/pet")
		.then().log().body()
		.statusCode(200)
		.body("id", Matchers.equalTo(createdPetId))
		.extract().path("id");
		
		System.out.println(updatedPetId);
	}
	
	@Test
	public void TestRemoveBoggie() {
		String res = RestAssured
		.given()
			.accept(ContentType.JSON)
			.header("api-key", "special-key")
			.pathParam("petId", createdPetId)
		.when()
			.delete("/pet/{petId}")
		.then()
			.log().body()
			.statusCode(200)
			.body("message", Matchers.equalTo(createdPetId.toString()))
			.extract().body().toString();
		
		Assert.assertNotNull(res);
	}
}
