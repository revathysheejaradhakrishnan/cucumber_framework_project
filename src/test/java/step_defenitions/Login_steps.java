package step_defenitions;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login_steps 
{
	ChromeDriver driver;
	@Before //cucumber annotation
	public void setUp()
	{
		driver=new ChromeDriver();
	}
	
	
	@Given("user is on the login page")
	public void user_is_on_the_login_page() {
	    driver.get("https://www.facebook.com");
	}

	@When("user enters username and password")
	public void user_enters_username_and_password() {
	    driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
	    driver.findElement(By.name("pass")).sendKeys("pass123");
	}

	@And("click login button")
	public void click_login_button() {
		driver.findElement(By.name("login")).click();
	}

	@Then("user is navigated to the home page")
	public void user_is_navigated_to_the_home_page() {
	    Assert.assertEquals(driver.getCurrentUrl(), "https://www.facebook.com", "invalid login");
	}


}
