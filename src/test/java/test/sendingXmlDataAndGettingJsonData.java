package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class sendingXmlDataAndGettingJsonData {

	@Test
	public void sendingJsonData()
	{
		String xmlData = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
				+ "<Pet>\r\n"
				+ "	<id>0</id>\r\n"
				+ "	<Category>\r\n"
				+ "		<id>0</id>\r\n"
				+ "		<name>string</name>\r\n"
				+ "	</Category>\r\n"
				+ "	<name>doggie</name>\r\n"
				+ "	<photoUrls>\r\n"
				+ "		<photoUrl>string</photoUrl>\r\n"
				+ "	</photoUrls>\r\n"
				+ "	<tags>\r\n"
				+ "		<Tag>\r\n"
				+ "			<id>0</id>\r\n"
				+ "			<name>string</name>\r\n"
				+ "		</Tag>\r\n"
				+ "	</tags>\r\n"
				+ "	<status>available</status>\r\n"
				+ "</Pet>";
		
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://petstore.swagger.io");
		requestSpe.basePath("/v2/pet");
		requestSpe.header("Content-Type","application/xml");
		requestSpe.header("accept","application/json");
		requestSpe.body(xmlData);
		
		Response response  = requestSpe.when().post();
		
		int statusCode = response.getStatusCode();
		Assert.assertEquals(statusCode, 200);
		
		System.out.println(response.getBody().asPrettyString());
		
		
		
		
	}
}
