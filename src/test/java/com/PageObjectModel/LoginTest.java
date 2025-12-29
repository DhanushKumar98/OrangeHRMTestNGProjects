package com.PageObjectModel;

import org.openqa.selenium.By;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.BaseClass.BaseClass;
import com.pageObjectManager.PageObjectManager;

public class LoginTest  extends BaseClass {
	PageObjectManager pageObjectManager = new PageObjectManager();
	
	@BeforeTest
	public void setupReport() {
		startReport();
	}
	
	@Parameters({"browserName","url"})
	@BeforeClass
	public void launchBrowser(String browserName,String url) {
		startBrowser(browserName,url);
		//pageObjectManager.getFileReaderManager().getDataProperty("browser"),pageObjectManager.getFileReaderManager().getDataProperty("url")
	}
	
	@Test
	public void loginTest() {
		type(By.cssSelector("input[placeholder='Username']"),"Admin");
		type(By.cssSelector("input[placeholder='Password']"),"admin123");
		click(By.cssSelector("button[type='submit']"));
		
		isDisplayed(By.cssSelector(".oxd-text.oxd-text--h6.oxd-topbar-header-breadcrumb-module"));
	}
	
	@AfterClass
	public void tearDown() {
		closeBrowser();
	}
	
	@AfterTest
	public void generateReport() {
		endReport();
	}
	
	
}
