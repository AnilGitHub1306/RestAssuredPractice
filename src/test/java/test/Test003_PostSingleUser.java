package test;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import groovy.util.logging.Log;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.Validatable;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test003_PostSingleUser {
	
	@Test
	public void get() {

		JSONObject j = new JSONObject();
		j.put("name", "morpheus");
		j.put("job", "leader");
		j.put("id", "528");

		// Providing the specifications
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.contentType("application/json; charset=utf-8");
		requestSpe.header("Content-Type", "application/json");
		requestSpe.body(j.toJSONString());
		
		
		RequestSender requestSen = requestSpe.when();
		Response resp = requestSen.post("https://reqres.in/api/users");

		// ValidatableResponse validating the response no need to use the assertion here
		// if use ValidatableResponse
		ValidatableResponse validatableRes = resp.then();
		
		validatableRes.header("Content-Type", "application/json; charset=utf-8");
		validatableRes.statusCode(201);
		
		
		
		
		
		validatableRes.log().all();

	}

}
