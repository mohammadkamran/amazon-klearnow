package runners;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
		features = "src/test/resources/features",
		glue = {"stepdefinitions", "hooks"},
		plugin = {"pretty", "html:target/cucumber-reports.html"},
		monochrome = true
)

public class RunCucumberTest extends AbstractTestNGCucumberTests {
	// Entry point for Cucumber + TestNG; no additional code required
}