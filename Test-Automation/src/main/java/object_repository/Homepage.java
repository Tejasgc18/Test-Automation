package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

	@FindBy(linkText = "Organizations")
	private WebElement organizationslink;
	
	@FindBy (linkText = "Contacts")
	private WebElement contactslink;
	
	@FindBy(xpath = "//img[contains(@src,'user')]")
	private WebElement profileicon;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signoutlink;
	
	public WebElement getProfileicon() {
		return profileicon;
	}

	public WebElement getSignout() {
		return signoutlink;
	}

	public void setOrganizationslink(WebElement organizationslink) {
		this.organizationslink = organizationslink;
	}

	public void setContactslink(WebElement contactslink) {
		this.contactslink = contactslink;
	}

	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver , this);
	}

	public WebElement getOrganizationslink() {
		return organizationslink;
	}

	public WebElement getContactslink() {
		return contactslink;
	}
	
	@FindBy (linkText = "Products")
	private WebElement productslink;

	public WebElement getSignoutlink() {
		return signoutlink;
	}

	public WebElement getProductslink() {
		return productslink;
	}
}
