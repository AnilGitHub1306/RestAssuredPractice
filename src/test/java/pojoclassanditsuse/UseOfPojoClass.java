package pojoclassanditsuse;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class UseOfPojoClass {

	@Test
	public void useOfPojoClassData() throws JsonProcessingException
	{
	// Using pojo class data is set for request
		PojoClass pojoObjectForSet =new PojoClass();
		pojoObjectForSet.setName("Shreyash");
		pojoObjectForSet.setJob("Prime Minister");
		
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
		Response resp = requestSen.post("https://reqres.in/api/users");

		// ValidatableResponse validating the response no need to use the assertion here
		// if use ValidatableResponse
		ValidatableResponse validatableRes = resp.then();
		
		validatableRes.header("Content-Type", "application/json; charset=utf-8");
		validatableRes.statusCode(201);

		validatableRes.log().all();
		
	// Converting the Json Data to the class object
		
		PojoClass pojoObjectForGet= objMap.readValue(jsonData, PojoClass.class);
		
		System.out.println(pojoObjectForGet.getName());
		System.out.println(pojoObjectForGet.getJob());
	}	
}
