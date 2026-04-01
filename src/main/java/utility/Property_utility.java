package utility;

import java.io.FileInputStream;
import java.util.Properties;

public class Property_utility
{
	
	public String getdata(String key)
    {
    String value = "";
    	try 
    	{
    		//String configpath = System.getProperty("user.dir");
        
    		//System.setProperty(configpath, "C:\\Users\\AbhishekSharma\\eclipse-workspace\\Automation_Script_Project\\testdata\\config.properties");
    		String configpath = System.getProperty("user.dir") 
                    + "\\testdata\\config.properties";
    		FileInputStream fis = new FileInputStream(configpath);
    		
    		Properties prop = new Properties();
    		prop.load(fis);
    		value = prop.getProperty(key);
    	
    	}
    	catch(Exception e)
    	{
    		System.out.println("Issue in getdata" +e);
    	}
    	return value;
    	
    	}

}
