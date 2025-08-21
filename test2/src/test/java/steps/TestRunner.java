package steps;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\java\\feature", // Path to your feature files
		glue = ".steps"
		
)
public class TestRunner {
	// This class remains empty, as annotations handle the configuration and
	// execution
}
