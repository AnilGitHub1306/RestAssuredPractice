package pack5_ResponseValidations;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test001_StatusCode {

	@Test
	public void method1_StatusCodeValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		int actualStatusCode = response.getStatusCode();
		int expecteStatusCode =200;
		System.out.println("actual Status Code: " + actualStatusCode);
		
		Assert.assertEquals(actualStatusCode, expecteStatusCode);
		
		System.out.println("----------------------------------");
	}

	@Test
	public void method2_StatusCodeValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes=response.then();

		validatableRes.statusCode(200);
	//	validatableRes.log().all();
		
	}
}
