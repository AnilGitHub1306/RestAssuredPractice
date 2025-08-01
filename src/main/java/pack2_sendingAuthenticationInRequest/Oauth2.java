package pack2_sendingAuthenticationInRequest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Oauth2 {
	//	https://api-m.sandbax.paypal.com/v1/oauth2/token
	
	public void Oauth() {
		
		String clientId="dgfasfaskgfasjfgaksgfdsg";
		String clientSecret="jhcvkDVHfdhzvhjDVzhjdb";
		
		RequestSpecification requestSpe = RestAssured.given();

		requestSpe.baseUri("https://api-m.sandbax.paypal.com");
		requestSpe.basePath("/v1/oauth2/token");		
		requestSpe.auth().preemptive().basic(clientId, clientSecret).param("grant_type", "client_credentials");

		Response response = requestSpe.when().get();
		
		
		System.out.println("Response Status: " + response.getStatusLine());
		System.out.println(response.body().asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
