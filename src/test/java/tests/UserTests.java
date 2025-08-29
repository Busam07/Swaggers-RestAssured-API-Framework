package tests;

	import base.BaseTest;
	import endpoints.UserEndpoints;
	import models.User;
	import io.restassured.response.Response;
	import net.datafaker.Faker;
import utils.RetryAnalyzer;

import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Test;

	import static org.hamcrest.Matchers.equalTo;

	public class UserTests extends BaseTest {

	    static User userPayload;
	    static String username;

	    @BeforeClass
	    public void setupData() {
	        Faker faker = new Faker();
	        userPayload = new User();
	        username = faker.name().username();
	        userPayload.setUsername(username);
	        userPayload.setFirstName(faker.name().firstName());
	        userPayload.setLastName(faker.name().lastName());
	        userPayload.setEmail(faker.internet().emailAddress());
	        userPayload.setPassword("Password123");
	        userPayload.setPhone(faker.phoneNumber().cellPhone());
	        userPayload.setUserStatus(1);
	    }

	    @Test(priority = 1)
	    public void testCreateUser() {
	        Response res = UserEndpoints.createUser(userPayload);
	        res.then().statusCode(200);
	    }

	    @Test(priority = 2)
	    public void testLoginUser() {
	        Response res = UserEndpoints.loginUser(username, userPayload.getPassword());
	        res.then().statusCode(200);
	    }

	    @Test(priority = 3)
	    public void testGetUser() throws InterruptedException {
	    	Thread.sleep(1000);
	        Response res = UserEndpoints.getUserByUsername(username);
	        res.then().statusCode(200)
	           .body("username", equalTo(username));
	    }
	    
	    @Test(priority = 4)
	    public void testLogoutUser() {
	        Response res = UserEndpoints.logoutUser();
	        res.then().statusCode(200);
	    }

	    @Test(priority = 5, retryAnalyzer = RetryAnalyzer.class)
	    public void testDeleteUser() throws InterruptedException {
	    	Thread.sleep(1000);
	        Response res = UserEndpoints.deleteUser(username);
	        res.then().statusCode(200);
	    }
	

}
