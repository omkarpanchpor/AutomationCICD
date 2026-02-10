package rahulshettyacadamy.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;

import org.apache.commons.io.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {

	
	public List<HashMap<String,String>> getJsonDataToMap() throws IOException
	{
		// reading JSON to String
		
		/*
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("//SeleniumFrameworkDesign_1//src//main//java//rahulshettyacadamy//data//purchaseOrder.json")),
				 StandardCharsets.UTF_8);
	*/
		
		
		String path = System.getProperty("user.dir") + "//src//main//java//rahulshettyacadamy//data//purchaseOrder.json";

		String jsonContent = FileUtils.readFileToString(
		        new File(path),
		        StandardCharsets.UTF_8
		);

		
		
		
	// string to HashMap
		
		ObjectMapper mapper  = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String , String>>>(){ });
	
		return data;
	}
}
