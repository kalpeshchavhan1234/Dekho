package eionix_Assignment;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Utility_Box {

	public static ExtentReports getReport() {
		String filePath = System.getProperty("user.dir") + "/Reports/" + System.currentTimeMillis() + "MyR.html";
		ExtentSparkReporter reportt = new ExtentSparkReporter(filePath);

		reportt.config().setReportName("Automation Report");
		reportt.config().setDocumentTitle("Test Result");

		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reportt);

		return extent;

	}

	public static String screenshot(WebDriver driver, String testName) throws IOException {

		TakesScreenshot ts = (TakesScreenshot) driver;

		String path = System.getProperty("user.dir") + "/Reports/" + testName + System.currentTimeMillis() + ".jpg";

		File file = ts.getScreenshotAs(OutputType.FILE);

		File destFile = new File(path);

		FileUtils.copyFile(file, destFile);

		return path;
	}

	public List<HashMap<String, String>> getJsonData(String filePath) throws IOException {

		String jsonContent = new String(Files.readAllBytes(Paths.get(filePath)));

		ObjectMapper mapper = new ObjectMapper();

		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});

		return data;

	}

}
