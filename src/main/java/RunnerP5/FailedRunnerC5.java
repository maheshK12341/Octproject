package RunnerP5;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
glue =     {"StepDefinationP5"},
plugin =    { "pretty","html:target/cucumber-reports",
"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
"rerun:target/failedrerun.txt"},
features = {"@target/failedrerun.txt"},
	
 monochrome = true )

public class FailedRunnerC5 extends AbstractTestNGCucumberTests{

}
