package generic_utility;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriver_Utility {

	public void maximize(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	public Dimension getSize(WebDriver driver)
	{
		return driver.manage().window().getSize();
	}
	 /**
	  * performing mousehover action for mousehover
	  * @param driver
	  * @param element
	  * @param source
	  * @param target
	  */
	public void mouseHover(WebDriver driver, WebElement element)
	{
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
		
	}
	/**
	 * performing mousehover action for Drag&Drop
	 * @param driver
	 * @param element
	 * @param source
	 * @param target
	 */
	public void dragDrop(WebDriver driver, WebElement element, WebElement source, WebElement target)
	{
		Actions act=new Actions(driver);
		act.dragAndDrop(source, target).perform();
}
	/**
	 * performing mousehover action for click & hold
	 * @param driver
	 * @param clickhold
	 */
	public void clickHold(WebDriver driver, WebElement clickhold)
	{
		Actions act=new Actions(driver);
		act.clickAndHold(clickhold).perform();
}
	/** 
	 * Dropdown using select object
	 * @param element
	 * @param index
	 */
	public void selectDropdown(WebElement element, int index)
	{
		Select s=new Select(element);
		s.selectByIndex(index);
	}
	public void selectDropdown(WebElement element, String value)
	{
		Select s=new Select(element);
		s.selectByValue(value);;
	}
	
	public void selectDropdown(String text, WebElement element)
	{
		Select s=new Select(element);
		s.selectByContainsVisibleText(text);
	}
	
	/**
	 * 
	 */
	public void switchToFrame(WebDriver driver, int index)
	{
		driver.switchTo().frame(index);
		
	}
	public void switchToFrame(WebDriver driver, String nameOrId)
	{
		driver.switchTo().frame(nameOrId);
		
	}
	public void switchToFrame(WebDriver driver, WebElement frameElement)
	{
		driver.switchTo().frame(frameElement);
		
	}
	/**
	 * Switch back to parent frame
	 * @param driver
	 */
	public void switchToFrame(WebDriver driver)
	{
		driver.switchTo().parentFrame();
		
	}
	/**
	 * Swich back to main page
	 * @param driver
	 */
	public void switchbackToMainPage(WebDriver driver)
	{
		driver.switchTo().defaultContent();
		
	}
	/** 
	 * Performing pop-ups action using alert
	 * @param driver
	 * @return
	 */
	public Alert switchToAlert(WebDriver driver)
	{
		return driver.switchTo().alert();
	}
	
	public void getScreenshot(WebDriver driver) throws IOException
	{
		//imported timestamp from JavaUtility class
		Java_Utility jutil=new Java_Utility();
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshots/"+jutil.getSystemDate()+".png");
	FileHandler.copy(temp, dest);
	}
	
	public void switchToWindow(WebDriver driver, String expUrl)
	{
		Set<String> allWindowIds = driver.getWindowHandles();
		for(String id:allWindowIds)
		{
			driver.switchTo().window(id);
			if(driver.getCurrentUrl().contains(expUrl))
			{
				break;
			}
		}
	}
}
