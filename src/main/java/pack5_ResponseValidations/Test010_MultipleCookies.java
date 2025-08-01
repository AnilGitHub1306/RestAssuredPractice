package pack5_ResponseValidations;

import java.util.Map;
import java.util.Set;

import org.hamcrest.Matcher;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test010_MultipleCookies {

	@Test
	public void method1_MultipleCookiesValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("http://postman-echo.com");
		requestSpe.basePath("/basic-auth");
		requestSpe.auth().basic("postman", "password");
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		//Capturing the cookies in Map
		Map<String, String> cookiespair=response.getCookies();
		
		//Getting key set of cookies
		Set<String> cookies = cookiespair.keySet();
		for(String cookie:cookies) {
			System.out.print(cookie+" :- ");
			System.out.println(response.getCookie(cookie));
			
		}
		
		System.out.println("----------------------------------");
	}

	@Test
	public void method2_MultipleCookiesValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("http://postman-echo.com");
		requestSpe.basePath("/basic-auth");
		requestSpe.auth().basic("postman", "password");

		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes = response.then();

		
		//Capturing the cookies in Map
		Map<String, String> cookieValue=response.getCookies();
		
		//validating the cookies 
		validatableRes.cookies(cookieValue);
		validatableRes.log().cookies();
	}
}
