package tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import base.BaseTest;
import endpoints.PetEndpoints;
import io.restassured.response.Response;
import models.Pet;
import net.datafaker.Faker;
import utils.DataProviderUtil;
import lombok.Data;
import static org.hamcrest.Matchers.equalTo;

import java.util.List;


@Listeners(utils.ExtentReportListener.class)
public class PetTests extends BaseTest {

	   static Pet petPayload;
	    static long createdPetId;
	    @BeforeClass
	    public void setupData() {
	    	

	    	Faker faker = new Faker();
	    	   petPayload = new Pet();
	    	    petPayload.setId(faker.number().randomNumber());
	    	    petPayload.setName(faker.name().firstName());
	    	    petPayload.setName(faker.name().lastName());
	    	    petPayload.setStatus("available");
	    }

	    @Test(priority=1)
	    public void testCreatePet()  {
	        Response res = PetEndpoints.addPet(petPayload);
	        res.then().statusCode(200);
	        createdPetId = res.jsonPath().getLong("id");
	        System.out.println(createdPetId);
	    }

	    @Test(priority=2)
	    public void testGetPet() throws InterruptedException {
	    	 Thread.sleep(2000);	    	
	    	System.out.println(createdPetId);
	    	
	        Response res = PetEndpoints.getPetById(createdPetId);
	        System.out.println("Response body: " + res.asPrettyString());
	        res.then().statusCode(200).body("name", equalTo(petPayload.getName()));
	    }
	    
	    @Test(priority = 3)
	    public void testUpdatePet() {
	        petPayload.setName("UpdatedName");
	        Response res = PetEndpoints.updatePet(petPayload);
	        System.out.println("Update Pet Response: " + res.asPrettyString());
	        res.then().statusCode(200)
	           .body("name", equalTo("UpdatedName"));
	    }
	    @Test(priority = 4)
	    public void testFindPetsByStatus() {
	        Response res = PetEndpoints.findPetsByStatus("available");
	        res.then().statusCode(200);

	        // Extract names from JSON array
	        List<String> petNames = res.jsonPath().getList("name");
	        System.out.println("Available Pets:");
	        for (String name : petNames) {
	            System.out.println(name);
	        }
	    }
	    @Test(priority = 5)
	    public void testDeletePet() {
	        Response res = PetEndpoints.deletePet(createdPetId);
	        res.then().statusCode(200);
	    }

	    
}

		
