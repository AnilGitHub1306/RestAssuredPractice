package pack1_sendingURLInRequest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Test1_SendingURLInGetMethod {

	@Test
	public void sendingURLWithRequest3() {

		RequestSpecification requestSpe = RestAssured.given();

		Response response = requestSpe.when().get("https://reqres.in/api/users?page=2");

		System.out.println(response.asPrettyString());
	}

}
