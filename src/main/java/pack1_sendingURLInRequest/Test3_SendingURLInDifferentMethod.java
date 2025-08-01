package pack1_sendingURLInRequest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Test3_SendingURLInDifferentMethod {

	@Test
	public void sendingURLWithRequest() {

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api");
		requestSpe.queryParam("page", "2");

		Response response = requestSpe.when().get("/users");
		System.out.println(response.asPrettyString());
	}



}
