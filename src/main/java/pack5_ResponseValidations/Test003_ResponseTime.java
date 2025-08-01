package pack5_ResponseValidations;




import java.util.concurrent.TimeUnit;

import org.hamcrest.Matcher;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test003_ResponseTime {

	@Test
	public void method1_ResponseTimeValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();

		long actualResponseTime = response.getTimeIn(TimeUnit.SECONDS);
		long expectedResponseTime=10;
		System.out.println("actual Response Time: " + actualResponseTime);
		
		boolean status=expectedResponseTime>=actualResponseTime;
		Assert.assertEquals(status, true);
				
		System.out.println("----------------------------------");
	}

	@Test
	public void method2_ResponseTimeValidation() {
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://reqres.in");
		requestSpe.basePath("/api/users/2");
		
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		ValidatableResponse validatableRes=response.then();

//		validatableRes.time(lessThan(2000l)); 
	//	validatableRes.log().all();
		
	}

	
	}


	

