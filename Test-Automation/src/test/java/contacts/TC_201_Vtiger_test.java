package contacts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BaseClass;
import generic_utility.Listeners_Utility;
import object_repository.Contacts;
import object_repository.Homepage;
@Listeners(Listeners_Utility.class)
public class TC_201_Vtiger_test extends BaseClass{
@Test
public void clickonplusicon()
{
	Homepage hp=new Homepage(driver);
	hp.getContactslink().click();
Contacts cs=new Contacts(driver);
cs.getPlusicon().click();
cs.getFirstname().sendKeys("Test");
cs.getLastname().sendKeys("123");
cs.getSavebutton().click();
cs.getHeader().isDisplayed();
}
}
