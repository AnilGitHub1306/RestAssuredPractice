package pack5_ResponseValidations;

import java.util.HashMap;

import org.hamcrest.Matcher;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test008_MultipleHeaders {

	@Test
	public void method1_MultipleHeaders() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

/*		//1 way getting headers
		Headers headers1 = response.getHeaders();
		System.out.println(headers1);

		//2 way getting headers
		for (Header header : headers1) {
			System.out.println(header.getName()+":"+header.getValue());
		}
		
*/		
/*		Headers headers1 = response.getHeaders();
		
		for (Header header : headers1) {
					
			String headerName = header.getName();

		    switch (headerName) {
		    case "Content-Type": Assert.assertEquals(header.getValue(), "application/json; charset=utf-8");
		      break;
		      
		    case "Connection": Assert.assertEquals(header.getValue(), "keep-alive");
		      break;
		      
		    case "Content-Encoding": Assert.assertEquals(header.getValue(), "gzip");
		      break;
		    }
		}
*/	
		Headers headers1 = response.getHeaders();
		for (Header header : headers1) 
		{
			if((header.getName()).equalsIgnoreCase("Content-Type"))
				{Assert.assertEquals(header.getValue(), "application/json; charset=utf-8");}
			else if((header.getName()).equalsIgnoreCase("Connection")) 
				{Assert.assertEquals(header.getValue(), "keep-alive");}
			else if((header.getName()).equalsIgnoreCase("Content-Encoding")) 
				{Assert.assertEquals(header.getValue(), "gzip");}
		}	
	}
	

	@Test
	public void method2_MultipleHeaders() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");

		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes = response.then();

		HashMap<String,String> expectedHeaders = new HashMap<>();
		expectedHeaders.put("Content-Type", "application/json; charset=utf-8");
		expectedHeaders.put("Connection", "keep-alive");
		expectedHeaders.put("Content-Encoding", "gzip");
				
		validatableRes.headers(expectedHeaders);
		//validatableRes.log().all();
	}
}
