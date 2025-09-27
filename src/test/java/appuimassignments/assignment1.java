package appuimassignments;

import java.net.MalformedURLException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class assignment1 {
  @Test
  public void sessionconnection() throws MalformedURLException {
	  UiAutomator2Options option = new UiAutomator2Options();
		option.setCapability("platformName", "Android");
		option.setCapability("appium:automationName", "UiAutomator2");
		option.setCapability("appium:deviceName", "emulator-5554");
		
		
		URL url = new URL("http://127.0.0.1:4723/");
		AndroidDriver driver = new AndroidDriver(url, option);
		
		System.out.println("Session id:"+ driver.getSessionId() );
		System.out.println("Session created");
  }
}
