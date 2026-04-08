package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonHomePage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	By signInButton = By.id("nav-link-accountList");
	By emailInput = By.xpath("//input[@id=\"ap_email_login\"]");
	By continueButton = By.xpath("//input[@type=\"submit\"]");
	
	public AmazonHomePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void openAmazonHomePage() {
		driver.get("https://www.amazon.in/");
	}
	
	public void clickSignIn() {
		wait.until((ExpectedConditions.elementToBeClickable(signInButton))).click();
	}
	
	public void enterEmail(String email) {
		WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(this.emailInput));
		emailInput.clear();
		emailInput.sendKeys(email);
	}
	
	public void clickContinue() {
		wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
	}
}
