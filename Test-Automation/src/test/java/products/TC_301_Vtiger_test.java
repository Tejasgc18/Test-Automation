package products;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import generic_utility.BaseClass;
import generic_utility.Listeners_Utility;
import object_repository.Homepage;
@Listeners(Listeners_Utility.class)
public class TC_301_Vtiger_test extends BaseClass{
@Test

public void clickonproducts()
{
	Homepage hp=new Homepage(driver);
	hp.getProductslink().click();
	Assert.assertEquals(driver.getTitle().contains("Products"),"Products page is opened");
	test.log(Status.PASS,"Product page is displayed");
	
	
	}
}
