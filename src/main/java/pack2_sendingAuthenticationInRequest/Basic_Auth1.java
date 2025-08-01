package pack2_sendingAuthenticationInRequest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Basic_Auth1 {

	@Test
	public void sendingBasicAuthenticationInRequest() {

		RequestSpecification requestSpe = RestAssured.given();

		requestSpe.baseUri("http://postman-echo.com");
		requestSpe.basePath("/basic-auth");
		requestSpe.auth().basic("postman", "password");

		Response response = requestSpe.when().get();

		System.out.println("Response Status: " + response.getStatusLine());
		System.out.println(response.asPrettyString());
	}
}
