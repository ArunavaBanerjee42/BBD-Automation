package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = {"./MyAppFeature/Home.feature", "./MyAppFeature/Login.feature"},
    glue = {"StepDefinition"}
)
public class TestRunner {
}
