package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {
    
    WebDriver driver;
    public List<String> itemTitle1;
    
    @FindBy(css = "div.inventory_item")
    List<WebElement> itemList;
    
    @FindBy(className="app_logo")
    WebElement headerTitle;
    
    @FindBy(className="product_sort_container")
    WebElement filterOption;
    
    @FindBy(css="a.shopping_cart_link span")
    WebElement emptycart;
    
    @FindBy(css = "a.shopping_cart_link")
    WebElement cartIcon;

    
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public String getTitleHeader()
    {
    	return headerTitle.getText().trim();
    }

    public void clearCart() {
        cartIcon.click();
        List<WebElement> removeBtns = driver.findElements(By.xpath("//button[text()='Remove']"));
        for (WebElement btn : removeBtns) {
            btn.click();
        }
    }

    public boolean verifyEmptyCart() {
        cartIcon.click();
        return driver.findElements(By.className("cart_item")).isEmpty();
    }
    
    
    public void clickFilterOption()
    {
    	filterOption.click();
    	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.className("product_sort_container"))));
    	Select listfilter=new Select(driver.findElement(By.className("product_sort_container")));
    	List<WebElement> filterOption=listfilter.getOptions();
    	for(WebElement e : filterOption)
    	{
    		System.out.println(e.getText());
    	}
    }

    public List<String> getInventoryItem() {
    	 List<String> itemTitle=new ArrayList<>();
        for (WebElement e : itemList) {
            
            String img = e.findElement(By.cssSelector("a[id$='img_link'] img"))
                          .getAttribute("src");
            
            String title = e.findElement(By.cssSelector("a[id$='title_link'] div"))
                            .getText();
            itemTitle.add(title);
            
            String price = e.findElement(By.cssSelector("div.inventory_item_price"))
                            .getText();
            
            System.out.println("Image Link: " + img);
            System.out.println("Title: " + title);
            System.out.println("Price: " + price);
            System.out.println("-------------------------");
        }
        
        System.out.println("=================================");
        return itemTitle;
    }
    
    public void addInventoryItem(List<String> itemTitle2)
    {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	List<String> additem=new ArrayList<>();
    	additem.add(itemTitle2.get(1));
    	additem.add(itemTitle2.get(3));
        for (WebElement e : itemList) {
        	WebElement itemt=wait.until(ExpectedConditions.visibilityOf(e.findElement(By.cssSelector("a[id$='title_link'] div"))));
        	String title = itemt.getText();
        	
        	for(String s:additem)
        	{
        		if(title.contains(s))
        		{
        			e.findElement(By.cssSelector("div.inventory_item_price+button")).click();
        		}
        	}

        }
    }
}