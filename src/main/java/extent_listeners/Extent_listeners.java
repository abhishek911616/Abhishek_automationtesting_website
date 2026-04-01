package extent_listeners;

import java.util.Arrays;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.markuputils.*;

public class Extent_listeners implements ITestListener {

    private static ExtentReports extent;

    public static ThreadLocal<ExtentTest> testReport = new ThreadLocal<>();

    static Date d = new Date();
    static String fileName = "Extent_" + d.toString().replace(":", "").replace(" ", "") + ".html";

    static {
        extent = Extent_manager.createInstance(System.getProperty("user.dir") + "\\reports\\" + fileName);
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = extent.createTest(
                result.getTestClass().getName() + " :: " + result.getMethod().getMethodName());

        testReport.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) 
    {

        String methodName = result.getMethod().getMethodName();

        String logText = "<b>TEST CASE PASSED: " + methodName + "</b>";

        Markup m = MarkupHelper.createLabel(logText, ExtentColor.GREEN);

        testReport.get().pass(m);
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String exceptionMessage = Arrays.toString(result.getThrowable().getStackTrace());

        testReport.get().fail("<details><summary><b><font color='red'>Exception Occurred: Click to expand</font></b></summary>"
                + exceptionMessage.replaceAll(",", "<br>") + "</details>");

        // Screenshot
        String path = Extent_manager.captureScreenshot();

        testReport.get().fail("<b><font color='red'>Screenshot of Failure</font></b>",
                MediaEntityBuilder.createScreenCaptureFromPath(path).build());

        Markup m = MarkupHelper.createLabel("TEST CASE FAILED", ExtentColor.RED);

        testReport.get().log(Status.FAIL, m);
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        String methodName = result.getMethod().getMethodName();

        String logText = "<b>TEST CASE SKIPPED: " + methodName + "</b>";

        Markup m = MarkupHelper.createLabel(logText, ExtentColor.YELLOW);

        testReport.get().skip(m);
    }

    public static void captureScreenshot(String message) {

        String path = Extent_manager.captureScreenshot();

        testReport.get().pass("<b><font color='green'>" + message + "</font></b>",
                MediaEntityBuilder.createScreenCaptureFromPath(path).build());
    }

    @Override
    public void onFinish(ITestContext context) {

        if (extent != null) {
            extent.flush();
        }
    }

    @Override public void onStart(ITestContext context) {}
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
}