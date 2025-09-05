package com.crm.unileaver.GenericLibrary;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ObjectRepository.Homepage;
import ObjectRepository.LoginPage;

public class BaseClass {
	
	seleniumUtility sutil=new seleniumUtility();
	FileUtils f=new FileUtils();
	public static WebDriver driver;
	
	@BeforeSuite
	public void conectToDatabase() {
		Reporter.log("database connected",true);
	}
	
	@BeforeTest
	public void launchBrowser() throws IOException {
	driver=new ChromeDriver();
	sutil.maximizeBrowser(driver);
	sutil.implicitwait(driver);
	String URL=f.readDataFromProperty("url");
	driver.get(URL);
    }

   @BeforeMethod
   public void login() throws IOException {
   LoginPage lp=new LoginPage(driver);
   String UN=f.readDataFromProperty("username");
   String PW=f.readDataFromProperty("password");
   lp.login(driver, UN, PW);
   }
   
   @AfterMethod
   public void logoutfromvtiger()
   {
	   
	   Homepage hp=new Homepage(driver);
	   hp.logout(driver);
   }
   @AfterTest
	public void closeBrowser()
	{
		sutil.closeBrowser(driver);
	}
	
	@AfterSuite
	public void disconnectDatabase()
	{
		Reporter.log("database disconnected", true);
	}


	
	

}

