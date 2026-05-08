package APITESTING;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GETUSER {
	@Test
	public void getUserDetails()
	{

   
RestAssured.baseURI = "https://reqres.in";
		
		RequestSpecification req = RestAssured.given();
		
		RequestSpecification reqq = req.header("x-api-key", "reqres_a8057a04e9e946218af08960757d8d09");
		
		RequestSpecification reqqq = reqq.queryParam("page", "2");
		
		RequestSpecification reqqqq = reqqq.when();
		
		Response resp = reqqqq.get("/api/users");
		
		Response finalResponse = resp.then().extract().response();
		
		System.out.println(finalResponse);
		
		
		String stringResponse = finalResponse.asPrettyString();
		
		System.out.println(stringResponse);
		

}
	
}