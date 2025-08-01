package pack5_ResponseValidations;

import org.hamcrest.Matcher;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test005_HttpVersion {

	@Test
	public void method1_HttpVersionValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		String StatusLine= response.getStatusLine();
		System.out.println(StatusLine);
		
		boolean status = response.getStatusLine().contains("HTTP/1.1");
		
		Assert.assertEquals(status, true);
				
		System.out.println("----------------------------------");
	}

	@Test
	public void method2_HttpVersionValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes=response.then();

		
		
	}

	
}
