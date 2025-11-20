package StepDefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class LoginSteps {
	
	WebDriver driver;

	@Given("^User is on Application Home Page$")  // ^ and $ is not required anymore in Cucumber 7+.
	public void User_Application_Home_Page() {
		
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.freecrm.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@When("Application Page Title is FREE CRM")
	public void application_page_title_is_free_crm() {
	  
	    
	}
	@Then("User enters username and password")
	public void user_enters_username_and_password() {
	    
	}
	@Then("User clicks on Login Button")
	public void user_clicks_on_login_button() {
	   
	}
	@Then("User navigate to user Profile page")
	public void user_navigate_to_user_profile_page() {
	   
	}



}
