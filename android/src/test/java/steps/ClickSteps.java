package steps;

import io.cucumber.java.en.When;
import pages.LoginPage;

/*
This class contains all the steps that are only clicks
 */
public class ClickSteps extends BaseSteps {

	@When("I click on Search")
	public void iClickOnSearch() {
		instanceOf(LoginPage.class).clickSearchButton();
	}
}
