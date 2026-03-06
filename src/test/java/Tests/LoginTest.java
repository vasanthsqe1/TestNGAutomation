package Tests;

import base.BaseTest;

import java.util.Scanner;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.Test;
import Utils.DataProviderUtil;

//Test Class – Grouping + DataProvider


public class LoginTest extends BaseTest {

  /*  @Test(groups = {"Smoke", "Regression"},
          dataProvider = "loginData",
          dataProviderClass = DataProviderUtil.class)
    public void loginTest(String username, String password) {
        System.out.println("Login with: " + username + " | " + password);
    }
    
    /* @Test
   public void launchChromeBrowser() {
    	
    	
    	WebDriver driver =new ChromeDriver();
    	driver.get("https://www.flipkart.com/");
    	driver.manage().window().maximize();
    	driver.quit();
    	
    }
    
   //This below method is an example for Run Time Polymorphism********* 
    @Test
    public void scannerInput() throws InterruptedException {
    	
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter your browser input!");
    	String browser = sc.nextLine();
    	
    	WebDriver driver = null;
    	if(browser.equalsIgnoreCase("Chrome")) {
    		driver =new ChromeDriver();
    		
    	driver.get("https://www.flipkart.com/");
    		Thread.sleep(5000);
    	}
    	else 
    		if (browser.equalsIgnoreCase("Firefox")) {
        		
    			driver =new FirefoxDriver();
    			Thread.sleep(5000);
    			driver.get("https://www.flipkart.com/");
        	}
    		else
    			System.out.println("No matching browser");
    	    Thread.sleep(5000);
    			driver.quit();
    }
 /*   
   @Test
    public void launchFFBrowser() {
    	
    	
    	WebDriver driver =new FirefoxDriver();
    	driver.get("https://www.flipkart.com/");
    	driver.manage().window().maximize();
    	driver.quit();
    }
   
   
    /*
    @Test
    public void launchIEBrowser() {
    	
    	
    	WebDriver driver =new InternetExplorerDriver();
    	driver.get("https://www.flipkart.com/")
    	driver.manage().window().maximize();
    	driver.quit();
    }
    
    
    @Test
    void getDetails() throws InterruptedException {
    	
    	WebDriver driver = new ChromeDriver();
    	driver.get("https://www.flipkart.com/");
    	driver.manage().window().maximize();
    	driver.manage().deleteAllCookies();
    	
    	Dimension d = new Dimension(1260,1200);
   driver.manage().window().setSize(d);
    	System.out.println("size of the window is : "+" " + d);
    	
    	driver.manage().window().fullscreen();
    	driver.navigate().refresh();
    	
    	
    	String Position= driver.manage().window().getPosition().toString();
    	System.out.println("Position of the window is : "+" " + Position);
    	Thread.sleep(5000);
        String title= 	driver.getTitle();
    	System.out.println("Title of the page is : "+" " + title);
    	String currUrl = driver.getCurrentUrl();
    	System.out.println("Page Url is : "+" " + currUrl);
    	//String pagesource = driver.getPageSource();
    	//System.out.println("Title of the page is"+ pagesource);
    	
    	driver.quit();
    
    	*/
    }
    
    
