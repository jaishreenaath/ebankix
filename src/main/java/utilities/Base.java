package utilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.interactions.PointerInput.Kind;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.remote.DesiredCapabilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class Base 
{
	
	public static AndroidDriver driver;
	
	public static URL url;
	
	public static DesiredCapabilities cap;
	
	public static ExtentSparkReporter spark;
	
	public static ExtentReports extent;
	
	public static void applaunch() throws MalformedURLException
	{
		
		url = new URL("http://127.0.0.1:4723/");
		
		cap = new DesiredCapabilities();
		
		cap.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");
		
		cap.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
		
		cap.setCapability(MobileCapabilityType.DEVICE_NAME, "emulator-5554");
		
		cap.setCapability(MobileCapabilityType.APP, "F:\\Jai\\Mobile Automation Projects\\Sample APK\\ebank.apk");
		
		cap.setCapability("newCommandTimeout", 300); // Appium will wait for next line 300 means 5 minutes and 400 means 6.40 minutes.
		
		driver = new AndroidDriver(url, cap);
		
	}
	
	public static void chromelaunch()
	{
		DesiredCapabilities cap1 = new DesiredCapabilities();
		
		cap1.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");
		
		cap1.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
		
		cap1.setCapability(MobileCapabilityType.DEVICE_NAME, "emulator-5554");
		
		cap1.setCapability(MobileCapabilityType.BROWSER_NAME, "Chrome");
	
		cap1.setCapability("chromedriverExecutableDir", "F:\\Jai\\Mobile Automation Projects\\driverdownload");
		
		cap1.setCapability("newCommandTimeout", 300);
	        
	    driver = new AndroidDriver(url,cap1);
	
	}
	
	public static void swipetologinpage()
	{
		int startx = 207;
		
		int starty = 2984;
		
		int endx= 1255;
		
		int endy = 2984;
		
		PointerInput point = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		
		Sequence s = new Sequence(point, 0);

	    Duration duration = Duration.ofMillis(500); // Adjust this duration as needed        

	    s.addAction(point.createPointerMove(duration, Origin.viewport(), startx, starty));
	        
	    s.addAction(point.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        
	    s.addAction(point.createPointerMove(duration, Origin.viewport(), endx, endy));
	        
	    s.addAction(point.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	    driver.perform(Arrays.asList(s));
		
		
	}
	
	public static void hold(int a) throws InterruptedException
	{
		
		Thread.sleep(a);
		
	}
	
	public static void startreport()
	{
		
		spark = new ExtentSparkReporter("./Reports//Login.html");
		
		extent = new ExtentReports();
		
		extent.attachReporter(spark);
		
		extent.setSystemInfo("Tester Name", "Jaishreenaatth");
		
		extent.setSystemInfo("Project", "Ebankix");
				
	}
	
	public static void stopreport()
	{		
		extent.flush();
	}
	
	public static WebElement xpath(String text)
	{
		
		return driver.findElement(By.xpath(text));
	}


	public static void horizontalscroll(int sx, int sy, int ex, int ey)
	{
		
		int startx = sx;
		
		int starty = sy;
		
		int endx= ex;
		
		int endy = ey;
		
		PointerInput point = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		
		Sequence s = new Sequence(point, 0);

	    Duration duration = Duration.ofMillis(500); // Adjust this duration as needed        

	    s.addAction(point.createPointerMove(duration, Origin.viewport(), startx, starty));
	        
	    s.addAction(point.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        
	    s.addAction(point.createPointerMove(duration, Origin.viewport(), endx, endy));
	        
	    s.addAction(point.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	    driver.perform(Arrays.asList(s));
		
	}
	
	public static String screenshot()
	{
		
		TakesScreenshot tk = (TakesScreenshot)driver;
		
		return tk.getScreenshotAs(OutputType.BASE64);
		
	}
}
