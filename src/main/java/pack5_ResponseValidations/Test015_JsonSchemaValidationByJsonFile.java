package pack5_ResponseValidations;
import static org.junit.Assert.assertThat;
import java.io.File;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

public class Test015_JsonSchemaValidationByJsonFile {

	@Test
	public void get() {
		
		 File f= new File(System.getProperty("user.dir")+"\\File\\SchemaFile.json");
		
		 RequestSpecification requestSpe = RestAssured.given();
		 RequestSender requestSen= requestSpe.when();
		 Response resp = requestSen.get("https://reqres.in/api/users?page=2");
		
		 System.out.println(resp.asPrettyString());
		 String jsonStringbody = resp.getBody().asString();
		 
		 boolean isValide=JsonSchemaValidator.matchesJsonSchema(f).matches(jsonStringbody);
		 Assert.assertTrue(isValide);
	}
}
