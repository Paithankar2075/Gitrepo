package APITESTING;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.response.ResponseBodyData;

import static io.restassured.RestAssured.*;

public class PostApi {
	
	

	@Test
	
	public void Createdata() {
		

		baseURI = "https://petstore.swagger.io/v2";
		
	Response resp = given()
		
		.body("{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"username\": \"testuser\",\r\n"
				+ "  \"firstName\": \"Adam\",\r\n"
				+ "  \"lastName\": \"Wilson\",\r\n"
				+ "  \"email\": \"adam.wilson@gmail.com\",\r\n"
				+ "  \"password\": \"Test@1234\",\r\n"
				+ "  \"phone\": \"9876543210\",\r\n"
				+ "  \"userStatus\": 0\r\n"
				+ "}")
		
		.header("Content-Type", "application/json")
		
		.when()
		
		.post("/user")
		
		.then()
		
		.extract()
		
		.response();
	
	String strResp = resp.asPrettyString();
	
	System.out.println(strResp);

		
	}

}
