package org.test.qa;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cucumber {
	 @Test
	    public void openGoogle() throws InterruptedException {

	        // Launch Chrome Browser
	        WebDriver driver = new ChromeDriver();

	        // Open Website
	        driver.get("https://www.google.com");

	        // Maximize Window
	        driver.manage().window().maximize();

	        // Wait 5 seconds
	        Thread.sleep(5000);

	        // Close Browser
	        driver.quit();
	    }


}
