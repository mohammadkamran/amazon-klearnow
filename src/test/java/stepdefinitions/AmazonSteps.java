package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AmazonHomePage;

public class AmazonSteps extends BaseTest {

	AmazonHomePage amazonHomePage;

	@Given("I open amazon website")
	public void i_open_amazon_website() {
		amazonHomePage = new AmazonHomePage(getDriver());
		amazonHomePage.openAmazonHomePage();
	}

	@When("I click on sign in")
	public void i_click_on_sign_in() {
		amazonHomePage.clickSignIn();
	}

	@When("I enter email {string}")
	public void i_enter_email(String email) {
		amazonHomePage.enterEmail(email);
	}

	@When("I enter email id {string}")
	public void i_enter_email_id(String email) {
		i_enter_email(email);
	}

	@Then("I click on continue")
	public void i_click_on_continue() {
		amazonHomePage.clickContinue();
	}

}