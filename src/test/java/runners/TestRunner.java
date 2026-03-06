package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "classpath:features", glue = "steps", plugin = { "pretty",
        "html:target/cucumber-reports/report.html", "json:target/cucumber-reports/Cucumber.json" })
public class TestRunner {
}
