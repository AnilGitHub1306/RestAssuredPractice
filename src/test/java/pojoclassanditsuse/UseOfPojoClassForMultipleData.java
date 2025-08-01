package pojoclassanditsuse;

import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

public class UseOfPojoClassForMultipleData {

	@Test
	public void useOfPojoClassData() throws JsonProcessingException
	{
		// Data for employee 1
		PojoClass pojoObjectForSet1 =new PojoClass();
		pojoObjectForSet1.setName("Shreyash");
		pojoObjectForSet1.setJob("Prime Minister");
		
		// Data for employee 2
		PojoClass pojoObjectForSet2 =new PojoClass();
		pojoObjectForSet2.setName("Ganesh");
		pojoObjectForSet2.setJob("Tester");
		
		// Data for employee 3
		PojoClass pojoObjectForSet3 =new PojoClass();
		pojoObjectForSet3.setName("Vansh");
		pojoObjectForSet3.setJob("Manager");
		
		//Create List for employee
		List<PojoClass> datalist = new ArrayList<PojoClass>();
		datalist.add(pojoObjectForSet1);
		datalist.add(pojoObjectForSet2);
		datalist.add(pojoObjectForSet3);
	
		// Serialization(Class object to Json Data )
	//	ObjectMapper objMap = new ObjectMapper();
	//	String jsonData = objMap.writerWithDefaultPrettyPrinter().writeValueAsString(datalist);
	//	System.out.println(jsonData);
		
		// Providing the specifications
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.contentType("application/json; charset=utf-8");
		requestSpe.header("Content-Type", "application/json");
		requestSpe.body(datalist); 

		Response resp = requestSpe.when().post("https://reqres.in/api/users");

		System.out.println(resp.asPrettyString());
		JsonPath jsonpath = resp.getBody().jsonPath();
		
		System.out.println(jsonpath.getList("name"));
	}	
}
