package pack5_ResponseValidations;

import org.hamcrest.Matcher;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test009_SingleCookie {

	@Test
	public void method1_SingleCookieValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("http://postman-echo.com");
		requestSpe.basePath("/basic-auth");
		requestSpe.auth().basic("postman", "password");
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		String cookieValue=response.getCookie("sails.sid");
		
		boolean cookieStatus= cookieValue!= "s%3AMsVduai0TNhoXFPiB_1VFh_RZawVEdbn.cYOChvWO98LhO%2BJ8uYjIO7OCLKFI5I11jLjxhRZQcx4";

		Assert.assertTrue(cookieStatus);
		System.out.println("----------------------------------");
	}

	@Test
	public void method2_SingleCookieValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("http://postman-echo.com");
		requestSpe.basePath("/basic-auth");
		requestSpe.auth().basic("postman", "password");

		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes = response.then();

		validatableRes.cookie("sails.sid");
		validatableRes.log().cookies();
	}
}
