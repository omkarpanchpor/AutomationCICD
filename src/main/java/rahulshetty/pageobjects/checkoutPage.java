package rahulshetty.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.abstractComponents;

public class checkoutPage extends abstractComponents{

	WebDriver driver;
	
	
	public checkoutPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}

	@FindBy(xpath="//a[@class='btnn action__submit ng-star-inserted']")
	WebElement submit;
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement Country;
	
	@FindBy(css=".ta-item:nth-of-type(2)")
	WebElement selectCountry;
	
	By results = By.cssSelector(".ta-results.list-group.ng-star-inserted");
	
	
	
	public void selectCountry(String countryName)
	{
		
		
		   Actions a = new Actions(driver);
		   a.sendKeys(Country, countryName).build().perform();
		   waitForElementToAppear(By.cssSelector(".ta-results.list-group.ng-star-inserted"));
		   selectCountry.click();		   
	}
	
	public confirmationPage submitOrder()
	{
		submit.click();
		
		return new confirmationPage(driver);
		
	}
	
}
