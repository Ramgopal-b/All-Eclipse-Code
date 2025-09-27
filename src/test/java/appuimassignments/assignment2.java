package appuimassignments;


import java.io.File;
import java.io.IOException;
import java.net.URL;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options; 

public class assignment2 {
	private static AppiumDriver option;
	 @Test
	 public void sessionconnection() throws IOException {
		  UiAutomator2Options option = new UiAutomator2Options();
			option.setCapability("platformName", "Android");
			option.setCapability("appium:automationName", "UiAutomator2");
			option.setCapability("appium:deviceName", "emulator-5554");
			option.setCapability("appium:app", "C:\\Users\\ramgopal\\eclipse-workspace\\mobileapptesting\\demo.apk");
			
			URL url = new URL("http://127.0.0.1:4723/");
			AndroidDriver driver = new AndroidDriver(url, option);
			
			System.out.println("Session id:"+ driver.getSessionId() );
			System.out.println("Session created");

		
			
			
			
	          
	    }

	   
}
	    
