package organizations;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import generic_utility.BaseClass;
import generic_utility.Listeners_Utility;
import object_repository.Homepage;
@Listeners(Listeners_Utility.class)
public class TC_101_Vtiger_test extends BaseClass{
	@Test
public void clickonorganizations()
{
Homepage hp=new Homepage(driver);
hp.getOrganizationslink().click();
Assert.assertTrue(driver.getTitle().contains("Organizations"));
test.log(Status.PASS,"Organizations page is displayed");
}
}
