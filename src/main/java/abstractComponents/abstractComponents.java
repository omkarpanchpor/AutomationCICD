package abstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshetty.pageobjects.OrderPage;
import rahulshetty.pageobjects.cartPage;

public class abstractComponents {
	
	public WebDriver driver;
	
	@FindBy(css="[routerlink*='cart']")
	//@FindBy(xpath="/html/body/app-root/app-dashboard/app-sidebar/nav/ul/li[4]/button")
	WebElement cartHeader;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement orderHeader;
	
	
	public abstractComponents(WebDriver driver) {
		
		this.driver= driver;
	}

	public void waitForElementToAppear(By findBy) {
	 
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
	  wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	  //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
	}
	
	public void waitForWebElementToAppear( WebElement findBy) {
		 
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
		  wait.until(ExpectedConditions.visibilityOf(findBy));
		  //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		}
	
	public cartPage goToCart() throws InterruptedException 
	{
		Thread.sleep(1000);
		cartHeader.click();
		cartPage cartpage = new cartPage(driver);
		return cartpage;
	}
	
	public OrderPage goToOrdersPage() throws InterruptedException 
	{
		Thread.sleep(1000);
		orderHeader.click();
		OrderPage orderpage = new OrderPage(driver);
		return orderpage;
	}
	
	public void waitForElementToDisappear(WebElement ele) throws InterruptedException
	{
		
		Thread.sleep(1000);
		
		
	}
}
