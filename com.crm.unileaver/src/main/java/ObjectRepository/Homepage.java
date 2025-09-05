package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.unileaver.GenericLibrary.seleniumUtility;

public class Homepage {
	   @FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
		private WebElement logoutimg;
		
		@FindBy(linkText = "Sign out")
		private WebElement signout;
		
		@FindBy(linkText = "Calendar")
		private WebElement Calendar_module;
		
		@FindBy(linkText = "Leads")
		private WebElement Leads_module;
		
		@FindBy(linkText ="Organizations")
		private WebElement Organizations_module;
		
		@FindBy(linkText = "Contacts")
		private WebElement contacts_module;
		
		@FindBy(linkText = "Opportunities")
		private WebElement Opportunities_module;
		
		@FindBy(linkText = "Products")
		private WebElement Products_module;
		
		@FindBy(linkText = "Documents")
		private WebElement Documents_module;
		
		@FindBy(linkText = "Email")
		private WebElement Email_module;
		
		@FindBy(linkText = "Trouble Tickets")
		private WebElement TroubleTickets_module;
		
		@FindBy(linkText = "Dashboard")
		private WebElement Dashboard_module;
		
		@FindBy(linkText = "More")
		private WebElement More_module;
		
		public void HomePage(WebDriver driver) {
			PageFactory.initElements(driver,this);
		}
		
		//Initialization
		
		public WebElement getCalendar_module() {
			return Calendar_module;
		}


		public WebElement getLeads_module() {
			return Leads_module;
		}


		public WebElement getOrganizations_module() {
			return Organizations_module;
		}


		public WebElement getContacts_module() {
			return contacts_module;
		}


		public WebElement getOpportunities_module() {
			return Opportunities_module;
		}


		public WebElement getProducts_module() {
			return Products_module;
		}


		public WebElement getDocuments_module() {
			return Documents_module;
		}


		public WebElement getEmail_module() {
			return Email_module;
		}


		public WebElement getTroubleTickets_module() {
			return TroubleTickets_module;
		}


		public WebElement getDashboard_module() {
			return Dashboard_module;
		}


		public WebElement getMore_module() {
			return More_module;
		}


		public Homepage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}


		public WebElement getLogoutimg() {
			return logoutimg;
		}


		public WebElement getSignout() {
			return signout;
		}
		
		
		//BusinessLogic
		public void logout(WebDriver driver)
		{
			seleniumUtility sutil= new seleniumUtility();
			Homepage hp = new Homepage(driver);
			WebElement element = hp.getLogoutimg();
			sutil.mouseHover(driver, element);
			hp.getSignout();
		}
		
		
	}

