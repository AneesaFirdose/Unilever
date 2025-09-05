package com.crm.unileaver.organization;

import org.testng.annotations.Test;

import com.crm.unileaver.GenericLibrary.BaseClass;
import com.crm.unileaver.GenericLibrary.FileUtils;

import ObjectRepository.Homepage;
import ObjectRepository.OrganizationPage;



public class CreateOrganisation extends BaseClass
{
	FileUtils f = new FileUtils();
	
	@Test
	public void createorg() throws Exception
	{
		Homepage hp = new Homepage(driver);
		hp.getOrganizations_module().click();
		OrganizationPage co = new OrganizationPage(driver);
		co.getPlusIcon().click();
		String orgname = f.readDataFromExcel("TestingExcelData", 1, 0);
		String websitename = f.readDataFromExcel("TestingExcelData", 1, 1);
		String billaddress = f.readDataFromExcel("TestingExcelData", 1, 14);
		String shipaddress = f.readDataFromExcel("TestingExcelData", 1, 20);
		co.CreateOrg(driver, orgname, websitename, billaddress);
		
	}
	
	@Test
	public void delete()
	{
		
	}
	
	
	
}