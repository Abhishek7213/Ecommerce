package factory;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class DriverFactory {
	 public static WebDriver driver;
	 ConfigReader config;
	 
	 public WebDriver initDriver(String browser) throws IOException
	 {
		 config=new ConfigReader();
		 String browse=config.getBrowser();
		 if(browse.equalsIgnoreCase("chrome"))
		 {
			 WebDriverManager.chromedriver().setup();
			 driver=new ChromeDriver();
		 }
		 
		 return driver;
	 }

}
