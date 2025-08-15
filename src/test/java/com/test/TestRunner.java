package com.test;
import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = ".//Feature/Customers.feature",
		dryRun=false,
		monochrome=true,
		glue = {"StepDefinition"}, 
		plugin = {"pretty","json:target/cucumber.json"}
		)
public class TestRunner {
	
	
	

}

