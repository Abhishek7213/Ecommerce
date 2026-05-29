package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	
   @FindBy(css="input#password")
   WebElement password;
   
   @FindBy(css="input#user-name")
   WebElement username;
   
   @FindBy(name="login-button")
   WebElement btnClick;
   
   @FindBy(xpath="//div[@class='form_group']/following::div[starts-with(@class,'error')]/h3")
   WebElement errorMsg;
   
   public LoginPage(WebDriver driver)
   {
	   this.driver=driver;
	   PageFactory.initElements(driver,this);
   }
   
   public void getUserName(String u)
   {
	   username.sendKeys(u);
   }
   public void getUserPass(String p) 
   {
	   password.sendKeys(p);
   }
   public void clickButton() 
   {
	   btnClick.click();
   }
   
   public void getErrorMsg()
   {
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	   WebElement error = wait.until(
	       ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'error-message-container')]//h3"))
	   );
	   System.out.println(error.getText());
   }
   public InventoryPage login(String u,String p)
   {
	   username.sendKeys(u);
	   password.sendKeys(p);
	   btnClick.click();
	   return new InventoryPage(driver);
   }

}
