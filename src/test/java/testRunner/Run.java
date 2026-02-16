package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(

		features=".//Features/register.feature",
		glue="stepsDefinitions",
		dryRun=false,
		monochrome = false,
		plugin= {"pretty","junit:target/cucumber-reports/report_xml.xml","pretty","html:target/cucumber-reports/report.html","pretty","json:target/cucumber-reports/report_json.json"}

		)
public class Run {
	//plugin= {"pretty","html:target/cucumber-reports/report.html"}
	//	plugin= {"pretty","json:target/cucumber-reports/report_json.json"}

	/*This will be empty!*/

}
