package tests;

import java.io.IOException;
import java.util.List;

import org.testng.annotations.Test;

import bases.BaseTest;
import junit.framework.Assert;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;


public class LoginTest extends BaseTest{
   
	
	///////////////////////////////////////////////////////////LoginPage/////////////////////////////////////////////////////////////////
	@Test(groups="Login",priority=1)
	public void passErrorValidation() throws IOException
	{
		ConfigReader cf=new ConfigReader();
		String u=cf.getUsername();
		LoginPage lp=new LoginPage(driver);
		lp.getUserName(u);
		lp.getUserPass("sdfsjk");
		lp.clickButton();
		lp.getErrorMsg();
	}
	
	@Test(groups="Login",priority=2)
	public void userErrorValidation() throws IOException
	{
		ConfigReader cf=new ConfigReader();
		String p=cf.getPassword();
		LoginPage lp=new LoginPage(driver);
		lp.getUserName("jhgjh");
		lp.getUserPass(p);
		lp.clickButton();
		lp.getErrorMsg();
	}	
	
	@Test(groups="Login",priority=3)
	public void blankErrorValidation() throws IOException
	{
		ConfigReader cf=new ConfigReader();
		LoginPage lp=new LoginPage(driver);
		lp.clickButton();
		lp.getErrorMsg();
	}	
	
	
	@Test(groups="Login",priority=4,testName="loginvalidated")
	public void loginValidation() throws IOException
	{
		ConfigReader cf=new ConfigReader();
		String u=cf.getUsername();
		String p=cf.getPassword();
		LoginPage lp=new LoginPage(driver);
		lp.getUserName(u);
		lp.getUserPass(p);
		lp.clickButton();
	}
///////////////////////////////////////////////////////////InventoryPage/////////////////////////////////////////////////////////////////
	@Test(priority=5,dependsOnMethods="loginValidation")
	public void itemList() throws IOException
	{
		InventoryPage ip;
		ConfigReader cf=new ConfigReader();
		String u=cf.getUsername();
		String p=cf.getPassword();
		LoginPage lp=new LoginPage(driver);
		ip=lp.login(u, p);
		ip.getInventoryItem();
	}
	@Test(priority=6)
	public void checkEmptyCart() throws IOException {
	    InventoryPage ip;
	    ConfigReader cf = new ConfigReader();
	    String u = cf.getUsername();
	    String p = cf.getPassword();

	    LoginPage lp = new LoginPage(driver);
	    ip = lp.login(u, p);

	    ip.clearCart(); // explicitly clear
	    boolean emptycart = ip.verifyEmptyCart();

	    Assert.assertTrue(emptycart); // ✅ correct
	}
	
	
	@Test(priority=7)
	public void itemTitle() throws IOException
	{
		InventoryPage ip;
		ConfigReader cf=new ConfigReader();
		String u=cf.getUsername();
		String p=cf.getPassword();
		LoginPage lp=new LoginPage(driver);
		ip=lp.login(u, p);
		String title=ip.getTitleHeader();
		Assert.assertEquals(title,"Swag Labs");
	}
	
	@Test(priority=8)
	public void filterOptions() throws IOException
	{
		InventoryPage ip;
		ConfigReader cf=new ConfigReader();
		String u=cf.getUsername();
		String p=cf.getPassword();
		LoginPage lp=new LoginPage(driver);
		ip=lp.login(u, p);
		ip.clickFilterOption();

	}
	

	
	@Test(priority=9)
	public void checkItemAddedToCart() throws IOException
	{
		InventoryPage ip;
		ConfigReader cf=new ConfigReader();
		String u=cf.getUsername();
		String p=cf.getPassword();
		LoginPage lp=new LoginPage(driver);
		ip=lp.login(u, p);
		List<String> data=ip.getInventoryItem();
		ip.addInventoryItem(data);
	}
	
	
	
	
	
}
