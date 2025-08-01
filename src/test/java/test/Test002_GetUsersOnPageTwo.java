package test;

import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test002_GetUsersOnPageTwo {

	
	// https://reqres.in/api/users/2
	@Test
	public void test001_GetSingleUser()
	{
		//RestAssured.baseURI="https://reqres.in/api/users?page=2";
		RestAssured.baseURI="https://reqres.in";
		
		RequestSpecification requestSpe = RestAssured.given().basePath("/api/users").queryParam("page", "2");
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		
		int actualStatusCode = response.getStatusCode();
		System.out.println(actualStatusCode);
		Assert.assertEquals(actualStatusCode, 200);
		
		String actualHeader = response.getHeader("Content-Type");
		System.out.println(actualHeader);
		Assert.assertEquals(actualHeader, "application/json; charset=utf-8");
		
		long acyualTimeRequired = response.getTimeIn(TimeUnit.SECONDS);
		System.out.println(acyualTimeRequired);
		Assert.assertTrue(acyualTimeRequired <=10);
		
		String actualStatusline = response.getStatusLine();
		System.out.println(actualStatusline);
		Assert.assertEquals(actualStatusline, "HTTP/1.1 200 OK");
		
		String actualBody = response.getBody().asString();
		String expectedBody ="{\"page\":2,\"per_page\":6,\"total\":12,\"total_pages\":2,\"data\":[{\"id\":7,\"email\":\"michael.lawson@reqres.in\",\"first_name\":\"Michael\",\"last_name\":\"Lawson\",\"avatar\":\"https://reqres.in/img/faces/7-image.jpg\"},{\"id\":8,\"email\":\"lindsay.ferguson@reqres.in\",\"first_name\":\"Lindsay\",\"last_name\":\"Ferguson\",\"avatar\":\"https://reqres.in/img/faces/8-image.jpg\"},{\"id\":9,\"email\":\"tobias.funke@reqres.in\",\"first_name\":\"Tobias\",\"last_name\":\"Funke\",\"avatar\":\"https://reqres.in/img/faces/9-image.jpg\"},{\"id\":10,\"email\":\"byron.fields@reqres.in\",\"first_name\":\"Byron\",\"last_name\":\"Fields\",\"avatar\":\"https://reqres.in/img/faces/10-image.jpg\"},{\"id\":11,\"email\":\"george.edwards@reqres.in\",\"first_name\":\"George\",\"last_name\":\"Edwards\",\"avatar\":\"https://reqres.in/img/faces/11-image.jpg\"},{\"id\":12,\"email\":\"rachel.howell@reqres.in\",\"first_name\":\"Rachel\",\"last_name\":\"Howell\",\"avatar\":\"https://reqres.in/img/faces/12-image.jpg\"}],\"support\":{\"url\":\"https://reqres.in/#support-heading\",\"text\":\"To keep ReqRes free, contributions towards server costs are appreciated!\"}}";
		System.out.println(actualBody);
		Assert.assertEquals(actualBody, expectedBody);
		
	}
	
}
