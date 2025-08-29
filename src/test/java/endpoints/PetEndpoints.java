package endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.Pet;
import static io.restassured.RestAssured.*;


public class PetEndpoints {
	    
	    public static Response addPet(Pet petPayload) {
	        return given()
	                .contentType(ContentType.JSON)
	                .body(petPayload)
	            .when()
	                .post("/pet");
	    }

	    public static Response getPetById(long petId) {
	        return given()
	                .pathParam("petId", petId)
	            .when()
	                .get("/pet/{petId}");
	    }

	    public static Response updatePet(Pet petPayload) {
	        return given()
	                .contentType(ContentType.JSON)
	                .body(petPayload)
	            .when()
	                .put("/pet");
	    }

	    public static Response deletePet(long petId) {
	        return given()
	                .pathParam("petId", petId)
	            .when()
	                .delete("/pet/{petId}");
	    }
	    public static Response findPetsByStatus(String status) {
	        return given()
	                .queryParam("status", status)
	            .when()
	                .get("/pet/findByStatus");
	    }


}
