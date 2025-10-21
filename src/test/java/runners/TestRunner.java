package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features", glue = "stepDefinitions",
					monochrome=true, plugin= {"pretty", "html:target/cucumber-reports"},
					tags="@SearchPets")


public class TestRunner extends AbstractTestNGCucumberTests {

}
