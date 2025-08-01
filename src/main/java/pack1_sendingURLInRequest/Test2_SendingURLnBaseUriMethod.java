package pack1_sendingURLInRequest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Test2_SendingURLnBaseUriMethod {

	@Test
	public void sendingURLWithRequest2() {

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in/api/users?page=2");

		Response response = requestSpe.when().get();
		System.out.println(response.asPrettyString());
	}

}
