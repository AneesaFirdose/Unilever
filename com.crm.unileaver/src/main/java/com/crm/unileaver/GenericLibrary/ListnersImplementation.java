package com.crm.unileaver.GenericLibrary;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListnersImplementation extends BaseClass implements ITestListener {
	seleniumUtility sutil=new seleniumUtility();
	JavaUtilty jutil=new JavaUtilty();
	ExtentReports report;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodname=result.getName();
		test=report.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname=result.getName();
		test.log(Status.PASS, methodname+"passes");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodname=result.getName();
		try {
			sutil.getscreenshot(driver,methodname);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
	
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		String name=result.getName();
		try {
			sutil.getscreenshot(driver, name);
			
		} catch (Exception e) {
			
		}
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	
	}

	@Override
	public void onStart(ITestContext context) {
		String format=jutil.getDateAndTime();
		ExtentSparkReporter reporter=new ExtentSparkReporter("./ExtentReporter/report"+format+".html");
		reporter.config().setDocumentTitle("unilever Project");
		reporter.config().setReportName("Unilever Project");
		reporter.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("url","http://localhost:888");
		report.setSystemInfo("os", "windows");
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("test engineer","aneesa");
	}

	@Override
	public void onFinish(ITestContext context) {
	report.flush();
	}
	
	
}
