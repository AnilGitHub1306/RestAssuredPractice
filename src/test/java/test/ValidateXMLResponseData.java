package test;

import java.util.List;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.path.json.JsonPath;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class ValidateXMLResponseData {
	
	@Test 
	public void method2()
	{
		
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://restapi.adequateshop.com/api/Traveler?page=1");
		requestSpe.header("Content-Type","application/json");
		requestSpe.header("accept","application/xml");
		
		Response response  = requestSpe.when().get();
		System.out.println(response.getBody().asPrettyString());
		XmlPath path = response.xmlPath();
		
		//get single data and validate
		System.out.println(path.getString("data[3].first_name"));
		System.out.println(path.getInt("Pet.id"));	
				
		System.out.println("Test case pass");
		
		
		
		
		
	}
	


	
	
	
}
