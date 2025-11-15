package homepage;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import generic_utility.BaseClass;
import generic_utility.Listeners_Utility;
import object_repository.Homepage;

@Listeners(Listeners_Utility.class)
public class TC_001_Vtiger_test extends BaseClass {
	@Test
	public void clickoncontacts() {
		Homepage hp = new Homepage(driver);
		hp.getContactslink().click();
		Assert.assertTrue(driver.getTitle().contains("Contacts"), "Contacts page is not displayed");
		test.log(Status.PASS, "contacts page is displayed");

	}
}
