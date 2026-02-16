package stepsDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.github.javafaker.Faker;

import io.cucumber.java.en.*;
import pageObjects.LoginPage;
import pageObjects.RegisterPage;
import pageObjects.homePage;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StepDef {
	
	public Faker faker=new Faker();
	
	public LoginPage lp;
	public homePage hp;
	public RegisterPage rp;
	public WebDriver driver;
	public String PassFaker=faker.internet().password(8,12);
	
	@Given("user Launch Chrome browser")
	public void user_launch_chrome_browser() {
		   WebDriverManager.chromedriver().setup();
	  driver=new ChromeDriver();
	  
	  lp=new LoginPage(driver);
	   hp=new homePage(driver);
	   rp=new RegisterPage(driver);
	}

	@When("user open url {string}")
	public void user_open_url(String url) {
	   driver.get(url);
	   driver.manage().window().maximize();
	}

	@And("click on Log in")
	public void click_on_log_in() {
	  hp.LoginBtnAction();
	}

	@And("user enters email as {string} and password as {string}")
	public void user_enters_email_as_and_password_as(String email, String password) {
	 lp.EmailAction(email);
	 lp.PasswordAction(password);
	 lp.LoginBtnAction();
	}

	@Then("user click on Log Out")
	public void user_click_on_Log_Out() {
	  
		Assert.assertEquals(true,hp.LogOutBtnDisplayed());

	}
	
	// Registration
	
	@Then("click on Register Button")
	public void click_on_register_button() {
	 hp.RegLinkClick();
	}

	@Then("Select gender {string}")
	public void select_gender(String string) {
	  rp.GenderSelect(string);
	}

	@Then("Enter First Name {string} and Last Name {string} and Email")
	public void enter_first_name_and_last_name_and_email(String string, String string2) {
	   rp.SetFName(string);
	   rp.SetLName(string2);
	   rp.SetEmail(faker.internet().emailAddress());
	   
	}

	@Then("Enter Company Name {string}")
	public void enter_company_name(String string) {
	   rp.SetCompnay(string);
	}

	@Then("Enter Password and Confirm Password")
	public void enter_password_and_confirm_password() {
	   rp.SetPass(PassFaker);
	   rp.ConfPassSet(PassFaker);
	}

	@Then("Click Enter")
	public void click_enter() {
	
	rp.RegClick();
	}

	@Then("Registration completion message is verified")
	public void registration_completion_message_is_verified() {
	  Assert.assertTrue(rp.MessageConfirmation());
	}

	// Add to Cart 
	
	@Then("Add {string} to cart")
	public void add_to_cart(String string) {
	   
	}

	@Then("Cancel the {string} prompt")
	public void cancel_the_prompt(String string) {
	   
	}

	@Then("Click on Shopping Cart")
	public void click_on_shopping_cart() {
	 
	}

	@Then("Verify the Product is added")
	public void verify_the_product_is_added() {
	  
	}

	@Then("Click on Add To Cart")
	public void click_on_add_to_cart() {
	  
	}

	
	@Then("close browser")
	public void close_browser()
	{
		
		driver.quit();
	}
	}
