package pack5_ResponseValidations;

import static org.testng.Assert.assertEquals;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test012_ResponseBodyValidation {

	@Test
	public void method1_ResponseBodyValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		JsonPath jsonResponseBody = response.getBody().jsonPath();
		Assert.assertEquals(jsonResponseBody.get("data.first_name"), "Janet");
	
		System.out.println("----------------------------------");
	}

	
	public void method2_ResponseBodyValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes=response.then();
		
		
	
		
	}
}
