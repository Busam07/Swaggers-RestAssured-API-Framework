package endpoints;

	import io.restassured.response.Response;
	import models.User;
	import static io.restassured.RestAssured.given;
	import io.restassured.http.ContentType;

	public class UserEndpoints {

	    public static Response createUser(User user) {
	        return given()
	                .contentType(ContentType.JSON)
	                .body(user)
	            .when()
	                .post("/user");
	    }

	    public static Response getUserByUsername(String username) {
	        return given()
	                .pathParam("username", username)
	            .when()
	                .get("/user/{username}");
	    }

	    public static Response updateUser(User user, String username) {
	        return given()
	                .contentType(ContentType.JSON)
	                .body(user)
	                .pathParam("username", username)
	            .when()
	                .put("/user/{username}");
	    }

	    public static Response deleteUser(String username) {
	        return given()
	                .pathParam("username", username)
	            .when()
	                .delete("/user/{username}");
	    }

	    public static Response loginUser(String username, String password) {
	        return given()
	                .queryParam("username", username)
	                .queryParam("password", password)
	            .when()
	                .get("/user/login");
	    }

	    public static Response logoutUser() {
	        return given()
	            .when()
	                .get("/user/logout");
	    }
	

}
