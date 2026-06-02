package com.ReuseableFunction;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.flipcart.baseclass.library;

public class SeliniumReusable extends library {
	  // Constructor
	public  SeliniumReusable(WebDriver driver) {
		this.driver = driver;
		
	}
                   // Enter  the text of element.
	public void Entervalue(WebElement element, String text) 
	{
		
		try
		{
			element.sendKeys(text);
		}
		catch(Exception e)
		{
			System.out.println("No Such Element Exception");
		}
	}
	
	 // Click  the  Element 
	public void click(WebElement element) 
	{
		try
		{
			element.click();
		}
		catch(Exception e)
		{
			System.out.println("No Such Element Exception");
		}
	}
	     // get the title of page.
	public void gettitle() {
		try
		{
	 System.out.println(driver.getTitle());
		}
		catch (Exception e) {
			System.out.println("Coldent get Title");
		}
	}
	     // get screenshot of page.
	public void screenshort(String path) {
		 TakesScreenshot ts = (TakesScreenshot)driver;
		        File Source = ts.getScreenshotAs(OutputType.FILE);
		        try 
		        {
					FileUtils.copyDirectory(Source,new File(path));
					
				} catch (Exception e) {
					System.out.println("Screenshort not Found");
				}

	}
	
	
	
	
	
	
	
	
	
	
	
	
}
