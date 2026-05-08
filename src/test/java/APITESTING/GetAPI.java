package APITESTING;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class GetAPI {
	@Test
	public void GetUserdata() {
		
		baseURI ="https://reqres.in";
		
		
		Response resp =RestAssured
		.given().header("x-api-key", " reqres_a8057a04e9e946218af08960757d8d09")
		.queryParam("page", "2")
		.when()
		.get("/api/users")
		.then().extract().response();
		
		
		String str = resp.asPrettyString();
		
		
		System.out.println(str);
		
		
		
		
		
	}
	

}
