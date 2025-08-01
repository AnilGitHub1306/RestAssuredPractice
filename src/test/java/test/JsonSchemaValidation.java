package test;

import static org.junit.Assert.assertThat;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

public class JsonSchemaValidation {

	@Test
	public void get() {
		String jsonSchema = "{\r\n"
				+ "  \"$schema\": \"http://json-schema.org/draft-07/schema#\",\r\n"
				+ "  \"type\": \"object\",\r\n"
				+ "  \"properties\": {\r\n"
				+ "    \"page\": {\r\n"
				+ "      \"type\": \"integer\"\r\n"
				+ "    },\r\n"
				+ "    \"per_page\": {\r\n"
				+ "      \"type\": \"integer\"\r\n"
				+ "    },\r\n"
				+ "    \"total\": {\r\n"
				+ "      \"type\": \"integer\"\r\n"
				+ "    },\r\n"
				+ "    \"total_pages\": {\r\n"
				+ "      \"type\": \"integer\"\r\n"
				+ "    },\r\n"
				+ "    \"data\": {\r\n"
				+ "      \"type\": \"array\",\r\n"
				+ "      \"items\": {\r\n"
				+ "        \"type\": \"object\",\r\n"
				+ "        \"properties\": {\r\n"
				+ "          \"id\": {\r\n"
				+ "            \"type\": \"integer\"\r\n"
				+ "          },\r\n"
				+ "          \"email\": {\r\n"
				+ "            \"type\": \"string\",\r\n"
				+ "            \"format\": \"email\"\r\n"
				+ "          },\r\n"
				+ "          \"first_name\": {\r\n"
				+ "            \"type\": \"string\"\r\n"
				+ "          },\r\n"
				+ "          \"last_name\": {\r\n"
				+ "            \"type\": \"string\"\r\n"
				+ "          },\r\n"
				+ "          \"avatar\": {\r\n"
				+ "            \"type\": \"string\",\r\n"
				+ "            \"format\": \"uri\"\r\n"
				+ "          }\r\n"
				+ "        },\r\n"
				+ "        \"required\": [\"id\", \"email\", \"first_name\", \"last_name\", \"avatar\"]\r\n"
				+ "      }\r\n"
				+ "    },\r\n"
				+ "    \"support\": {\r\n"
				+ "      \"type\": \"object\",\r\n"
				+ "      \"properties\": {\r\n"
				+ "        \"url\": {\r\n"
				+ "          \"type\": \"string\",\r\n"
				+ "          \"format\": \"uri\"\r\n"
				+ "        },\r\n"
				+ "        \"text\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        }\r\n"
				+ "      },\r\n"
				+ "      \"required\": [\"url\", \"text\"]\r\n"
				+ "    }\r\n"
				+ "  },\r\n"
				+ "  \"required\": [\"page\", \"per_page\", \"total\", \"total_pages\", \"data\", \"support\"]\r\n"
				+ "}\r\n"
				+ "";

		 RequestSpecification requestSpe = RestAssured.given();
		 RequestSender requestSen= requestSpe.when();
		 Response resp = requestSen.get("https://reqres.in/api/users?page=2");
		
	//	 System.out.println(resp.asPrettyString());
		String jsonbody = resp.getBody().asString();
		
		// Method1
		assertThat(jsonbody, JsonSchemaValidator.matchesJsonSchema(jsonSchema));
		
		// Method2
		boolean isValide=JsonSchemaValidator.matchesJsonSchema(jsonSchema).matches(jsonbody);
		Assert.assertTrue(isValide);
	}
	
}
