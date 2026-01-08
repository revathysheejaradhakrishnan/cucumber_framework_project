package step_defenitions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(tags="",features= {"src/test/resources/features/Login.feature"},glue= {"step_defenitions"},plugin= {"Pretty"})
	
public class Test_Runner extends AbstractTestNGCucumberTests

{
	
	
	
}
