package extent_listeners;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base_library.Baselibrary;

public class Extent_manager 
{

    private static ExtentReports extent;

    public static ExtentReports createInstance(String fileName) {

        ExtentSparkReporter htmlReporter = new ExtentSparkReporter(fileName);

        htmlReporter.config().setTheme(Theme.STANDARD);
        htmlReporter.config().setDocumentTitle("Automation Report");
        htmlReporter.config().setEncoding("utf-8");
        htmlReporter.config().setReportName("Test Execution Report");

        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);

        extent.setSystemInfo("Tester", "Abhishek Sharma");
        extent.setSystemInfo("Organization", "Paktolus");
        extent.setSystemInfo("Build", "DemoQA");

        return extent;
    }

    public static String screenshotName;

    public static String captureScreenshot()
    {
    	
        File dir = new File(System.getProperty("user.dir"), "\\reports");
        if(dir.exists())
        {
        	dir.mkdir();
        }
        File scrFile = ((TakesScreenshot) Baselibrary.driver).getScreenshotAs(OutputType.FILE);
        Date d = new Date();
        screenshotName = d.toString().replace(":", "").replace(" ", "") + ".png";

        String path = System.getProperty("user.dir") + "\\reports\\" + screenshotName;

        try {
            FileUtils.copyFile(scrFile, new File(path));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return path;
    }
}