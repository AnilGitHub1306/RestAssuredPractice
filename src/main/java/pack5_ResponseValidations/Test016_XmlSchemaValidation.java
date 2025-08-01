package pack5_ResponseValidations;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class Test016_XmlSchemaValidation {

	@Test
	public void jsonSchemaValidations() {
		String f = System.getProperty("user.dir")+"\\File\\xyz.xsd";
		System.out.println(f);
		RequestSpecification requestSpe = RestAssured.given();
		
		requestSpe.baseUri("https://petstore.swagger.io/v2/pet/findByStatus?status=available");
		requestSpe.header("accept","application/xml");
	
		requestSpe.when().get().then()
		 
		.body(RestAssuredMatchers.matchesXsd(new File("./File/xyz.xsd")));
    }
}
	
		


