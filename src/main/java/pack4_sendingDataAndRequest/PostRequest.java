package pack4_sendingDataAndRequest;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class PostRequest {

	@Test
	public void useOfPojoClassData() throws JsonProcessingException
	{
		// Using pojo class data is set for request
		PojoClass pojoObjectForSet =new PojoClass();
		pojoObjectForSet.setName("Shreyash Adhav");
		pojoObjectForSet.setJob("Prime Minister Of BHARAT");
		
		// Convert pojo class object to the JSON data by using object Mapper class methods 
		// Serialization(Class object to Json Data )
		
		ObjectMapper objMap = new ObjectMapper();
		String jsonData = objMap.writerWithDefaultPrettyPrinter().writeValueAsString(pojoObjectForSet);
		System.out.println(jsonData);
		
		// Providing the specifications
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.contentType("application/json; charset=utf-8");
		requestSpe.header("Content-Type", "application/json");
		requestSpe.body(jsonData);  // json data send here

		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.post("https://reqres.in/api/users");

		System.out.println(response.getBody().asPrettyString());
		System.out.println(response.getStatusLine());
		Assert.assertEquals(response.getStatusCode(), 201);
		
	}	
}







