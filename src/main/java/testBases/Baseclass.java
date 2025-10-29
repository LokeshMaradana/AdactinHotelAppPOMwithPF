package testBases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import com.aventstack.chaintest.plugins.ChainTestListener;

@Listeners(ChainTestListener.class)
public class Baseclass {

	protected WebDriver driver;
	public Properties prop;

	@BeforeMethod
	public void setup() throws IOException {
		FileInputStream inputstream = new FileInputStream(".\\src\\main\\resources\\config.properties");
		prop = new Properties();
		prop.load(inputstream);
		String brow = prop.getProperty("browser");

		switch (brow.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;

		default:
			System.out.println("Invalid browser entered");
			break;
		}

		// driver=new ChromeDriver();

		driver.get(prop.getProperty("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}

	@AfterMethod
	public void teardown(ITestResult listener) {
		if (!listener.isSuccess()) {
			TakesScreenshot ss = (TakesScreenshot) driver;
			ChainTestListener.embed(ss.getScreenshotAs(OutputType.FILE), "image/png");
		}
		driver.quit();
	}
}
