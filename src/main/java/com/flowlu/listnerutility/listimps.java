package com.flowlu.listnerutility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.flowlu.generic.webdriverutility.UtilityClassObject;

public class listimps implements ITestListener, ISuiteListener {
	public ExtentReports report;
	public ExtentSparkReporter spark;
	public ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		System.out.println("==> Report Configuration <==");
		spark = new ExtentSparkReporter("./Advancereport/report" + time + ".html");
		spark.config().setDocumentTitle("CRM Application");
		spark.config().setReportName("testname");
		spark.config().setTheme(Theme.STANDARD);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("Browser", "Chrome");

	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("===> Report Backup <===");
		report.flush();
		test.log(Status.PASS, "==> Suite Completed <==");
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("===>" + result.getMethod().getMethodName() + "<====");
		test = report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
		test.log(Status.INFO, result.getMethod().getMethodName() + "===>Started<===");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("===>" + result.getMethod().getMethodName() + "<====");
		test.log(Status.INFO, result.getMethod().getMethodName() + "==> Compelted <==");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		// UtilityClassObject.setDriver(null);
		TakesScreenshot ts = (TakesScreenshot) UtilityClassObject.getDriver();
		String src = ts.getScreenshotAs(OutputType.BASE64);
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		// File date = new File("./screenshots/" + testname + " " + time + ".png");
		test.addScreenCaptureFromBase64String(src, testname + " " + time);
		test.log(Status.FAIL, result.getMethod().getMethodName() + "==> Failed <==");
		System.out.println("failure executed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}
}
