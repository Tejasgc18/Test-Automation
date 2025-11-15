package generic_utility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import object_repository.Homepage;
import object_repository.Loginpage;

public class BaseClass {
	public static WebDriver driver;
	public Java_Utility jutil = new Java_Utility();
	public File_Utility futil = new File_Utility();
	public WebDriver_Utility wutil = new WebDriver_Utility();
	public static ExtentReports ereport;
	public static ExtentTest test;

	@BeforeSuite
	public void reportConfig() {
		ExtentSparkReporter spark = new ExtentSparkReporter(
				"./HTML_Reports/ExtentReport_" + jutil.getSystemDate() + ".html");
		ereport = new ExtentReports();
		ereport.attachReporter(spark);
	}

	@BeforeClass
	public void openBrowser() throws IOException {
		driver = new ChromeDriver();
		wutil.maximize(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get(futil.getDataFromProperty("url"));

	}

	@BeforeMethod
	public void login() throws IOException {
		Loginpage lp=new Loginpage(driver);
		lp.getUsernametextfield().sendKeys(futil.getDataFromProperty("username"));
		lp.getPasswardtextfield().sendKeys(futil.getDataFromProperty("passward"));
		lp.getLoginbutton().click();
	}

	@AfterMethod
	public void logout() {
		Homepage hp=new Homepage(driver);
		wutil.mouseHover(driver, hp.getProfileicon());
		hp.getSignout().click();

	}

	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}

	@AfterSuite
	public void reportBackUp() {
		ereport.flush();
	}
}
