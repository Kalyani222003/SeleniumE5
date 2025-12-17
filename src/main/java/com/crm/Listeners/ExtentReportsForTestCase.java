package com.crm.Listeners;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.Listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.Baseclass.BaseClass;



public class ExtentReportsForTestCase extends BaseClass implements ITestListener{
	private static final String DynamicName = null;
	public static ExtentSparkReporter spark=null;
	public static ExtentReports report=null;
	public static ExtentTest test=null;
	
	@Override
	public void onTestStart(ITestResult result) {
		String name= result.getMethod().getMethodName();
		Reporter.log(name+"is onTestStart",true);
		//CreateTestCase And AttachDetails
		test= report.createTest(name);	
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		String name= result.getMethod().getMethodName();
		Reporter.log(name+"is onTestSuccess",true);
	}
	@Override
	public void onTestFailure (ITestResult result) {
		String date= LocalDateTime.now().toString().replace(':','-');
		String name= result.getMethod().getMethodName();
		String DynamicName=date+name;
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		Reporter.log(name+"is onTestFailure",true);
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from= ts.getScreenshotAs(OutputType.FILE);
		File to = new File(".src\\main\\resources\\Screenshot\\"+DynamicName+".png");
				try {
					FileHandler.copy(from,to);
					
				} catch (IOException e) {
					// TODO: handle exception
					e.printStackTrace();
				}	
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		String name= result.getMethod().getMethodName();
		Reporter.log(name+"is onTestSkipped",true);	
	}
	@Override
	public void onStart(ITestContext context) {
		Reporter.log("onStart",true);
		spark= new ExtentSparkReporter(".\\src\\test\\resources\\ReportExtent");
		//configure
		spark.config().setDocumentTitle("OrangeHRM");
		spark.config().setReportName("KalyaniKumeriya");
		spark.config().setTheme(Theme.DARK);
		//ExtentReport
		report= new ExtentReports();
		//set system= configuration
		report.setSystemInfo("System Brand", "HP Victus");
		report.setSystemInfo("OS", "Windows-11");
		report.setSystemInfo("Browser","Chrome-111");
		//attach spark to report
		report.attachReporter(spark);	
	}
	
}

