package api.test;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest {
	Faker faker;
	User userPayload;	
	Logger logger;
	
	
	@BeforeClass
	public void setup()
	{
		faker = new Faker();
		userPayload = new User();
		logger=LogManager.getLogger(this.getClass());
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setUsername(faker.name().username());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
	}
	@Test(priority = 1)
	public void testPostUser()
	{
		logger.info("*************Creating User*****************");
		Response response = UserEndpoints.createUser(userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("*************User is created***************");

	}
	@Test(priority = 2)
	public void testGetUser()
	{
		logger.info("*************Reading User*****************");
		Response response = UserEndpoints.readUser(this.userPayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("*************User info is displayed*************");

	}
	
	@Test(priority = 3)
	public void testUpdateUser()
	{
		logger.info("*************Updating User*****************");

		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		Response response = UserEndpoints.updateUser(this.userPayload.getUsername(), userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		Response response1 = UserEndpoints.readUser(this.userPayload.getUsername());
		response1.then().log().all();
		Assert.assertEquals(response1.getStatusCode(), 200);
		logger.info("*************User info got updated*************");

		
	}
	@Test(priority = 4)

	public void testDeleteUser()
	{
		logger.info("*************Deleting User*****************");

		Response response = UserEndpoints.deleteUser(this.userPayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("*************User info got deleted*************");

	}

}
