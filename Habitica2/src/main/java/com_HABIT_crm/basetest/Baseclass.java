package com_HABIT_crm.basetest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.HABIT.crm.generic.Database_utility.DataBaseutility;
import com.HABIT.crm.generic.Fileutility.ExcelUtility;
import com.HABIT.crm.generic.Fileutility.FileUtility;
import com.HABIT.crm.generic.webDriverutility.JavaUtility;
import com.HABIT.crm.generic.webDriverutility.UtilityClassObject;
import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Homepage;
import com.HABIT.crm.objectrepositoryUtility.Loginpage;
import com.HABIT.crm.popupHandlerUtility.PopupHandlerUtility;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import java.lang.reflect.Method;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	// Create Object
	public FileUtility flib = new FileUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib = new JavaUtility();
	public DataBaseutility dlib = new DataBaseutility();
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public WebDriverUtility web = new WebDriverUtility();
	public PopupHandlerUtility popup;

	@BeforeSuite(groups = { "smokeTest", "regressionTest" })
	public void configBeforesuit() throws Throwable {
		System.out.println("===Connect to DB , Report config===");
		// dlib.getConnection("https://habitica.com/login","subramanyashimoga123@gmail.com","VBALQP@10");
		// below one is from sample report
		// Spark report config
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("CRM Test Suit Results");
		spark.config().setReportName("CMR Report");
		spark.config().setTheme(Theme.DARK);

		// Add env information & create test
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Window-10");
		report.setSystemInfo("BROWSER", "CHROME-100");
	}

	@BeforeClass
	public void configBeforeclass() throws Throwable {

		System.out.println("===Launch the BROWSER===");

		String BROWSER = flib.getDataFromPropertyFile("browser");

		if (BROWSER.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();

		} else if (BROWSER.equals("firefox")) {
			WebDriverManager.firefoxdriver().setup();

			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			WebDriverManager.edgedriver().setup();

			driver = new EdgeDriver();
		} else {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}

		sdriver = driver;

		UtilityClassObject.setDriver(driver);
		web.Maximize(driver);
		web.waitForpagetoLoad(driver);

		popup = new PopupHandlerUtility(driver);
	}

	@BeforeMethod(groups = { "smokeTest", "regressionTest" })
	public void configBM(Method method) throws Throwable {

	    // Create ExtentTest for each test method
	    ExtentTest test = report.createTest(method.getName());
	    UtilityClassObject.setTest(test);

	    String URL = flib.getDataFromPropertyFile("url");
	    driver.get(URL);

	    String USERNAME = flib.getDataFromPropertyFile("username");
	    String PASSWORD = flib.getDataFromPropertyFile("password");

	    Loginpage lp = new Loginpage(driver);
	    lp.loginToapp(USERNAME, PASSWORD);
	    lp.getLoginBtn().submit();
	}

	

	public void acceptAlertIfPresent() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
			wait.until(ExpectedConditions.alertIsPresent());
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			// No alert present
		}
	}

	@AfterMethod(groups = { "smokeTest", "regressionTest" })
	public void logout() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		List<WebElement> userIcon = driver.findElements(By.xpath("//img[contains(@src,'user')]"));

		if (userIcon.size() > 0) {

			Actions act = new Actions(driver);
			act.moveToElement(userIcon.get(0)).perform();

			wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out"))).click();

			System.out.println("Logged out successfully");

		} else {
			System.out.println("User icon not present. Skipping logout.");
		}
	}

	@AfterClass
	public void configAC() {
		System.out.println("==Close the BROWSER==");
		driver.quit();
	}

	@AfterSuite
	public void configAS() throws Throwable {
		System.out.println("==close Db, Report backup==");
		dlib.closeDbconnection();
		report.flush();

	}

}
