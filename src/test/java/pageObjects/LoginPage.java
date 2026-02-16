package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage{


WebDriver ldriver;
	
	public LoginPage(WebDriver rdriver) {
		
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}

@FindBy(xpath="//input[@name='Email']")
WebElement EmailInput;

public void EmailAction(String Email)
{
	EmailInput.sendKeys(Email);
}

@FindBy(xpath="//input[@name='Password']")
WebElement PasswordInput;

public void PasswordAction(String Password)
{
	PasswordInput.sendKeys(Password);
}

@FindBy(xpath="//button[@type='submit'][text()='Log in']")
WebElement LoginBtn;

public void LoginBtnAction()
{
	LoginBtn.click();
}

@FindBy(xpath="//button[text()='Register']")
WebElement RegisterBtn;

public void RegisterClick()
{
	RegisterBtn.click();	}

}
