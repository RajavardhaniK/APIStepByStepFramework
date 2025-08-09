package api.endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;

public class UserEndpoints {
	
	public static Response createUser(User payload)
	{
		Response response =given()								
							.contentType("application/json")	
//								.header("Content-Type","application/json")
								.body(payload)
							.when()	
								.post(Routes.post_url);
		
		return response;
	}
	
	public static Response readUser(String userName)
	{
		Response response = given()
								.pathParam("username", userName) //routes.java getUrl pathparam spelling and case need to give here properly
								
							.when()
								.get(Routes.get_url);
		
		return response;
	}
	
	public static Response updateUser(String userName,User payload)
	{
		Response response =given()
								.contentType("application/json")	
								.pathParam("username", userName)
								.body(payload)
							.when()	
								.put(Routes.update_url);
		
		return response;
	}

	public static Response deleteUser(String userName)
	{
		Response response = given()
								.pathParam("username", userName) 
								
							.when()
								.delete(Routes.delete_url);
		
		return response;
	}

}
