package Listeners;

import org.testng.*;
import Utils.ExtentManager;

//Listeners + Extent Reports

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.initReports();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentManager.test =
                ExtentManager.extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentManager.test.fail(result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flushReports();
    }
}