package StepDefinition;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import pageObject.AddcustomerPage;
import pageObject.LoginPage;

public class LoginFeatureStepDef extends BaseClass
{
	@Before
	public void setUp() throws IOException
	{
		configProp=new Properties();
		FileInputStream configPropFile=new FileInputStream("Config.properties");
		configProp.load(configPropFile);
		
		logger=Logger.getLogger("Common Learning Project");
		PropertyConfigurator.configure("log4j.properties");
		System.setProperty("webdriver.chrome.driver",configProp.getProperty("chromepath"));
		//System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"//Drivers/chromedriver.exe");
		String br=configProp.getProperty("browser");
		if(br.equals("chrome"))
		{
		ChromeOptions options = new ChromeOptions();
	    options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
	    options.setExperimentalOption("useAutomationExtension", false);
	    options.addArguments("--disable-blink-features=AutomationControlled");

	    // NOW pass the options
	    driver = new ChromeDriver(options);
		}
		else if(br.equals("ie"))
		{
			System.out.println("Launch IE browser");
		}
		else if(br.equals("Geko"))
		{
			System.out.println("Launch Geko Driver");
		}
		logger.info("Launching Browser");
	}
		
	@Given("User launches Chrome Driver")
	
	public void user_launches_chrome_driver() {
	    lp = new LoginPage(driver);
		
	}
	    
	
	@When("User opens URL {string}")
	public void user_opens_url(String url) {
		 logger.info("Openeing URL");
	    driver.get(url);
	}
	@When("User enters email as {string} and password {string}")
	public void user_enters_email_as_and_password(String email, String password) {
		logger.info("Giving Login creditians");
		lp.setUserName(email);
		lp.setPassword(password);
	    
	}
	@When("User clicks on Login")
	public void user_clicks_on_login() throws InterruptedException {
		lp.clickLogin();
		Thread.sleep(20000);
		logger.info("Login sucessfull");
	    
	}
	@Then("Page Title should be {string}")
	public void page_title_should_be(String title) {
		
		if(driver.getPageSource().contains("Login was unsuccessful"))
		{
			driver.close();
			Assert.assertTrue(false);
		}
		else
	{
			Assert.assertEquals(title, driver.getTitle());
		}
	    
	}

	/*
	 * @When("User clicks on Log out link") public void
	 * user_clicks_on_log_out_link() throws InterruptedException {
	 * Thread.sleep(10000); lp.clickLogout(); Thread.sleep(10000);
	 * 
	 * }
	 */	@Then("User can view Dashboard")
	public void user_can_view_dashboard() {
	   cus=new AddcustomerPage(driver);
	   Assert.assertEquals("Dashboard / nopCommerce administration", cus.getTitle());
	   logger.info("Dashboard visible");
	   
	}
	@When("User click on customer Menu")
	public void user_click_on_customer_menu() throws InterruptedException {
		Thread.sleep(3000);
	    cus.clickOnCustomer();
	    logger.info("Customer menu clicked");
	}
	@When("click on customer Menu Item")
	public void click_on_customer_menu_item() throws InterruptedException {
		Thread.sleep(3000);
		cus.clickOnCustomerMenuItem();
		logger.info("Menu item clicked");
	}
	@When("click on Add new button")
	public void click_on_add_new_button() throws InterruptedException {
		Thread.sleep(3000);
		cus.clickOnbtnAddNew();
	}
	@Then("User can view add new customer page")
	public void user_can_view_add_new_customer_page() throws InterruptedException {
	    Assert.assertEquals("Customers / nopCommerce administration", cus.getTitle());
	    Thread.sleep(3000);
	}
	@When("user Enter customer info")
	public void user_enter_customer_info() throws InterruptedException {
		String email=randomestring()+"@gmail.com";
		cus.setEmail(email);
		Thread.sleep(1000);
		cus.setFirstName("Manoj");
		Thread.sleep(1000);
		cus.setLastName("Mandal");
		Thread.sleep(1000);
		cus.setRegFrom("05/12/2021");
		Thread.sleep(1000);
		cus.setRegTo("07/23/2024");
		Thread.sleep(1000);
		cus.setActivityfrom("07/12/2021");
		Thread.sleep(1000);
		cus.setActivityTo("08/12/2024");
		Thread.sleep(1000);
		cus.setIpAddress("12.23.3034");
		Thread.sleep(1000);
		cus.setCompanyname("jhdgfh");
		Thread.sleep(1000);
		cus.setCustomerRole("Guests");
		Thread.sleep(1000);
		cus.setIsActiveStatus("All");
		logger.info("Entered customer info correctly");
		
	}
	@When("click on Search button")
	public void click_on_search_button() throws InterruptedException {
		Thread.sleep(1000);
		cus.clickOnSearch();
	    
	}
	@Then("User can view text message {string}")
	public void user_can_view_text_message(String string) throws InterruptedException {
		Thread.sleep(3000);
		Assert.assertEquals("No data available in table", cus.validaText());
		Thread.sleep(3000);
	    
	}
	@Then("User closes the browser")
	public void user_closes_the_browser() {
		driver.quit();
		logger.info("closed browser");
	    
	}



}
