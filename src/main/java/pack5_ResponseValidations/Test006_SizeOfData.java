package pack5_ResponseValidations;

import org.hamcrest.Matcher;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test006_SizeOfData {

	@Test
	public void method1_SizeOfDataValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		
		int responseSize = response.asByteArray().length;
		System.out.println(responseSize);
		
		int expectedSizeInBytes = 5000;
		boolean status=(expectedSizeInBytes)>=(responseSize);
		
		
		Assert.assertEquals(status, true);
				
		System.out.println("----------------------------------");
	}

	@Test
	public void method2_SizeOfDataValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes=response.then();
		
		
		
	}

	
}
