package pack2_sendingAuthenticationInRequest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiKey {

	@Test
	public void digestAuth() {
		
	//	https://api.openweathermap.org/data/2.5/weather?lat={lat}&lon={lon}&appid={API key}
		RequestSpecification requestSpe = RestAssured.given();

		requestSpe.baseUri("https://api.openweathermap.org");
		requestSpe.basePath("/data/2.5/weather");
		requestSpe.queryParam("lat", "44.25");
		requestSpe.queryParam("lon", "64.25");
		requestSpe.queryParam("appid", "301ea9880e49602371d519aaf94b136f");
		

		Response response = requestSpe.when().get();
		
		
		System.out.println("Response Status: " + response.getStatusLine());
		System.out.println(response.body().asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
