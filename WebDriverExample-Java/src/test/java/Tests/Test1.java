package Tests;
import java.util.List;
import java.util.concurrent.TimeUnit;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driverUtilities.DriverUtilities;



public class Test1 {
	
	WebDriver driver;
	
	@Before
	public void preConditions() throws InterruptedException {
		
		DriverUtilities myDriverUtilities = new DriverUtilities();
		driver = myDriverUtilities.getDriver();
				
	}
	
		
	@Test
	public void main() {
			 
		
		driver.get("https:www.facebook.com");
	}
	
/*	@After
	public void teardown() {
		
		driver.quit();*/
		
	}
	
	


