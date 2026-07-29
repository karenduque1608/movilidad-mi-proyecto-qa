package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.LoginPage;

/*
This class contains all the steps that are made up of different actions
 */
public class CompoundSteps extends BaseSteps {

    @Given("I am an user searching with the characteristics {string}, {string}, {string}, {string}, {string}, {string}")
    public void iAmAnUserSearchingWithTheCharacteristics(String destinationName, String initialDate, String finalDate, String rooms, String adults, String children) {
        instanceOf( LoginPage.class ).clickCloseButton( );
        instanceOf( LoginPage.class ).clickIconDestinationViewText( );
        instanceOf( LoginPage.class ).fillDestinationViewText(destinationName);
        instanceOf( LoginPage.class ).clickDestinationSuggestion(destinationName );
        instanceOf( LoginPage.class ).clickInitialDate(initialDate);
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        // La app abre en la página de login por defecto
    }

    @When("I click on Sign in with email button")
    public void iClickOnSignInWithEmailButton() {
        instanceOf(LoginPage.class).clickSignInWithEmailButton();
    }

    @When("I leave the email field empty")
    public void iLeaveTheEmailFieldEmpty() {
        // El campo de email ya está vacío por defecto
    }

    @When("I try to continue")
    public void iTryContinue() {
        instanceOf(LoginPage.class).clickContinueButton();
    }

    @When("I leave the password field empty")
    public void iLeaveThePasswordFieldEmpty() {
        // El campo de password ya está vacío por defecto
    }

    @When("I fill the email field with {string}")
    public void iFillTheEmailFieldWith(String email) {
        instanceOf(LoginPage.class).clickSignInWithEmailButton();
        instanceOf(LoginPage.class).fillEmailField(email);
        instanceOf(LoginPage.class).clickContinueButton();
    }

    @When("I fill the password field with {string}")
    public void iFillThePasswordFieldWith(String password) {
        instanceOf(LoginPage.class).fillPasswordField(password);
        instanceOf(LoginPage.class).clickSignInButton();
    }

    @When("I click the login button")
    public void iClickTheLoginButton() {
        instanceOf(LoginPage.class).clickLoginButton();
    }
}
