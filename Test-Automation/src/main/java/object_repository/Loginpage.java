package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
@FindBy(name = "user_name")
 private WebElement usernametextfield;

@FindBy(name = "user_password")
private WebElement passwardtextfield;

@FindBy(id ="submitButton")
private WebElement loginbutton;

public Loginpage(WebDriver driver)
{
PageFactory.initElements(driver ,this);	
}

public WebElement getUsernametextfield() {
	return usernametextfield;
}

public void setUsernametextfield(WebElement usernametextfield) {
	this.usernametextfield = usernametextfield;
}

public WebElement getPasswardtextfield() {
	return passwardtextfield;
}

public void setPasswardtextfield(WebElement passwardtextfield) {
	this.passwardtextfield = passwardtextfield;
}

public WebElement getLoginbutton() {
	return loginbutton;
}

public void setLoginbutton(WebElement loginbutton) {
	this.loginbutton = loginbutton;
}
}
