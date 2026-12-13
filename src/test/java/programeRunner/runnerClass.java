package programeRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/Features", glue = {"stepDefinitions", "hooks"}, monochrome = true)
public class runnerClass extends AbstractTestNGCucumberTests {
}
