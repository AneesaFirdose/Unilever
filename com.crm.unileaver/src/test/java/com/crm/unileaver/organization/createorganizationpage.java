package com.crm.unileaver.organization;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.unileaver.GenericLibrary.BaseClass;
import com.crm.unileaver.GenericLibrary.FileUtils;
import com.crm.unileaver.GenericLibrary.ListnersImplementation;

import ObjectRepository.Homepage;
import ObjectRepository.OrganizationPage;
@Listeners(ListnersImplementation.class)
public class createorganizationpage extends BaseClass {
	FileUtils f=new FileUtils();
	@Test
	public void createorg() {
		Homepage hp=new Homepage(driver);
		hp.getOrganizations_module().click();
		OrganizationPage op=new OrganizationPage(driver);
		String orgname=f.readDataFromExcel("TestingData",0, 0);
		String website=f.readDataFromExcel("TestingData",1, 0);
		op.createOrg(driver, orgname, website,billaddress,shipaddress);
	}
	@Test
	public void delete() {

}
}