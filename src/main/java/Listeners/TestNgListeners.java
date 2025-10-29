package Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import io.qameta.allure.Allure;

public class TestNgListeners implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		Allure.label("Test case has been started",result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Allure.label("Test case success",result.getMethod().getMethodName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		
	}

	@Override
	public void onFinish(ITestContext context) {
		
	}

}
