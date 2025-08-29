package utils;

	import io.restassured.response.Response;

	public class LoggerUtil {

	    public static void logRequest(String method, String endpoint, Object body) {
	        System.out.println("REQUEST -> Method: " + method + ", Endpoint: " + endpoint);
	        if (body != null) System.out.println("Body: " + body.toString());
	    }

	    public static void logResponse(Response res) {
	        System.out.println("RESPONSE -> Status: " + res.getStatusCode());
	        System.out.println("Body: " + res.getBody().asPrettyString());
	    }
	}

