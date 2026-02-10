package rahulshetty.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import abstractComponents.abstractComponents;

public class productCatalouge extends abstractComponents {
	
	WebDriver driver;
	
	// created constructor for the initialisation of  webdriver
	
	public productCatalouge(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	// List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	
	By productBy=By.cssSelector(".mb-3");
	By addTocart =By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	
	
	public List<WebElement> getProductlist() 
	{
		waitForElementToAppear(productBy);
		
		return products;
	}


	public WebElement getProductByName(String productName)
	{
		
        WebElement prod=products.stream().filter(product-> 
		
		//product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
        product.findElement(By.cssSelector("h5 b")).getText().equalsIgnoreCase(productName)).findFirst().orElse(null);
        return prod;
	}
	
	public void addProductToCart(String productName) throws InterruptedException
	{
		WebElement prod=getProductByName(productName);
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");

		 waitForElementToAppear(addTocart);
		prod.findElement(addTocart).click();
		waitForElementToAppear(toastMessage);
		//Thread.sleep(1000);
		waitForElementToDisappear(spinner);
		
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("window.scrollTo(0, 0)");
	
	}
	
	
	
}
