package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
WebDriver ldriver;
	
	public RegisterPage(WebDriver rdriver) {
		
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	

	@FindBy(xpath="//div[@class='result']")
	WebElement RegistrationMessage;
	
	public boolean MessageConfirmation()
	{
		String msg=RegistrationMessage.getText();
		return (msg.equals("Your registration completed"));
	}
	
	@FindBy(xpath="//input[@type='radio']/following-sibling::label")
	List<WebElement> gender;
	
	public void GenderSelect(String gendername)
	{
		for(WebElement ele:gender)
		{
			String name=ele.getText();
			if(name.equals(gendername)) {
				ele.click();
				break;
				
			}
				
		}
	}
	
	@FindBy(xpath="//input[@id='FirstName']")
	WebElement FName;
	
	public void SetFName(String Name)
	{
		FName.sendKeys(Name);	}
	
	
	@FindBy(xpath="//input[@id='LastName']")
	WebElement LName;
	
	public void SetLName(String LastName)
	{
		LName.sendKeys(LastName);	}
	
	
	@FindBy(xpath="//input[@id='Email']")
	WebElement Email;
	
	public void SetEmail(String EmailTxt)
	{
		Email.sendKeys(EmailTxt);	}
	
	
	@FindBy(xpath="//input[@id='Company']")
	WebElement Company;
	
	public void SetCompnay(String company)
	{
		Company.sendKeys(company);	}
	
	
	@FindBy(xpath="//input[@id='NewsLetterSubscriptions_0__IsActive']")
	WebElement NewsLet;
	
	public void NewsLetClick()
	{
		NewsLet.click();	}
	
	
	@FindBy(xpath="//input[@id='Password']")
	WebElement Pass;
	
	public void SetPass(String Password)
	{
		Pass.sendKeys(Password);	}
	
	
	@FindBy(xpath="//input[@id='ConfirmPassword']")
	WebElement ConfPass;
	
	
	public void ConfPassSet(String Password)
	{
		ConfPass.sendKeys(Password);	}

	@FindBy(xpath="//button[@id='register-button']")
	WebElement RegBtn;
	
	public void RegClick()
	{
		RegBtn.click();	}
	
}
	
//
//By.xpath("//input[@id='FirstName']")
//By.xpath("//input[@id='LastName']")
//By.xpath("//input[@id='Email']")
//By.xpath("//input[@id='Company']")
//By.xpath("//input[@id='NewsLetterSubscriptions_0__IsActive']")
//By.xpath("//input[@id='Password']")
//By.xpath("//input[@id='ConfirmPassword']")
//By.xpath("//input[@id='gender-male']")
//}
