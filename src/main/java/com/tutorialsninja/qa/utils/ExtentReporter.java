package com.tutorialsninja.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {
	
	public static ExtentReports generateExtentReport() {
		
		ExtentReports extentreport = new ExtentReports();
		File extentReportFile = new File(System.getProperty("user.dir")+"\\test-output\\ExtentReports\\extentReport.html");
		ExtentSparkReporter sparkreporter = new ExtentSparkReporter(extentReportFile);
		sparkreporter.config().setTheme(Theme.DARK);
		sparkreporter.config().setReportName("Tutorials Ninja Test Automation Results Report");
		sparkreporter.config().setDocumentTitle("TN Automation Report");
		sparkreporter.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss");
		
		extentreport.attachReporter(sparkreporter);
		
		Properties configprop = new Properties();
		File configpropfile = new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\tutorialsninja\\qa\\config\\config.properties");
		try {
		FileInputStream fisconfig = new FileInputStream(configpropfile);
		configprop.load(fisconfig);
		}catch(Throwable e) {
			e.printStackTrace();
		}
		
		extentreport.setSystemInfo("Application URL",configprop.getProperty("url"));
		extentreport.setSystemInfo("Browser Name",configprop.getProperty("browserName"));
		extentreport.setSystemInfo("Email",configprop.getProperty("ValidEmail"));
		extentreport.setSystemInfo("Password",configprop.getProperty("Password"));
		
		return extentreport;
		
	}

}
