package com.BaseClass;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseClass {

	public static WebDriver driver;
	public static ExtentReports extent;
	public static ExtentTest test;

	// -----------------------
	// Setup Methods
	// ------------------------

	public void startReport() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/AutomationReport.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);
	}

	
	public WebDriver startBrowser(String browserName,String url) {
		try {
			if (browserName.equalsIgnoreCase("Chrome")) {
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			} else if (browserName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}
			test = extent.createTest("Automation Test Started");
			driver.get(url);
			test.info("Browser launched and URL opened: " + url);

		} catch (Exception e) {
			Assert.fail("ERROR : OCCURS DURING BROWSER LAUNCH");
		}
		driver.manage().window().maximize();
		return driver;

		
	}

	public WebElement waitForElement(By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public void click(By locator) {
		try {
			waitForElement(locator).click();
			test.pass("Clicked element: " + locator.toString());
		} catch (Exception e) {
			test.fail("Failed to Click: " + locator.toString());
			throw e;
		}
	}

	public void type(By locator, String value) {
		try {
			WebElement ele = waitForElement(locator);
			ele.clear();
			ele.sendKeys(value);
			test.pass("Type '" + value + "'into: " + locator.toString());
		} catch (Exception e) {
			test.fail("Fail to type in element: " + locator.toString());
			throw e;
		}
	}

	public String getText(By locator) {
		try {
			String txt = waitForElement(locator).getText();
			test.pass("Got text from element: " + locator.toString());
			return txt;
		} catch (Exception e) {
			test.fail("Failed to get text: " + locator.toString());
			throw e;
		}
	}

	public boolean isDisplayed(By locator) {
		try {
			boolean status = waitForElement(locator).isDisplayed();
			test.pass("Element displayed: " + locator.toString());
			return status;
		} catch (Exception e) {
			test.fail("Element not displayed: " + locator.toString());
			return false;
		}
	}
	
	public void closeBrowser() {
		if(driver!=null) {
			driver.quit();
			test.info("Browser closed");
		}
	}
	
	public void endReport() {
		extent.flush();
	}
	
	
	
	
	
}
