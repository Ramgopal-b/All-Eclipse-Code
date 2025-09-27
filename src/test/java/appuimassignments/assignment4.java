
	  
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

	  public class assignment4 {
	  	private static AppiumDriver option;
	  	 @Test
	  	 public void screenshot() throws IOException {
	  		  UiAutomator2Options option = new UiAutomator2Options();
	  			option.setCapability("platformName", "Android");
	  			option.setCapability("appium:automationName", "UiAutomator2");
	  			option.setCapability("appium:deviceName", "emulator-5554");
	  			option.setCapability("appium:app", "C:\\Users\\ramgopal\\eclipse-workspace\\mobileapptesting\\demo.apk");
	  			
	  			URL url = new URL("http://127.0.0.1:4723/");
	  			AndroidDriver driver = new AndroidDriver(url, option);
	  			
	  			System.out.println("Session id:"+ driver.getSessionId() );
	  			System.out.println("Session created");

	  		
	  			UiAutomator2Options options = new UiAutomator2Options();

	  			AppiumDriver driver1 = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

	  			
	  			
	  	            TakesScreenshot ts = (TakesScreenshot) driver1;
	  	            File srcFile = ts.getScreenshotAs(OutputType.FILE);

	  	            // IMPORTANT: Replace this path with where you want to save the screenshot
	  	            File destFile = new File("E:\\New folder\\screenshot.png");

	  	            FileHandler.copy(srcFile, destFile);
	  	            System.out.println("Screenshot saved successfully to " + destFile.getAbsolutePath());
	  	       
	  	    
	  	    

  }
}
