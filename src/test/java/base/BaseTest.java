package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public void initDriver() {
        // ensure the appropriate chromedriver binary is available
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        // enable headless mode if system property 'headless' is true
        String headlessProp = System.getProperty("headless");
        if (headlessProp != null && (headlessProp.equalsIgnoreCase("true") || headlessProp.equals("1"))) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
        }
		driver.set(new ChromeDriver(options));
	}
	
	public WebDriver getDriver() {
		return driver.get();
	}
	
	public void quitDriver() {
		getDriver().quit();
		driver.remove();
	}

}