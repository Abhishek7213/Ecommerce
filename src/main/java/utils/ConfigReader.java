package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	public Properties prop;
	
	public ConfigReader() throws IOException
	{
		prop=new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"/src/test/resource/config.properties");
		prop.load(fis);		
	}
	public String getProperty(String key)
	{
		return prop.getProperty(key);
	}
	
	public String getUsername()
	{
		return prop.getProperty("username");
	}
	public String getPassword()
	{
		return prop.getProperty("password");
	}
	public String geURL()
	{
		return prop.getProperty("url");
	}
	public int getTimeout()
	{
		return Integer.parseInt(prop.getProperty("timeouts"));
	}
	public String getBrowser()
	{
		return prop.getProperty("browser");
	}

}
