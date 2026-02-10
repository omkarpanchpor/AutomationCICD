package rahulshettyacadamy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshetty.pageobjects.landingPage;

public class BaseTest {

	public WebDriver driver;
	public landingPage landingpage;
	
	public WebDriver initializeDriver() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("E:\\Tutorial\\Software Testing Tutorial\\Automation testing course\\SeleniumFrameworkDesign_1\\src\\main\\java\\rahulshettyacadamy\\resourses\\GlobalData.properties");
		prop.load(fis);
		String browserName = prop.getProperty("browser");

		if (browserName.equalsIgnoreCase("edge")) 
		{
			WebDriverManager.edgedriver().setup();
			 driver = new EdgeDriver();
			
			
		//	driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		
		}

		
		else if (browserName.equalsIgnoreCase("chrome")) 
		{
			System.setProperty("webDriver.chrome.driver","chrome.exe" );
		    driver = new ChromeDriver();
		
		}

		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		return driver;

	}
	
	
	
	public String getScreenshot(String testcaseName,WebDriver driver) throws IOException
	{
		
		TakesScreenshot ts =(TakesScreenshot) driver;
		File source =ts.getScreenshotAs(OutputType.FILE);
		File file = new File ( System.getProperty("user.dir") + "//reports//" + testcaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testcaseName + ".png";
	}
	
	
	
	@BeforeMethod
	 public landingPage launchApplication() throws IOException {
		 
		 driver = initializeDriver(); landingpage = new landingPage(driver);
		  landingpage.goTo(); 
		  
		  return landingpage;
	 }
	
	
	
	
	public List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException
	{
		// reading JSON to String
		
		
		String jsonContent = FileUtils.readFileToString(new File(filePath) ,
				 StandardCharsets.UTF_8);
	
	// string to HashMap
		
		ObjectMapper mapper  = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String , String>>>(){ });
	
		return data;
		
	}

	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	
	}

