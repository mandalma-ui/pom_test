package pageObject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.WaitHelper;

public class AddcustomerPage {

	public WebDriver ldriver;
	public WaitHelper waithelper;
    public WebDriverWait wait;
    public AddcustomerPage(WebDriver rdriver)
    {
        ldriver = rdriver;
        PageFactory.initElements(ldriver, this);
        waithelper=new WaitHelper(ldriver);
        wait = new WebDriverWait(ldriver, Duration.ofSeconds(10)); 
    }
    By lnkcustomer_menu=By.xpath("(//p[contains(text(),'Customers')])[1]");
    By lnkcustomer_menu_item=By.xpath("(//a[@class='nav-link']//child::p[contains(text(),'Customers')])[2]");
    By btn_addnew=By.xpath("//a[@class='btn btn-primary']/*");
    By txtEmail=By.xpath("//input[@id='SearchEmail']");
    By txtfirstname=By.xpath("//input[@id='SearchFirstName']");
    By txtlastName=By.xpath("//input[@id='SearchLastName']");
    By isactiveDrp=By.xpath("//select[@id='SearchIsActive']");
    By isactiveDrpYes=By.xpath("//select[@id='SearchIsActive']//child::option[text()='Yes']");
    By isactiveDrpAll=By.xpath("//select[@id='SearchIsActive']//child::option[text()='All']");
    By isactiveDrpNo=By.xpath("//select[@id='SearchIsActive']//child::option[text()='No']");
    By txtCompany=By.xpath("//input[@id='SearchCompany']");
    By txtipAddress=By.xpath("//input[@id='SearchIpAddress']");
    By regFromdate=By.xpath("//input[@id='SearchRegistrationDateFrom']");
    By regTodate=By.xpath("//input[@id='SearchRegistrationDateTo']");
    By lastActiveTo=By.xpath("//input[@id='SearchLastActivityTo']");
    By lastactiveFrom=By.xpath("//input[@id='SearchLastActivityFrom']");
    By txtRoles =By.xpath("//input[@type='search']");
    By txtRolesAdmin =By.xpath("//li[text()='Administrators']");
    By txtRolesRegister =By.xpath("//li[text()='Registered']");
    By txtRolesGuest =By.xpath("//li[text()='Guests']");
    By txtRolesVendors =By.xpath("//li[text()='Vendors']");
    By buttonSearch =By.xpath("//button[@id='search-customers']/*");
    By txtMessage=By.xpath("//td[text()='No data available in table']");
    
    
    public String getTitle()
    {
    	return ldriver.getTitle();
    }
    
    public void clickOnCustomer()
    {
    	ldriver.findElement(lnkcustomer_menu).click();
    }
    public void clickOnCustomerMenuItem()
    {
    	ldriver.findElement(lnkcustomer_menu_item).click();
    }
    public void clickOnbtnAddNew()
    {
    	ldriver.findElement(btn_addnew).isEnabled();
    }
    public void setEmail(String email)
    {
    	ldriver.findElement(txtEmail).sendKeys(email);
    }
    public void setFirstName(String firstName)
    {
    	ldriver.findElement(txtfirstname).sendKeys(firstName);
    }
    public void setLastName(String lastName)
    {
    	ldriver.findElement(txtlastName).sendKeys(lastName);
    }
    public void setRegFrom(String fromRegdate)
    {
    	ldriver.findElement(regFromdate).clear();
    	ldriver.findElement(regFromdate).sendKeys(fromRegdate);
    }
    public void setRegTo(String toRegdate)
    {
    	ldriver.findElement(regTodate).clear();
    	ldriver.findElement(regTodate).sendKeys(toRegdate);
    }
    public void setActivityfrom(String activityFrom)
    {
    	ldriver.findElement(lastactiveFrom).clear();
    	ldriver.findElement(lastactiveFrom).sendKeys(activityFrom);
    }
    public void setActivityTo(String activityTo)
    {
    	ldriver.findElement(lastActiveTo).clear();
    	ldriver.findElement(lastActiveTo).sendKeys(activityTo);
    }
    
    public void setIpAddress(String ipAdress)
    {
    	ldriver.findElement(txtipAddress).sendKeys(ipAdress);
    }
    public void setCompanyname(String companyname)
    {
    	ldriver.findElement(txtCompany).sendKeys(companyname);
    }
    
    
    public void setCustomerRole(String role) throws InterruptedException
    {
    	List<WebElement> removeButtons = ldriver.findElements(By.xpath("//li[contains(@class, 'select2-selection__choice')]/span[@class='select2-selection__choice__remove']")); // adjust if needed
        for (WebElement btn : removeButtons) {
            btn.click();
            Thread.sleep(500); // slight delay to ensure it's removed before next
        }
        
        WebElement roleInput = ldriver.findElement(txtRoles);
        waithelper.WaitForElement(roleInput, Duration.ofSeconds(10));
        

        // Open the dropdown
        
        roleInput.click();
        Thread.sleep(500);
        roleInput.click();

        WebElement listItem;
        switch (role) {
            case "Administrators":
                wait.until(ExpectedConditions.visibilityOfElementLocated(txtRolesAdmin));
                listItem = ldriver.findElement(txtRolesAdmin);
                break;
            case "Registered":
                wait.until(ExpectedConditions.visibilityOfElementLocated(txtRolesRegister));
                listItem = ldriver.findElement(txtRolesRegister);
                break;
            case "Guests":
            	
                wait.until(ExpectedConditions.visibilityOfElementLocated(txtRolesGuest));
                listItem = ldriver.findElement(txtRolesGuest);
                break;
            case "Vendors":
            default:
                wait.until(ExpectedConditions.visibilityOfElementLocated(txtRolesVendors));
                listItem = ldriver.findElement(txtRolesVendors);
                break;
        }

        // Select new role
        JavascriptExecutor js = (JavascriptExecutor) ldriver;
        js.executeScript("arguments[0].click();", listItem);
        Thread.sleep(10000);
    	
    }
    public void setIsActiveStatus(String activestatus) throws InterruptedException
    {
    	wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("SearchIsActive"), "All"));
    	Select se =new Select(ldriver.findElement(isactiveDrp));
    	se.selectByVisibleText(activestatus);	
    }
    public void clickOnSearch()
    {
    	ldriver.findElement(buttonSearch).click();
    }
    public String validaText()
    {
    	String TextMessage=ldriver.findElement(txtMessage).getText();
		return TextMessage;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    		
}
