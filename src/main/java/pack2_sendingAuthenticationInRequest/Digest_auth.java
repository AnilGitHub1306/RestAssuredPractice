package pack2_sendingAuthenticationInRequest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Digest_auth {

	@Test
	public void digestAuth() {

		//https://httpbin.org/digest-auth/undefined/admin/admin123
		RequestSpecification requestSpe = RestAssured.given();

		requestSpe.baseUri("https://httpbin.org");
		requestSpe.basePath("/digest-auth/undefined/admin/admin123");
		requestSpe.auth().digest("admin", "admin123");

		Response response = requestSpe.when().get();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("Response Status: " + response.getStatusLine());
		System.out.println(response.body().asPrettyString());
	}
}
