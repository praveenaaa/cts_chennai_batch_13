package base;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.*;

import utils.ConfigReader;
import utils.ExtentManager;

public class BaseTest {

    public WebDriver driver;
    public ExtentReports extent;
    public ExtentTest test;

    @BeforeMethod
    public void setup() {

        extent = ExtentManager.getInstance();
        test = extent.createTest(this.getClass().getSimpleName());

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("url"));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
        extent.flush();
    }
}
