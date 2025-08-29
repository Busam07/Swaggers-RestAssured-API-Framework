package utils;

	import org.testng.annotations.DataProvider;

	public class DataProviderUtil {

	    // 🔹 Dynamic endpoints for scalable testing
	    @DataProvider(name = "endpoints")
	    public static Object[][] endpoints() {
	        return new Object[][] {
	                {"/pet/findByStatus?status=available"},
	                {"/pet/findByTags?tags=dog"},
	                {"/user/login"},
	                {"/store/inventory"}
	        };
	    }


}
