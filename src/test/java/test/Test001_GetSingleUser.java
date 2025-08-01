package test;

import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test001_GetSingleUser {

	
	// https://reqres.in/api/users/2
	@Test
	public void test001_GetSingleUser()
	{
		RestAssured.baseURI="https://reqres.in/api/users/2";
	//	RestAssured.baseURI="https://reqres.in";
		
		RequestSpecification requestSpe = RestAssured.given();
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		
		int actualStatusCode = response.getStatusCode();
		System.out.println(actualStatusCode);
		Assert.assertEquals(actualStatusCode, 200);
		
		long acyualTimeRequired = response.getTimeIn(TimeUnit.SECONDS);
		System.out.println(acyualTimeRequired);
		Assert.assertTrue(acyualTimeRequired <=10);
		
		String actualStatusline = response.getStatusLine();
		System.out.println(actualStatusline);
		Assert.assertEquals(actualStatusline, "HTTP/1.1 200 OK");
		
		String actualBody = response.getBody().asString();
		String expectedBody = "{\"data\":{\"id\":2,\"email\":\"janet.weaver@reqres.in\",\"first_name\":\"Janet\",\"last_name\":\"Weaver\",\"avatar\":\"https://reqres.in/img/faces/2-image.jpg\"},\"support\":{\"url\":\"https://reqres.in/#support-heading\",\"text\":\"To keep ReqRes free, contributions towards server costs are appreciated!\"}}";
		System.out.println(actualBody);
		Assert.assertEquals(actualBody, expectedBody);
		
		String actualHeader = response.getHeader("Content-Type");
		System.out.println(actualHeader);
		Assert.assertEquals(actualHeader, "application/json; charset=utf-8");
		
		Headers headers = response.headers();
		for(Header header:headers)
		{
			System.out.println(header.getName());
			System.out.println(header.getValue());
		}
		
		String cookieValue = response.getCookie("cookieValue");
		System.out.println(cookieValue);
		
		Map<String, String> cook = response.getCookies();
	
		for (Map.Entry<String, String> cookie : cook.entrySet()) {
		    System.out.println("Cookie Name: " + cookie.getKey());
		    System.out.println("Cookie Value: " + cookie.getValue());
		}
		
	
	}
}
