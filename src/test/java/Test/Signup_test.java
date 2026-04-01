package Test;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import base_library.Baselibrary;
import pages.Signup_page;
public class Signup_test  extends Baselibrary
{
	
	Signup_page sp;
	@BeforeTest
	@Parameters("browser")
	public void launchurl(String browser)
	{
		getlaunchurl(browser);
		sp = new Signup_page();
	}
	@Test
	public void testsignupflow()
	{
	sp.signupdetails();
	}
	
	@AfterTest
	public void closebrowser()
	{
		driver.close();
	}
	
}
