package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Test006_DeleteTheUserDetails {
	
	@Test
	public void test006_DeleteTheUserDetails()
	{
		RestAssured.baseURI="https://reqres.in/api/users/2";
		Response resp = RestAssured.given().when().delete();
		
		System.out.println(resp.getStatusCode());
		
		Assert.assertEquals(resp.getStatusCode(), 204);
	}

}
