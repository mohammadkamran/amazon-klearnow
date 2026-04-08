package runners;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
		features = "src/test/resources/features",
		glue = "stepdefinitions",
		plugin = {"pretty", "html:target/cucumber-reports.html"},
		monochrome = true
)

class TestRunner {
	// kept as package-private placeholder to avoid public class filename mismatch
}