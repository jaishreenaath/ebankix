package basic;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.net.MalformedURLException;
import java.util.List;
import java.util.Set;

import org.checkerframework.checker.lock.qual.Holding;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.appium.java_client.AppiumBy;
import utilities.Base;

public class Register extends Base
{
	
	public static String email = "krish@mailinator.com";
	
	@BeforeClass
	public void start() throws MalformedURLException
	{
				
		applaunch();
		
		startreport();
			
	}
	
	
	@AfterClass
	public void stop()
	{
		stopreport();
	}
	
	public void controlalldelete() throws AWTException
	{
		Robot r = new Robot();
		
		r.keyPress(KeyEvent.VK_CONTROL);
		
		r.keyPress(KeyEvent.VK_A);
				
		r.keyRelease(KeyEvent.VK_CONTROL);
		
		r.keyRelease(KeyEvent.VK_A);
		
        r.keyPress(KeyEvent.VK_DELETE);
        
        r.keyRelease(KeyEvent.VK_DELETE);
	}
	
	@Test(priority = 0 ,enabled = false)
	public void register() throws InterruptedException
	{
		
		ExtentTest test = extent.createTest("Register");
		
		hold(2000);
		
		driver.findElement(By.xpath("//android.widget.LinearLayout//android.widget.Button[@text='Allow']")).click();
		
		hold(5000);
		
		swipetologinpage();
		
		hold(1500);
		
		driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Sign')]")).click();
		
		hold(3000);
		
		driver.findElement(By.xpath("//android.widget.TextView[@text='Select Profile Type']")).click();
		
		hold(1000);
		
		xpath("//android.widget.TextView[@text='Personal']").click();
		
		hold(1000);
		
		xpath("//android.widget.EditText[1]").sendKeys("Jai");
		
		hold(1000);
		
		xpath("//android.widget.TextView[@text='Last Name']//following-sibling::android.widget.EditText").sendKeys("Test");
		
		hold(1500);
		
		xpath("//android.widget.TextView[@text='Username']//following-sibling::android.widget.EditText").sendKeys("Jaishreenaatth");
		
		hold(1000);
		
		xpath("//android.widget.TextView[@text='Email']//following-sibling::android.widget.EditText").sendKeys(email);
		
		hold(1000);
		
		xpath("//android.widget.TextView[@text='Confirm Email']//following-sibling::android.widget.EditText").sendKeys(email);
		
		hold(1000);

		xpath("//android.widget.TextView[@text='Password']//following-sibling::android.widget.EditText").sendKeys("Shree@123");
		
		hold(1000);
		
		xpath("//android.widget.TextView[@text='Confirm Password']//following-sibling::android.widget.EditText").sendKeys("Shree@123");
		
		hold(1000);
		
		//horizontalscroll(2800, 977);
		
		hold(3500);
		
		xpath("//android.widget.TextView[@text='Question']//following-sibling::android.view.ViewGroup").click();
		
		hold(1000);
		
		xpath("//android.widget.TextView[contains(@text,'first pet?')]").click();
		
		hold(1000);
		
		xpath("//android.widget.TextView[@text='Answer']//following-sibling::android.widget.EditText").sendKeys("paulo");
		
		hold(1500);
		
		xpath("(//com.horcrux.svg.Q)[3]").click();
		
		hold(1000);
		
		driver.findElement(By.xpath("//android.view.ViewGroup[contains(@content-desc,'Sign up')]//following-sibling::android.view.ViewGroup")).click();
		
		hold(2000);
		
		test.log(Status.PASS, "Register successfully completed");
		
		test.addScreenCaptureFromBase64String(screenshot());
		
		hold(1500);
		
		chromelaunch();
		
		Set<String> contexts = driver.getContextHandles();
		
		for (String context : contexts) {
			
			System.out.println(context);
			
		}
		
		driver.context("CHROMIUM");
		
		hold(2000);
		
		// Go to appium inspector change the Webview_Chrome in dropdown instead of Native_App
		
		driver.get("https://www.mailinator.com");
		
		hold(3000);
		
		driver.findElement(By.id("search-mobile")).sendKeys(email);
		
		hold(1000);
		
		driver.findElement(By.xpath("//*[contains(@class, 'bi-chevron-right')]")).click();

		hold(4000);
//		
		
	}
	
	
	@Test(priority = 1)
	public void login() throws InterruptedException, ReflectiveOperationException, AWTException
	{
		ExtentTest test = extent.createTest("Login");
		
		hold(2000);
		
		driver.findElement(By.xpath("//android.widget.LinearLayout//android.widget.Button[@text='Allow']")).click();
		
		hold(5000);
		
		swipetologinpage();
		
		hold(3000);
		
		WebElement username = xpath("//android.widget.TextView[@text='Username (or) Email Address']//following-sibling::android.widget.EditText");
		
		username.click();
		
		username.sendKeys("testsuper");
		
		hold(1500);
		
		WebElement pass = xpath("//android.widget.TextView[@text='Password']//following-sibling::android.widget.EditText");
		
		pass.click();
		
		pass.sendKeys("Pixel@123");
		
		hold(1000);
		
		WebElement loginsubmit = xpath("(//android.view.ViewGroup//android.widget.TextView[@text='Login'])[2]");
		
		loginsubmit.click();
		
		hold(5000);
		
		if (xpath("//android.view.ViewGroup[@content-desc='Skip for now']//android.view.ViewGroup").isDisplayed() )
		{
			
			xpath("//android.view.ViewGroup[@content-desc='Skip for now']//android.view.ViewGroup").click();
			
		}
		else {
			System.out.println("There is no skip button");
		}
		
		hold(5000);
		
		xpath("(//android.widget.ScrollView//android.view.ViewGroup//android.view.ViewGroup)[2]").click();
		
		hold(2500);
		
		WebElement myaccount = xpath("//android.view.ViewGroup[@content-desc='My Account']//android.widget.TextView[@text='My Account']");
		
		myaccount.click();
		
		hold(1500);
		
		WebElement editprofile = xpath("//android.view.View[@content-desc='Edit Profile']//descendant-or-self::android.widget.TextView[@text='Edit Profile']");
		
		editprofile.click();
		
		hold(4000);
		
		WebElement firstname = xpath("//android.widget.TextView[@text='First Name']//following-sibling::android.widget.EditText[@text='test']");
		
		firstname.click();
		
		hold(500);
		
		controlalldelete();
		
		hold(500);
		
		firstname.sendKeys("Jai");
		
		hold(1000);
		
		WebElement lastname = xpath("//android.widget.TextView[@text='Last Name']//following-sibling::android.widget.EditText[@text='super']");
		
		lastname.click();
		
		controlalldelete();
		
		hold(500);
		
		lastname.sendKeys("Shreenaatth");
		
		hold(1000);
		
		horizontalscroll(600, 2800, 600, 1344);
		
		hold(2000);
		
		WebElement dob = xpath("(//android.widget.TextView[@text='Date of Birth']//following-sibling::android.view.ViewGroup//android.widget.TextView)[1]");
		
		dob.click();
		
		hold(1000);
		
		horizontalscroll(521, 1729, 521, 1326);
		
		hold(1000);
		
		horizontalscroll(817, 1747, 817, 1326);
		
		hold(1000);
		
		for (int i = 0; i <=10 ; i++) {
			
			horizontalscroll(971, 1326, 971, 1747);
			
			hold(500);
			
		}
		
		hold(1000);
		
		driver.findElement(AppiumBy.accessibilityId("Confirm")).click();
		
		hold(2500);
		
		WebElement phonenumber = xpath("(//android.widget.TextView[contains(@text,'Phone')]//following-sibling::android.widget.EditText)[1]");
		
		phonenumber.click();
		
		hold(1000);
		
		phonenumber.sendKeys("7485692544");
		
		hold(1000);
		
		driver.hideKeyboard();
		
		hold(1500);
		
		WebElement doctype = xpath("//android.view.ViewGroup[@content-desc='Select Document Type']//android.widget.TextView[@text='Select Document Type']");
		
		doctype.click();
		
		hold(1000);
		
		WebElement selectdoctype = xpath("//android.view.ViewGroup[@content-desc='Passport']//android.widget.TextView[@text='Passport']");
		
		selectdoctype.click();
		
		hold(3000);
		
		WebElement idnum = xpath("(//android.widget.TextView[@text='ID Number']//following-sibling::android.widget.EditText)[1]");
		
		idnum.click();
		
		hold(1000);
		
		idnum.sendKeys("23423");
		
		hold(1500);
		
		driver.hideKeyboard();
		
		hold(1000);
		
		WebElement countryresidence = xpath("(//android.widget.TextView[@text='Country of Residence']//following-sibling::android.view.ViewGroup[@content-desc='Select Country'])[1]");
		
		countryresidence.click();
		
		hold(1500);
		
			
			for (int i = 0; i <=14; i++) 
			{
				
				List<WebElement> countries = driver.findElements(By.xpath("//android.view.ViewGroup[@content-desc]"));
				
				for (WebElement country : countries) 
				{
					
					String text = country.getAttribute("content-desc");
					
					System.out.println(text);
					
					  if (text.equalsIgnoreCase("India")) {
						  
				            country.click();
				            
				            hold(300);
				            
				            i = 15; // Exit outer loop too
				            
				            break;
				        }
		
				}
							
				horizontalscroll(561, 2706, 561, 420);
				
				hold(1000);
				
			}
			
			hold(3000);
			
			
		WebElement cizitencountry = xpath("//android.view.ViewGroup[@content-desc='Select Country']//following-sibling::android.widget.TextView");
		
		cizitencountry.click();
		
		hold(1000);
		
		List<WebElement> citizencountries = driver.findElements(By.xpath("//android.view.ViewGroup[@content-desc]"));
		
		for (int i = 0; i < 14; i++) 
		{
		
			for (WebElement countryz : citizencountries) {
				
				String attribute = countryz.getAttribute("content-desc");
				
				if (attribute.equalsIgnoreCase("australia")) 
				{
					
					hold(200);
					
					countryz.click();
					
				     hold(300);
					
					i= 15;
					
					break;
					
				}
				
				horizontalscroll(561, 2706, 561, 420);
				
				hold(1000);
				
			}			
			
		}
		
		
		WebElement homephone = xpath("(//android.widget.TextView[@text='Home Phone']//following-sibling::android.widget.EditText)[1]");
		
		homephone.click();
		
		hold(500);
		
		homephone.sendKeys("4578451245");
		
		hold(1000);
		
		WebElement officephone = xpath("(//android.widget.TextView[@text='Office Phone']//following-sibling::android.widget.EditText)[1]");
		
		hold(500);
		
		officephone.sendKeys("3698551554");
		
		hold(1000);
		
		xpath("//android.widget.TextView[@text='Continue']").click();
		 		
		hold(3000);
		
		
		
	}

}
