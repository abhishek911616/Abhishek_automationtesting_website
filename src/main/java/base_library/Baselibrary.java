package base_library;

import java.util.Random;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import utility.Property_utility;

public class Baselibrary extends Property_utility 
{

    public static WebDriver driver;

    public void getlaunchurl(String browser) 
    {

        if (browser.equalsIgnoreCase("chrome")) 
        {
            driver = new ChromeDriver();
        } 
        else if (browser.equalsIgnoreCase("firefox")) 
        {
            driver = new FirefoxDriver();
        } 
        else if (browser.equalsIgnoreCase("edge")) 
        {
            driver = new EdgeDriver();
        } 
        else
        {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        driver.get(getdata("url"));
        driver.manage().window().maximize();
    }

    public String random() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder pass = new StringBuilder();
        Random ran = new Random();

        for (int i = 0; i <= 8; i++) 
        {
            pass.append(chars.charAt(ran.nextInt(chars.length())));
        }

        return pass.toString();
    }
}