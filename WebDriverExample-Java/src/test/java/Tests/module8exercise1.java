package Tests;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import driverUtilities.DriverUtilities;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.apache.commons.io.FileUtils; 


public class module8exercise1 {
	
WebDriver driver;
	
	@Before
	public void preConditions() throws InterruptedException {
		
		DriverUtilities myDriverUtilities = new DriverUtilities();
		driver = myDriverUtilities.getDriver();
		
		/* Maximise the page at the start of the test */
		driver.manage().window().maximize();
		
		/* At the start of the test capture the browser name and browser version
			Print these values to the console after capturing them so it is clear 
			which browser and which version of this browser is being used to execute 
			the test */
		
		
		
		
		System.out.println(((RemoteWebDriver) driver).getCapabilities().getBrowserName());
		
		/* Issue in training laptop so cannot display browser version*/
		System.out.println(((RemoteWebDriver) driver).getCapabilities().getVersion());

		
				
	}
	
		
	@Test
	public void main() {
			 
		
		/* Load the website - http://www.bbc.co.uk*/

		driver.get("https://www.bbc.co.uk");
		
		/*Every time a new page is loaded or refreshed print the page URL */
		/* and browser title to the console */
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		/*Every time a new page is loaded or refreshed take a screenshot 
		 * of the browser and save this as a file in a relevant location 
		 * on the C drive  */

		File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		try {
			FileUtils.copyFile(scrFile, new File("C:\\Users\\manisha.singh\\Pictures\\screenshot.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
		/*Refresh the page */
		driver.navigate().refresh();
		
		/*Every time a new page is loaded or refreshed print the page URL */
		/* and browser title to the console */
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		/* Load the website - http://www.google.co.uk */

		driver.get("https://www.google.com");
		
		/*Every time a new page is loaded or refreshed print the page URL */
		/* and browser title to the console */
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		/* Go back to the website - http://www.bbc.co.uk */

		driver.navigate().back();
		
		/*Every time a new page is loaded or refreshed print the page URL */
		/* and browser title to the console */
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		/* Go forward to the website - http://www.google.co.uk */

		driver.navigate().forward();
		
		/*Every time a new page is loaded or refreshed print the page URL */
		/* and browser title to the console */
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		
		
		
		
		/* Close the browser window */
		driver.close();
		
		
	
	}
	
/*	@After
	public void teardown() {
		
		driver.quit();*/

}
