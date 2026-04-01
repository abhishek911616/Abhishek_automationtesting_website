package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import base_library.Baselibrary;

public class Signup_page extends Baselibrary
{
	public Signup_page()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//*[@data-qa = 'signup-name']")
	private WebElement entername;
		
	@FindBy(xpath = "//*[@data-qa = 'signup-email']")
	private WebElement enteremail;
		
	@FindBy(xpath = "//*[text() = 'Signup']")
	private WebElement signup;
	
	@FindBy(xpath = "//*[@id = 'id_gender1']")
	private WebElement title;
	
	@FindBy(xpath = "//*[@id = 'password']")
	private WebElement password;
	
	@FindBy(xpath = "//*[@id = 'first_name']")
	private WebElement firstname;
	
	@FindBy(xpath = "//*[@id = 'last_name']")
	private WebElement lastname;
	
	@FindBy(xpath = "//*[@id = 'company']")
	private WebElement company;
	
	@FindBy(xpath = "//*[@id = 'address1']")
	private WebElement address;
	
	@FindBy(xpath = "//*[@id = 'address2']")
	private WebElement address2;
	
	@FindBy(xpath = "//*[@id = 'state']")
	private WebElement state;
	
	@FindBy(xpath = "//*[@id = 'city']")
	private WebElement city;
	
	@FindBy(xpath = "//*[@id = 'zipcode']")
	private WebElement zipcode;
	
	@FindBy(xpath = "//*[@id = 'mobile_number']")
	private WebElement mobilenumber;
	
	@FindBy(xpath = "//button[text() = 'Create Account']")
	private WebElement Createaccount;
	
	@FindBy(xpath = "//*[text() = 'Congratulations! Your new account has been successfully created!']")
	private WebElement Successmessage;
	
	@FindBy(xpath = "//*[@id = 'days']")
	private WebElement days;
	
	@FindBy(xpath = "//*[@id = 'months']")
	private WebElement months;
	
	@FindBy(xpath = "//*[@id = 'years']")
	private WebElement years;
	
	public void signupdetails()
	{
		String email = "testuser" + System.currentTimeMillis() + "@gmail.com";
		//Enter fullname
		entername.sendKeys("testuser");
		//Enter email id to register
		enteremail.sendKeys(email);
		// Click on signup to create an account
		signup.click();
		//click on title (Mr & Mrs)
		title.click();
		//Enter password
		password.sendKeys(random());
		
		//Select date from dropdown to fill date for date of birth
		WebElement dayDropdown = driver.findElement(By.id("days"));
        Select day = new Select(dayDropdown);
        day.selectByVisibleText("27");
        
      //Select month from dropdown to fill month for date of birth
        WebElement MonthDropdown = driver.findElement(By.id("months"));
        Select month = new Select(MonthDropdown);
        month.selectByVisibleText("December");
        
      //Select year from dropdown to fill year for date of birth
        WebElement YearDropdown = driver.findElement(By.id("years"));
        Select year = new Select(YearDropdown);
        year.selectByVisibleText("1994");
        
        // Enter first name
        firstname.sendKeys(random());
        
        // Enter last name
		lastname.sendKeys(random());
		
		//Enter company name
		company.sendKeys(random());
		
		//Enter permanent address
		address.sendKeys(random());
		
		// Enter corrospondance address
		address2.sendKeys(random());
		
		// Select country from dropdown to fill country
		WebElement CountryDropdown = driver.findElement(By.id("country"));
        Select country = new Select(CountryDropdown);
        country.selectByVisibleText("India");
        
        // Enter state 
        state.sendKeys(random());
        
        // Enter city
		city.sendKeys(random());
		
		 // Enter Zipcode          
		zipcode.sendKeys(random());
		
		// Enter Mobile number
		mobilenumber.sendKeys("9876543210");
		
		Createaccount.click();
		//WebElement message = Successmessage;
		
		//Get actual text
		String actualtext = Successmessage.getText();
		
		//Expected text
		String expectedtext = getdata("expected");
		
		Assert.assertEquals(actualtext, expectedtext, "Account creation message mismatch!");
		
	}
	
}
