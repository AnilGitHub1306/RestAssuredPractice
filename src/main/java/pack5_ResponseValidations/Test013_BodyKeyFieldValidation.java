package pack5_ResponseValidations;

import static org.testng.Assert.assertEquals;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test013_BodyKeyFieldValidation {

	@Test
	public void method1_BodyKeyFieldValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		ResponseBody responseBody = response.getBody();
		String responseBodyString = responseBody.asString();
		String expectedResponseString="{\"data\":{\"id\":2,\"email\":\"janet.weaver@reqres.in\",\"first_name\":\"Janet\",\"last_name\":\"Weaver\",\"avatar\":\"https://reqres.in/img/faces/2-image.jpg\"},\"support\":{\"url\":\"https://reqres.in/#support-heading\",\"text\":\"To keep ReqRes free, contributions towards server costs are appreciated!\"}}";
		Assert.assertEquals(responseBodyString, expectedResponseString);
		System.out.println("----------------------------------");
	}

	
	public void method2_BodyKeyFieldValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes=response.then();

		
	
		
	}
}
