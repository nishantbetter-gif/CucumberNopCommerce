package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homePage {
	

	
	
	
WebDriver ldriver;

public homePage(WebDriver rdriver) {
	
	ldriver=rdriver;
	PageFactory.initElements(rdriver, this);
}

	@FindBy(xpath="//a[text()='Log in']")
	WebElement LoginBtn;
	
	public void LoginBtnAction()
	{
		LoginBtn.click();
	}
	
	@FindBy(xpath="//a[text()='Log out']")
	WebElement LogOutBtn;
	
	public void LogOutBtn()
	{
		LogOutBtn.click();
	}
	
	public boolean LogOutBtnDisplayed()
	{
		 return LogOutBtn.isDisplayed();
	}
	
	@FindBy(xpath="//a[@class='ico-register']")
	WebElement RegLink;
	
	public void RegLinkClick()
	{
		RegLink.click();
	}
}
