package com.mphasis.training.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// TestNG runner that points to features + glue packages
@CucumberOptions(
		features = "src/test/resources/features",
		glue = "com.mphasis.training",
		plugin = {"pretty",
				"html:target/cucumber-api-report.html",
                "json:target/cucumber-api-report.json"},
		monochrome = true
)
public class RunCucumberTest extends AbstractTestNGCucumberTests{

}
