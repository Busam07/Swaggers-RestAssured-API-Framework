package endpoints;

	import io.restassured.response.Response;
	import models.Order;
	import static io.restassured.RestAssured.given;
	import io.restassured.http.ContentType;

	public class StoreEndpoints {

	    public static Response placeOrder(Order order) {
	        return given()
	                .contentType(ContentType.JSON)
	                .body(order)
	            .when()
	                .post("/store/order");
	    }

	    public static Response getOrderById(long orderId) {
	        return given()
	                .pathParam("orderId", orderId)
	            .when()
	                .get("/store/order/{orderId}");
	    }

	    public static Response deleteOrder(long orderId) {
	        return given()
	                .pathParam("orderId", orderId)
	            .when()
	                .delete("/store/order/{orderId}");
	    }

	    public static Response getInventory() {
	        return given()
	            .when()
	                .get("/store/inventory");
	    }
	

}
