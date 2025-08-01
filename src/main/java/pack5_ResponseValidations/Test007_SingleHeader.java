package pack5_ResponseValidations;

import org.hamcrest.Matcher;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test007_SingleHeader {

	@Test
	public void method1_SingleHeaderValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		String headerValue = response.getHeader("Content-Type");
		Assert.assertEquals(headerValue, "application/json; charset=utf-8");

		System.out.println("----------------------------------");
	}

	@Test
	public void method2_SingleHeaderValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");

		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes = response.then();

		validatableRes.header("Content-Type", "application/json; charset=utf-8");
//		validatableRes.log().all();
	}
}
