package base;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseTest {
	    public static RequestSpecification request;
	    
	    @BeforeClass
	    public void setup() {
	        RestAssured.baseURI = "https://petstore.swagger.io/v2";
	        request = RestAssured.given()
	                             .contentType(ContentType.JSON)
	                             .accept(ContentType.JSON);
	    }


}
