package pack5_ResponseValidations;

import java.io.File;
import java.util.List;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.path.json.JsonPath;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class Test019_UploadMultipleFiles {
	
	@Test 
	public void uploadSingleFile()
	{
		File myFile= new File(System.getProperty("user.dir")+"\\File\\TextFileToUpload.txt");
		File myFile1= new File(System.getProperty("user.dir")+"\\File\\TextFileToUpload1.txt");
		
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("https://httpbin.org/post");
		
		requestSpe.multiPart("files", myFile1);
		requestSpe.multiPart("files", myFile1);
		requestSpe.contentType("multipart/form-data");
		
		Response response  = requestSpe.when().post();
		System.out.println(response.getBody().asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("Test case pass");	
	}
}
