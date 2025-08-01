package pack3_SendingHeaders;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AcceptAndContentTypeHeader {

	@Test
	public void sendingAcceptHeader() {

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://fakerestapi.azurewebsites.net/api/v1/Activities");
		requestSpe.header("accept", "application/json");
		requestSpe.header("Content-Type", "application/json");

		Response response = requestSpe.when().get();

		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println(response.getStatusLine());

	}
}
