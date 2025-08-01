package test;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Test004_UpdateUserDetails {

	@Test
	public void test004_UpdateUserDetails()
	{
		JSONObject j = new JSONObject();
		j.put("name", "morpheus100");
		j.put("job", "leader100");
		
		
		RestAssured.baseURI="https://reqres.in/api/users/2";
		
		RequestSpecification requestSpe =RestAssured.given();
		requestSpe.header("Content-Type","application/json");
		requestSpe.contentType(ContentType.JSON);
		requestSpe.body(j.toJSONString());
		
		Response response = requestSpe.when().put();
		
		System.out.println(response.getContentType());
		System.out.println(response.getHeader("Content-Type"));
		System.out.println(response.getStatusCode());
		System.out.println(response.getStatusLine());
		System.out.println(response.getBody().asString());
		
		
		
		
		
		
	}
}
