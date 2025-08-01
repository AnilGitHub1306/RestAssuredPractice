package learning;

import java.util.concurrent.TimeUnit;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class AddUrlInRequest {

	public void passURLInRequest_1Way()
	{	//https://api.example.com :8080/v1/users/123/orders?sort=desc&limit=5
		RequestSpecification requestSpe = RestAssured.given();
		Response response = requestSpe.when().get("https://api.example.com :8080/v1/users/123/orders?sort=desc&limit=5");
		
	}
	
	public void passURLInRequest_2Way()
	{ 	//https://api.example.com:8080/v1/users/123/orders?sort=desc&limit=5
		
//		RestAssured.baseURI = "https://api.example.com";
//		RestAssured.port = 8080; 
//		RestAssured.basePath = "/v1";

		RequestSpecification requestSpe = RestAssured.given();
			requestSpe.baseUri("https://api.example.com");
			requestSpe.port(8080);
			requestSpe.basePath("/v1");
			requestSpe.pathParam("userId", 123);
			requestSpe.queryParam("sort", "desc");
			requestSpe.queryParam("limit", 5);
			
			requestSpe.auth().basic("UserName", "Password");
			requestSpe.auth().digest("UserName", "Password");
		
		Response response =requestSpe.get("/users/{userId}/orders");
			
		ValidatableResponse validatableResp= response.then();
			validatableResp.statusCode(200);	
			
			String clientID 	= "zdbchjBn45n4b6hb4b64676775kj6757567n5n7";
			String clientSecret = "hjdadfs83y239jhdbsbfas99ujhabsdahju3";
			
			requestSpe.auth().preemptive().basic(clientID, clientSecret).param("Grant_Type", "client_Credential");
			
	}

}
