package pack6_ApiChaining;

import org.junit.BeforeClass;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiChaining {

	public static int userId;

	@Test(priority = 1)
	public void creatUser() {

		Pojo pojoObj = new Pojo();
		pojoObj.setName("Anil");
		pojoObj.setEmail("anil123@gmail.com");
		pojoObj.setGender("Male");
		pojoObj.setStatus("inactive");

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://gorest.co.in/public/v2/users");
		requestSpe.header("Authorization", "af577f76a20963504ee879d76841f1b423c2776788e47c9a77210d878a256640");
		requestSpe.body(pojoObj);
		Response response = requestSpe.when().post();

		System.out.println(response.getBody().asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 201);
		userId = response.getBody().jsonPath().getInt("id");
		System.out.println("userId : " + userId);

		System.out.println("----------------------------------");
	}

	@Test(priority = 2)
	public void getUser() {

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://gorest.co.in/public/v2/users/" + userId);
		requestSpe.header("Authorization", "af577f76a20963504ee879d76841f1b423c2776788e47c9a77210d878a256640");
		Response response = requestSpe.when().get();

		System.out.println(response.getBody().asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 3)
	public void updateUser() {
		Pojo pojoObj = new Pojo();
		pojoObj.setStatus("active");

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.header("Authorization", "af577f76a20963504ee879d76841f1b423c2776788e47c9a77210d878a256640");
		requestSpe.baseUri("https://gorest.co.in/public/v2/users/" + userId);
		requestSpe.body(pojoObj);

		Response response = requestSpe.when().put();

		System.out.println(response.getBody().asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 4)
	public void deleteUser() {

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.header("Authorization", "af577f76a20963504ee879d76841f1b423c2776788e47c9a77210d878a256640");
		requestSpe.baseUri("https://gorest.co.in/public/v2/users/" + userId);

		Response response = requestSpe.when().delete();

		System.out.println(response.getBody().asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 204);
	}
}


