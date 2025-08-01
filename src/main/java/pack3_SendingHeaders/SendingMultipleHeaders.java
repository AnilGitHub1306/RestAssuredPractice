package pack3_SendingHeaders;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SendingMultipleHeaders {

	@Test
	public void sendingMultipleHeaders() {

		HashMap<String, String> headers = new HashMap<>();
		headers.put("accept", "application/json");
		headers.put("Content-Type", "application/json");

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://fakerestapi.azurewebsites.net/api/v1/Activities");
		requestSpe.headers(headers);

		Response response = requestSpe.when().get();

		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println(response.getStatusLine());

	}
}
