package test;

import java.util.List;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class ValidateJsonResponseData {

//	@Test 
	public void method1()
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
		requestSpe.header("accept","application/json");
		requestSpe.body(jsonData);
		
		Response response  = requestSpe.when().post();
		
		JsonPath path = response.jsonPath();
		
		System.out.println(path.getString("name"));
		
	}
	
	@Test 
	public void method2()
	{
		//https://reqres.in/api/users?page=2
		
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in/");
		requestSpe.basePath("/api/users");
		requestSpe.queryParam("page", 2);
		requestSpe.header("Content-Type","application/json");
		requestSpe.header("accept","application/json");
		
		
		Response response  = requestSpe.when().get();
		
		JsonPath path = response.jsonPath();
		
		//get single data and validate
		System.out.println(path.getString("data[3].first_name"));
		System.out.println(path.getInt("data[3].id"));	
		
		//Get list of data and validate value
		List<String> first_name_List = path.getList("data.first_name");
		
		for(String fName:first_name_List)
		{
				if(fName.equalsIgnoreCase("Byron")) {
					System.out.println(fName);
					break;}						
		}
		
		System.out.println("Test case pass");
		
		
	}
	
	
//	@Test 
	public void method3()
	{
		//https://reqres.in/api/users?page=2
		
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in/");
		requestSpe.basePath("/api/users");
		requestSpe.queryParam("page", 2);
		requestSpe.header("Content-Type","application/json");
		requestSpe.header("accept","application/json");
		
		
		ValidatableResponse Valiresponse  = requestSpe.when().get().then();
		
		Valiresponse.body("data[3].id", Matchers.equalTo(10));
		Valiresponse.body("data[3].first_name", Matchers.equalTo("Byron"));
		
		System.out.println("Pass");
	}

	
	
	
}
