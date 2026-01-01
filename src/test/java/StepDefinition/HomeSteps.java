package StepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class HomeSteps {
	private WebDriver driver = new EdgeDriver();
	@Given("User is on the Home page")
	public void user_is_on_the_home_page() {
		driver.get("https://practicetestautomation.com/");
		driver.manage().window().maximize();
	}

	@When("User scrolls to the form")
	public void user_scrolls_to_the_form() {
	    WebElement form = driver.findElement(By.xpath("//*[@id=\"mp_form_below_posts7\"]/form"));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript(
	        "arguments[0].scrollIntoView(true)",
	        form
	    );
	}

	@When("User enters name")
	public void user_enters_name() {
		By formNameInput = By.id("form_first_name_7");
		driver.findElement(formNameInput).sendKeys("Arunava");
	}

	@When("User enters email")
	public void user_enters_email() {
		By formEmailInput = By.id("form_email_7");
	    driver.findElement(formEmailInput).sendKeys("test@gmail.com");
	   
	}

	@When("User clicks on the submit button")
	public void user_clicks_on_the_submit_button() {
		By xpathCheatSheetButton = By.xpath("//*[@id=\"mp_form_below_posts7\"]/form/div[3]/input");
		driver.findElement(xpathCheatSheetButton).click();
	}

	@Then("User should see the confirmation title")
	public void user_should_see_the_confirmation_title() throws InterruptedException {
		 Thread.sleep(5000);
		 By heading = By.xpath("//*[@id=\"loop-container\"]/div/article/div[1]/h1");
		 String expectedHeading = "Confirm you’re not a robot";
		 String actualHeading = driver.findElement(heading).getText();
		 Assert.assertEquals(expectedHeading, actualHeading);
		 Thread.sleep(4000);
		 driver.quit();
	}
	
	
}
