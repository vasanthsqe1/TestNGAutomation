package base;

import org.testng.annotations.*;
import Utils.DriverFactory;

//*********(Annotations Usage)***********

public class BaseTest {

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite - Setup Reports");
    }

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
                
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After Suite - Cleanup");
        System.out.println("Test");
    }
}