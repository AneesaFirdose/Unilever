package ObjectRepository;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.unileaver.GenericLibrary.FileUtils;
import com.crm.unileaver.GenericLibrary.seleniumUtility;

public class OrganizationPage {
  @FindBy(xpath = "//img[@title='Create Organization...']")
  private WebElement PlusIcon;
  
  @FindBy(name = "accountname")
	private WebElement OrgName;
	
	@FindBy(name = "website")
	private WebElement WebsiteName;
	
	@FindBy(id = "employees")
	private WebElement EmpDetails;
	
	@FindBy(name ="industry")
	private WebElement IndustryDropdown;
	
	@FindBy(name ="accounttype")
	private WebElement AccountTypeDetails;
	
	@FindBy(xpath = "//input[@title='U']")
	private WebElement user;
	
	@FindBy(xpath = "//input[@title='T']")
	private WebElement group;
	
	@FindBy(id = "account_no")
	private WebElement OrgAccountNum;
	
	@FindBy(id = "phone")
	private WebElement PhoneNumber;
	
	@FindBy(id = "email1")
	private WebElement EmailField;
	
	@FindBy(id = "ownership")
	private WebElement OwnershipDetails;
	
	@FindBy(name = "rating")
	private WebElement RatingDropDown;

	
	@FindBy(id = "siccode")
	private WebElement SicCode;
	
	@FindBy(name = "annual_revenue")
	private WebElement AnnualRevenue;
	
	@FindBy(name = "notify_owner")
	private WebElement NotifyOwnerCheckbox;
	
	//Address Information
	
		//Billing Address
		
		@FindBy(name = "bill_street")
		private WebElement BillingAddress;
		
		@FindBy(id = "bill_pobox")
		private WebElement BillingPoBox;
		
		@FindBy(id = "bill_city")
		private WebElement BillCity;
		
		@FindBy(id = "bill_state")
		private WebElement BillState;
		
		@FindBy(id = "bill_code")
		private WebElement BillPostlCode;
		
		@FindBy(id = "bill_country")
		private WebElement BillCountry;
		
		//Shipping Address
		
		@FindBy(name = "ship_street")
		private WebElement ShippingAddress;
		
		@FindBy(id = "ship_pobox")
		private WebElement ShippingPoBox;
		
		@FindBy(name = "ship_city")
		private WebElement ShippingCity;
		
		@FindBy(name = "ship_state")
		private WebElement ShippingState;
		
		@FindBy(name = "ship_code")
		private WebElement ShippingCode;
		
		@FindBy(name = "ship_country")
		private WebElement ShippingCountry;
		
		
		//Description Information
		
		@FindBy(name = "description")
		private WebElement DescriptionArea;
		
		//Save and Cancel Button
		
		@FindBy(xpath ="(//input[@title='Save [Alt+S]'])[2]")
		private WebElement SaveButton;
		
		@FindBy(xpath = "(//input[@title='Cancel [Alt+X]'])[2]")
		private WebElement CancelButton;
		
		
		
		public OrganizationPage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);

		
		}
		//Initialization
		public WebElement getSaveButton() {
			return SaveButton;
		}
         public WebElement getCancelButton() {
			return CancelButton;
		}
		public WebElement getPlusIcon() {
			return PlusIcon;
		}
		public WebElement getOrgname() {
			return OrgName;
		}
		public WebElement getWebsiteName() {
			return WebsiteName;
		}
		public WebElement getEmpDetails() {
			return EmpDetails;
		}
		public WebElement getIndustryDropdown() {
			return IndustryDropdown;
		}
		public WebElement getAccountTypeDetails() {
			return AccountTypeDetails;
		}
		

		public WebElement getUser() {
			return user;
		}


		public WebElement getGroup() {
			return group;
		}


		public WebElement getOrgAccountNum() {
			return OrgAccountNum;
		}


		public WebElement getPhoneNumber() {
			return PhoneNumber;
		}


		public WebElement getEmailField() {
			return EmailField;
		}


		public WebElement getOwnershipDetails() {
			return OwnershipDetails;
		}


		public WebElement getRatingDropDown() {
			return RatingDropDown;
		}


		public WebElement getSicCode() {
			return SicCode;
		}


		public WebElement getAnnualRevenue() {
			return AnnualRevenue;
		}


		public WebElement getNotifyOwnerCheckbox() {
			return NotifyOwnerCheckbox;
		}


		public WebElement getBillingAddress() {
			return BillingAddress;
		}


		public WebElement getBillingPoBox() {
			return BillingPoBox;
		}


		public WebElement getBillCity() {
			return BillCity;
		}


		public WebElement getBillState() {
			return BillState;
		}


		public WebElement getBillPostlCode() {
			return BillPostlCode;
		}


		public WebElement getBillCountry() {
			return BillCountry;
		}


		public WebElement getShippingAddress() {
			return ShippingAddress;
		}


		public WebElement getShippingPoBox() {
			return ShippingPoBox;
		}


		public WebElement getShippingCity() {
			return ShippingCity;
		}


		public WebElement getShippingState() {
			return ShippingState;
		}


		public WebElement getShippingCode() {
			return ShippingCode;
		}


		public WebElement getShippingCountry() {
			return ShippingCountry;
		}


		public WebElement getDescriptionArea() {
			return DescriptionArea;
		}
		
		public void CreateOrg(WebDriver driver,String orgname,String Web,String billaddress,String shipaddress) throws IOException {
		OrganizationPage op=new OrganizationPage(driver);
		
		op.getWebsiteName().sendKeys(Web);
		WebElement industry=op.getIndustryDropdown();
		seleniumUtility sutil=new seleniumUtility();
		FileUtils f=new FileUtils();
		String name=f.readDataFromExcel("TestingData1",1,2);
		sutil.selectOptionByVisibleText(industry, name);
		op.getGroup().click();
		op.getBillingAddress().sendKeys(billaddress);
		op.getShippingAddress().sendKeys(shipaddress);
		op.getSaveButton().click();
	
}
		
}
