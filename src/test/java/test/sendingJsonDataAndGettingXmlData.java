package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class sendingJsonDataAndGettingXmlData {

	@Test
	public void sendingJsonData()
	{
		String jsonData = "{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 0,\r\n"
				+ "    \"name\": \"string\"\r\n"
				+ "  },\r\n"
				+ "  \"name\": \"doggie\",\r\n"
				+ "  \"photoUrls\": [\r\n"
				+ "    \"string\"\r\n"
				+ "  ],\r\n"
				+ "  \"tags\": [\r\n"
				+ "    {\r\n"
				+ "      \"id\": 0,\r\n"
				+ "      \"name\": \"string\"\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"status\": \"available\"\r\n"
				+ "}";
		
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://petstore.swagger.io");
		requestSpe.basePath("/v2/pet");
		requestSpe.header("Content-Type","application/json");
		requestSpe.header("accept","application/xml");
		requestSpe.body(jsonData);
		
		Response response  = requestSpe.when().post();
		
		int statusCode = response.getStatusCode();
		Assert.assertEquals(statusCode, 200);
		
		System.out.println(response.getBody().asPrettyString());
		
		
		
		
	}
}
