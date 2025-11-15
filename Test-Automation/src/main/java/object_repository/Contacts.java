package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contacts {

	@FindBy(xpath = "//img[@alt='Create Contact...']")
	private WebElement plusicon;
	
	@FindBy(name = "firstname")
	private WebElement firstname;
	
	@FindBy(name = "lastname")
	private WebElement lastname;
	
	@FindBy(name = "button")
	private WebElement savebutton;
	
	@FindBy(xpath = "//span[@class='dvHeaderText']\"")
	private WebElement header;
	
	public WebElement getHeader() {
		return header;
	}

	public Contacts(WebDriver driver)
	{
		PageFactory.initElements(driver , this);
	}

	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getSavebutton() {
		return savebutton;
	}
}
