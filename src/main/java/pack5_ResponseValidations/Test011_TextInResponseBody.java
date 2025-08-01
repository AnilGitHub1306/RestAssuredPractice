package pack5_ResponseValidations;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test011_TextInResponseBody {

	@Test
	public void method1_TextInResponseBodyValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		ResponseBody responseBody = response.getBody();
		String responseBodyString = responseBody.asString();
		boolean status = responseBodyString.contains("Janet");
		System.out.println(status +" : Janet name avainble in response body");

		System.out.println("----------------------------------");
	}

	
	public void method2_TextInResponseBodyValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes=response.then();

		
	
		
	}
}
