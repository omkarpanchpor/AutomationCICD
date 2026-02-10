package rahulshettyacadamy.tests;

import java.io.IOException;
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
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;
import org.testng.internal.protocols.Input;

import com.sun.net.httpserver.Authenticator.Retry;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshetty.pageobjects.cartPage;
import rahulshetty.pageobjects.checkoutPage;
import rahulshetty.pageobjects.confirmationPage;
import rahulshetty.pageobjects.landingPage;
import rahulshetty.pageobjects.productCatalouge;
import rahulshettyacadamy.TestComponents.BaseTest;


public class ErrorValidation extends BaseTest {
	
	

	@Test ()
		public void submitTestOrder() throws IOException, InterruptedException
		{
			
			String productName="ZARA COAT 3";	
			landingpage.loginApplication("Omkar6729@gmail.com","Satara@12");
			Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());

		}

	
}

