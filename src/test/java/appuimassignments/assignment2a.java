package appuimassignments;

import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.text.Utilities;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.appmanagement.ApplicationState;

public class assignment2a {
  @Test
  public void f() throws MalformedURLException {
	  UiAutomator2Options option = new UiAutomator2Options();
		option.setCapability("platformName", "Android");
		option.setCapability("appium:automationName", "UiAutomator2");
		option.setCapability("appium:deviceName", "emulator-5554");
	option.setCapability("appium:app", "C:\\Users\\ramgopal\\eclipse-workspace\\mobileapptesting\\demo.apk");
		
		URL url = new URL("http://127.0.0.1:4723/");
		AndroidDriver driver = new AndroidDriver(url, option);
		
		System.out.println("Session id:"+ driver.getSessionId() );
		System.out.println("Session created");
		
		String appPackageName = "io.appium.android.apis"; 
		
		ApplicationState state = driver.queryAppState(appPackageName);
		
		System.out.println("Application State: " + state);
	  
  }
}
