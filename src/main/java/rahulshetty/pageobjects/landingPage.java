package rahulshetty.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import abstractComponents.abstractComponents;

public class landingPage extends abstractComponents{
	
      WebDriver driver;
      WebDriverWait wait;
	
	public landingPage(WebDriver driver)
	{
		super(driver);
		//initialization
		this.driver=driver;
		PageFactory.initElements(driver, this);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	}
		
	
	// page factory
	
	@FindBy(id="userEmail")
	
	WebElement userEmail;
	
	//driver.findElement(By.id("userPassword")).sendKeys("Satara@123");
	
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	//driver.findElement(By.xpath("//input[@type='submit']")).click();
	
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement submit;
	
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	//@FindBy(css="#toast-container")
	//	.ng-tns-c4-10.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error
	

	
	
	public  productCatalouge loginApplication(String email,String password)
	{
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		submit.click();
		
		productCatalouge productCatalouge = new productCatalouge(driver);
		return productCatalouge;
	}

	
	public String getErrorMessage() throws InterruptedException
	{
		//Thread.sleep(2000);
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	

	public void goTo() {
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}



	/* public void goTo() 
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login ");
		
	}
	*/
}
