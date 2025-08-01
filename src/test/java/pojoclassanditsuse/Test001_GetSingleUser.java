package pojoclassanditsuse;

import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class Test001_GetSingleUser {

	@Test
	public void test001_GetSingleUser() throws JsonMappingException, JsonProcessingException
	{
		RestAssured.baseURI="https://reqres.in/api/users/2";
		
		RequestSpecification requestSpe = RestAssured.given();
		RequestSender requestSen = requestSpe.when();
		Response response = requestSen.get();
		String jsonData = response.getBody().asPrettyString();
		
		System.out.println(response.jsonPath().getInt("data.id"));
	}
}
