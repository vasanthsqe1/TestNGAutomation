package Tests;

import base.BaseTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class SearchTest extends BaseTest {

    private CharSequence User ="test";
    
   
      
      
	//@Test(groups = {"Regression"})
    public void searchProduct() {
        System.out.println("Search Product Test");
    }
    /*
    @Test
    
    void linktxt() throws InterruptedException {
    	
   	WebDriver driver = new ChromeDriver();
    	driver.get("https://www.flipkart.com/");
    	driver.manage().window().maximize();
    	Thread.sleep(5000);
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    	WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
    		        By.xpath("//form//input[@type='text']")
    		    )
    		);

    		Actions actions = new Actions(driver);
    		actions.moveToElement(input)
    		
    		.clickAndHold()
    		       
    		       .sendKeys("iphone")
    		       .build()
    		       .perform();
    		System.out.println("entered the text");
    
    	driver.quit();
    }
    */
    
    @Test
    void waitstat() throws InterruptedException {
    	WebDriver driver = new ChromeDriver();
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
    	driver.get("https://www.flipkart.com/");
    	driver.manage().window().maximize();
    		WebElement userTxtbox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label")));
    		System.out.println(userTxtbox.isEnabled());
    		
    		boolean logo = driver.findElement(By.xpath("//label")).isEnabled();
    		if (logo ==true) {
    			
    			System.out.println("textbox is enabled");
    		}else {
    			
    			System.out.println("textbox is not enabled");
    		}
    		
    		//Actions actions = new Actions(driver);
    		//actions.click(userTxtbox).doubleClick();
    		Thread.sleep(15);
    		
    	String s=	userTxtbox.getText();
    	
    	System.out.println("****:getText is :"+ s);
    	
    	((JavascriptExecutor)driver).executeScript("arguments[0].click();",userTxtbox);
    	Actions actions = new Actions(driver);
		actions.sendKeys(User).build().perform();
    	
    	
    		Thread.sleep(50);
    		
    		/*WebElement userclose = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("b3wTlE"))); 	
    	
    		userclose.click();*/
    }

    
    
  /*  @Test
    void frgtPwd() {
    	
    	WebDriver driver = new ChromeDriver();
    	driver.get("https://www.facebook.com/");
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    	WebElement frgtpwdLnk = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Forgotten password?']")));
    	    	frgtpwdLnk.click();
    	
    }
    
    
    
    
    @Test
    void facebook() {
    	
    	WebDriver driver = new ChromeDriver();
    	driver.get("https://www.facebook.com/");
    	driver.manage().window().maximize();
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
    	WebElement  s = driver.findElement(By.xpath("//span[text()='Create new account']"));
    	s.click();
    	WebElement month= driver.findElement(By.xpath("//span[contains(text(),'Month')]/ancestor::div[1]"));
    	
    	month.click();
    	driver.quit();
    }
      	
    	
    @Test(groups= {"Intg"})
    	void selectMonthvalue () {
    		
    	
    		WebDriver driver = new ChromeDriver();
        	driver.get("https://www.facebook.com/");
        	driver.manage().window().maximize();
        	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
        	WebElement  s = driver.findElement(By.xpath("//span[text()='Create new account']"));
        	s.click();
        	WebElement dropdown = driver.findElement(By.cssSelector("div[role='combobox'][aria-label='Select month']"));
    	    
    	    dropdown.click();
    	    
    	   String S= dropdown.getCssValue("font-color");
    	   System.out.println("color"+ S);
    	   Dimension m = dropdown.getSize();
    	   int h= m.getHeight();
    	   int w =m.getWidth();
    	   System.out.println("Height" +h+"||"+"width" +w);
    	   
    	 
    	    
    	    //WebElement selectVal = driver.findElement(By.cssSelector("div[role='option']"));
    	    List<WebElement> options =
    	    	    driver.findElements(By.xpath("div[role='option']"));
    	    for (WebElement opt:options) {
    	    	
    	    	if( opt.getText().equals("January")){
    	    		 opt.click();
    	    	}
    	    	
    	    	
    	    }
    	    
    	   
    	    
    	    
    }
    
@Test
    void countLinks() throws IOException {
    	
    	WebDriver driver = new ChromeDriver();
    	driver.get("https://www.flipkart.com/");
    	driver.manage().window().maximize();
    	
    	String mainWindow = driver.getWindowHandle();
    	Set<String> allwindows = driver.getWindowHandles();
    	
    	for (String window: allwindows) {
    		if(!mainWindow.equalsIgnoreCase(window)) {
    			driver.switchTo().window(window);
    			System.out.println("Switched to new window");
    			driver.close();
    			
    		}
    	}
    	driver.switchTo().window(mainWindow);
    	
    	//print count of the link 
    	File srcfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        Files.copy(srcfile,new File("C:\\Users\\vasan\\Desktop\\New folder\\flipkart.png"));
 

    	List <WebElement> links = driver.findElements(By.tagName("a"));
    	System.out.println("Size is:" + links.size());
    	
    	//print all the links
    	
    	for (WebElement PrintLnk :links) {
    		System.out.println(PrintLnk.getAttribute("href"));
    	}
    }
    
    */
    
    
    
    
    
    
    
    
    
}