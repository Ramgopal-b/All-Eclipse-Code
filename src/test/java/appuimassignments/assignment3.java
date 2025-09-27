package appuimassignments;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.appmanagement.ApplicationState;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.Collections;

public class assignment3 {
  @Test
  public void f() throws MalformedURLException, InterruptedException {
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

	
      driver.findElement(AppiumBy.accessibilityId("Views")).click();
      
    
      driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Drag and Drop\"))")).click();


      WebElement dragdrop = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_3"));
      
     

      
      driver.executeScript("mobile:dragGesture",ImmutableMap.of(
    		  "elementId",((RemoteWebElement)dragdrop).getId(),
    		  "endX",729,
    		  "endY",1156));
    		  Thread.sleep(5000);
    		  String resultmsg=driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_result_text")).getText();
    		  System.out.println("The result message is:"+resultmsg);

	  
  }
}
