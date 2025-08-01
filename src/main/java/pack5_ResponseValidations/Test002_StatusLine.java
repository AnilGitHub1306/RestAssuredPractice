package pack5_ResponseValidations;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test002_StatusLine {

	@Test
	public void method1_StatusLineValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		String actualStatusLine = response.getStatusLine();
		String expectedStatusline="HTTP/1.1 200 OK";
		
		System.out.println("actual Status line: " + actualStatusLine);
		Assert.assertEquals(actualStatusLine, expectedStatusline);
				
		;
		
		System.out.println("----------------------------------");
	}

	@Test
	public void method2_StatusLineValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes=response.then();

		validatableRes.statusLine("HTTP/1.1 200 OK");
	//	validatableRes.log().all();
		
	}
	
	
	
}
