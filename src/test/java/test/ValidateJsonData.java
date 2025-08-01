package test;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class ValidateJsonData {
	@Test
	public void get() {
		
		RequestSpecification rp = RestAssured.given();//rp.head("accept", "application/Json");
		 Response response = RestAssured.get("https://reqres.in/api/users?page=2");
		 
		 
		 
		 System.out.println(response.asPrettyString());

	        // Parse the JSON response using JsonPath
	        JsonPath jsonPath = response.jsonPath();
	       
	//       System.out.println(jsonPath.getInt("data[3].id"));
	        // Extract individual fields
//	        int id = jsonPath.getInt("id");
//	        String name = jsonPath.getString("name");
//	        String email = jsonPath.getString("email");
//
//	        System.out.println("ID: " + id);
//	        System.out.println("Name: " + name);
//	        System.out.println("Email: " + email);
		
		
	}

	
	

}
