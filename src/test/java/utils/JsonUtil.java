package utils;

	import com.fasterxml.jackson.databind.ObjectMapper;

	public class JsonUtil {

	    private static ObjectMapper mapper = new ObjectMapper();

	    // Convert Java object to JSON string
	    public static String toJson(Object obj) {
	        try {
	            return mapper.writeValueAsString(obj);
	        } catch (Exception e) {
	            throw new RuntimeException("Failed to convert object to JSON", e);
	        }
	    }

	    // Convert JSON string to Java object
	    public static <T> T fromJson(String json, Class<T> clazz) {
	        try {
	            return mapper.readValue(json, clazz);
	        } catch (Exception e) {
	            throw new RuntimeException("Failed to convert JSON to object", e);
	        }
	    }
	}

