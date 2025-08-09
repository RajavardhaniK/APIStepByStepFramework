package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilites.DataProviders;
import io.restassured.response.Response;

public class DataDrivenTest {

	@Test(priority = 1, dataProvider ="Data", dataProviderClass = DataProviders.class)
	public void testPostUser(String userID,String userName,String firstName,String lastName,String email,String passWord,String phoneNumber)
	{
		User userPayload = new User();
		userPayload.setId(Integer.parseInt(userID));
		userPayload.setUsername(userName);
		userPayload.setFirstName(firstName);
		userPayload.setLastName(lastName);
		userPayload.setEmail(email);
		userPayload.setPassword(passWord);
		userPayload.setPhone(phoneNumber);		
		Response response = UserEndpoints.createUser(userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	@Test(priority = 2,dataProvider = "UserNames",dataProviderClass = DataProviders.class)
	public void testGetUser(String userName)
	{
	
		Response response = UserEndpoints.readUser(userName);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	@Test(priority = 3,dataProvider ="Data", dataProviderClass = DataProviders.class)
	public void testUpdateUser(String userID,String userName,String firstName,String lastName,String email,String passWord,String phoneNumber)
	{
		User userPayload = new User();
		userPayload.setId(Integer.parseInt(userID));
		userPayload.setUsername(userName);
		userPayload.setFirstName(firstName);
		userPayload.setLastName(lastName);
		userPayload.setEmail(email);
		userPayload.setPassword(passWord);
		userPayload.setPhone(phoneNumber);	
		
		Response response = UserEndpoints.updateUser(userName, userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	@Test(priority = 4,dataProvider = "UserNames",dataProviderClass = DataProviders.class)

	public void testDeleteUser(String userName)
	{
		Response response = UserEndpoints.deleteUser(userName);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
}
