package pack4_sendingDataAndRequest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class DeleteRequest {

	@Test
	public void getRequest() {

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in/api/users/2");

		Response response = requestSpe.when().delete();

		Assert.assertEquals(response.getStatusCode(), 204);
		System.out.println(response.statusLine());
	}
}
