package pack4_sendingDataAndRequest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetRequest {

	@Test
	public void getRequest() {

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in/api/users?page=2");

		Response response = requestSpe.when().get();

		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println(response.getBody().asPrettyString());
	}
}
