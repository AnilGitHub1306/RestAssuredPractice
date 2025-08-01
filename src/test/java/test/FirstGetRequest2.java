package test;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class FirstGetRequest2 {
	@Test
	public void get() {
		

		 RequestSpecification requestSpe = RestAssured.given();
		 RequestSender requestSen= requestSpe.when();
		 Response resp = requestSen.get("https://reqres.in/api/users?page=2");
		 
		 ValidatableResponse validatableRes =  resp.then();
		
		 
		 
	//	Response resp = RestAssured.given().when().get("https://reqres.in/api/users?page=2");
		
		String responseBody = resp.asPrettyString();
		System.out.println(responseBody);
		
		
		
		int statusCode = resp.getStatusCode();
		System.out.println("Status code is :"+ statusCode);
		
		String statusLine = resp.getStatusLine();
		System.out.println("Status line is : "+statusLine);
		
		String contentType = resp.getContentType();
		System.out.println("Content type is : "+contentType);
		
		Headers headers = resp.getHeaders();
		System.out.println("Headers  is : "+headers.asList());
		
		Map<String, String> Cookies = resp.getCookies();
		System.out.println("Cookies is : "+Cookies);
		
	}

	
	

}
