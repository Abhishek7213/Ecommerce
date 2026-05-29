package bases;

import java.io.IOException;
import java.time.Duration;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import factory.DriverFactory;
import utils.ConfigReader;

public class BaseTest {
	public WebDriver driver;
	DriverFactory df;
	ConfigReader config;
	
	@BeforeMethod
	public void setUp() throws IOException
	{
		df=new DriverFactory();
		config=new ConfigReader();
		String bro=config.getBrowser();
	    String url=config.geURL();
		driver=df.initDriver(bro);
		int time=config.getTimeout();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
		
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	

}
