package Listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class l1 implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Succeed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test failure");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("TestSkipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("TestFailedButWithinSuccessPercentage");
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("TestFailedWithTimeout");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("ContextStarted");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("TestFinished");
	}
	

}
