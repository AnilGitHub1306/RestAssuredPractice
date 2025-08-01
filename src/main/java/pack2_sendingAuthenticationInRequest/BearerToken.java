package pack2_sendingAuthenticationInRequest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BearerToken {

	@Test
	public void bearerToken() {

		//https://gorest.co.in/public/v2/users/6942920"
		RequestSpecification requestSpe = RestAssured.given();
		
		requestSpe.baseUri("https://gorest.co.in/");
		requestSpe.basePath("public/v2");
		requestSpe.pathParam("userid", "6942922");
		requestSpe.header("Authorization", "d012afa98810b9494a2ceb37bde70179e59ea11a3bfe43b363d9eaa3b36db1dd");
		requestSpe.header("accept", "application/json");

		Response response = requestSpe.when().get("/users/{userid}");
		
		
		System.out.println("Response Status: " + response.getStatusLine());
		System.out.println(response.body().asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
