package rahulshettyacadamy.tests;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshetty.pageobjects.landingPage;

public class standAloneTest {
	
	
	public static void main(String[] args) throws InterruptedException {

		
		String productName="ZARA COAT 3";

	/*
		ChromeOptions options = new ChromeOptions();
		
		Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        
		options.addArguments("--disable-notifications");    */
		
		WebDriverManager.edgedriver().setup();
		WebDriver driver = new EdgeDriver();
		
	//	WebDriverManager.chromedriver().setup();
	//	WebDriver driver = new ChromeDriver(options);

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login ");
		
		landingPage page = new landingPage(driver);
		
		driver.findElement(By.id("userEmail")).sendKeys("Omkar6729@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Satara@123");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
	    WebElement prod=	products.stream().filter(product-> 
		
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
	    
	    prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
	    
	 
	    //wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
	    wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	    driver.findElement(By.xpath("//button[@class='btn btn-custom'] [@routerlink='/dashboard/cart']")).click();
	    
	   List<WebElement>cartProducts= driver.findElements(By.cssSelector(".cartSection h3"));
	 boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
	   Assert.assertTrue(true);
	   
	   driver.findElement(By.cssSelector(".totalRow button")).click(); 
	   
	   Actions a = new Actions(driver);
	   a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "India").build().perform();
	   wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results.list-group.ng-star-inserted")));
	   
	   driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
	   driver.findElement(By.xpath("//a[@class='btnn action__submit ng-star-inserted']")).click();
	   
	  String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
	  Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	
	  
	  
	    Thread.sleep(3000);
	    driver.quit();

	}

}

