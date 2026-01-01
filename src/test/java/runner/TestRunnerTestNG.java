package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {"./MyAppFeature/Home.feature", "./MyAppFeature/Login.feature"},
    glue = {"StepDefinition"}
)
public class TestRunnerTestNG extends AbstractTestNGCucumberTests {
}
