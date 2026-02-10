package rahulshettyacadamy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.module.Input;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshetty.pageobjects.OrderPage;
import rahulshetty.pageobjects.cartPage;
import rahulshetty.pageobjects.checkoutPage;
import rahulshetty.pageobjects.confirmationPage;
import rahulshetty.pageobjects.landingPage;
import rahulshetty.pageobjects.productCatalouge;
import rahulshettyacadamy.TestComponents.BaseTest;


public class submitorderTest extends BaseTest{

	//String productName="ZARA COAT 3" ;
	
	
	
	
	@Test(dataProvider="getData",groups= {"purchase"})
	public void submitTestOrder(HashMap<String,String> input) throws IOException, InterruptedException
	{

		
		landingpage.loginApplication(input.get("email"),input.get("password"));
		productCatalouge productCatalogue = new productCatalouge(driver);
		
		List<WebElement> products = productCatalogue.getProductlist();
		Thread.sleep(1000);
		productCatalogue.addProductToCart(input.get("product"));
		
		cartPage cartPage = productCatalogue.goToCart();

		Boolean match = cartPage.verifyproductDisplay(input.get("product"));
		
		Assert.assertTrue(match);
		
		checkoutPage checkoutPage = cartPage.goTocheckout();
		checkoutPage.selectCountry("india");
		confirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getconfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		

	}

	
	@Test(dependsOnMethods= {"submitTestOrder"})
	public  void OrderHistoryTest() throws InterruptedException
	{
		productCatalouge productCatalogue = new productCatalouge(driver);
		landingpage.loginApplication("Omkar6729@gmail.com","Satara@123");
		OrderPage orderspage =productCatalogue.goToOrdersPage(); 
		//Assert.assertTrue(orderspage.verifyOrderDisplay(productName));
	}

	
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException {

	    String path = System.getProperty("user.dir")
	            + "//src//main//java//rahulshettyacadamy//data//purchaseOrder.json";

	    List<HashMap<String, String>> data = getJsonDataToMap(path);

	    return new Object[][] {
	            { data.get(0) },
	            { data.get(1) }
	    };
	}

	
	
	
	
	
	
	
	
	
	
	/*
	@DataProvider
	public Object[][] getData() throws IOException
	{
		
		
		List<HashMap<String , String>> data =getJsonDataToMap(System.getProperty("//SeleniumFrameworkDesign_1//src//main//java//rahulshettyacadamy//data//purchaseOrder.json"));
		return new Object[][] { {data.get(0)} , {data.get(1)} };
	}
	

 * System.getProperty("//SeleniumFrameworkDesign_1//src//main//java//rahulshettyacadamy//data//purchaseOrder.json"
	
	@DataProvider
	public Object[][] getData()
	{
		HashMap<String,String> map = new HashMap<String,String>();
		map.put("email", "Omkar6729@gmail.com");
		map.put("password", "Satara@123");
		map.put("product","ZARA COAT 3");
		
		
		HashMap<String,String> map1 = new HashMap<String,String>();
		map1.put("email", "Omkar1410@gmail.com");
		map1.put("password", "Test@1234");
		map1.put("product","iphone 13 pro");
		
		
		return new Object[][] { {map} , {map1} };
	}
	*/
	
	
	
	
}
