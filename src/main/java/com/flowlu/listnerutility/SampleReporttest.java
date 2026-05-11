package com.flowlu.listnerutility;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReporttest {
	ExtentReports report;

	@BeforeSuite
	public void createcontactTest() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./Advancereport/report.html");
		spark.config().setDocumentTitle("CRM test suite result");
		spark.config().setReportName("testname");
		spark.config().setTheme(Theme.STANDARD);

		ExtentReports report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "windows-10");
		report.setSystemInfo("browser", "chrome");

	}

	@AfterSuite

	public void config() {
		report.flush();
	}
}
