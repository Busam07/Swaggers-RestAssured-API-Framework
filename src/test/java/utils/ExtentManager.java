package utils;

	import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

	public class ExtentManager {
	    private static ExtentReports extent;

	    public static ExtentReports getInstance() {
	        if (extent == null) {
	        	String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	            String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
	            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
	            reporter.config().setReportName("Automation Test Results");
	            reporter.config().setDocumentTitle("Test Execution Report");
	            reporter.config().setTheme(Theme.DARK);

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);
	            extent.setSystemInfo("Tester", "Sai Srinivas");
	            extent.setSystemInfo("Environment", "QA");
	        }
	        return extent;
	    }
	}
