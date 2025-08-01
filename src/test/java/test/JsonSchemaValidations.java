package test;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class JsonSchemaValidations {

	@Test
	public void jsonSchemaValidations() {
		
		RestAssured.baseURI="https://reqres.in/api/users/2";
		
		RequestSpecification reqSpecification=RestAssured.given();
		
		Response response=reqSpecification.get();
		
		
		String responseBody=response.getBody().asString();
	
		System.out.println(responseBody);
		
		String filePath=System.getProperty("user.dir")+"/File/JsonFile.json";
		System.out.println(filePath);
		File f = new File(filePath);
		
		boolean isValide=JsonSchemaValidator.matchesJsonSchema(f).matches(responseBody);
		Assert.assertTrue(isValide);
		
		System.out.println("Test Executed");
	}
}
