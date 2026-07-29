package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import static org.testng.Assert.assertTrue;


/*
This class contains all the steps that are only validations
 */
public class ValidationSteps extends BaseSteps {

	@Then("the results are showed")
	public void theResultsAreShowed() {
		boolean resultsFound = instanceOf(LoginPage.class).verifyDestinationInResults("cu[sz]co");
		assertTrue(resultsFound, "Destination 'Cusco/Cuzco' not found in results");
	}

	@Then("an error message is displayed")
	public void anErrorMessageIsDisplayed() {
		boolean errorDisplayed = instanceOf(LoginPage.class).isErrorMessageDisplayed();
		assertTrue(errorDisplayed, "Error message is not displayed");
	}

	@Then("the error message contains {string}")
	public void theErrorMessageContains(String expectedMessage) {
		String actualMessage = instanceOf(LoginPage.class).getErrorMessageText();
		assertTrue(actualMessage.contains(expectedMessage),
			"Error message does not contain: " + expectedMessage + "\nActual message: " + actualMessage);
	}

	@Then("the password field should be empty or disabled")
	public void thePasswordFieldShouldBeEmptyOrDisabled() {
		boolean isEmpty = instanceOf(LoginPage.class).isPasswordFieldEmpty();
		assertTrue(isEmpty, "Password field is not empty");
	}

}
