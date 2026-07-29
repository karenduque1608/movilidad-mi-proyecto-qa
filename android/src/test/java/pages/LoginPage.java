package pages;

import extensions.UiAutomator2Extension;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import static org.testng.Assert.assertTrue;

public class LoginPage extends BasePage {

	private final Logger logger = LogManager.getLogger( );
	//@AndroidFindBy(accessibility = "Close")
	//private RemoteWebElement closeButton;

	@AndroidFindBy(className = "android.widget.ImageButton")
	private RemoteWebElement closeButton;

	@AndroidFindBy(id = "com.booking:id/facet_search_box_basic_field_label")
	private RemoteWebElement iconDestinationViewText;

	@AndroidFindBy(id = "com.booking:id/facet_with_bui_free_search_booking_header_toolbar_content")
	private RemoteWebElement destinationViewText;

	//@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='com.booking:id/horizontal_item_suggestion']")
	//private RemoteWebElement destinationSuggestion;

	@AndroidFindBy(id = "com.booking:id/facet_search_box_cta")
	private RemoteWebElement searchButton;

	@AndroidFindBy(id = "android:id/navigationBarBackground")
	private RemoteWebElement navigationBarBackground;

	@AndroidFindBy(id = "com.booking:id/identity_text_input_edit_text")
	private RemoteWebElement emailField;

	@AndroidFindBy(id = "com.booking:id/identity_text_input_edit_text")
	private RemoteWebElement passwordField;

	@AndroidFindBy(id = "com.booking:id/login_btn")
	private RemoteWebElement loginButton;

	@AndroidFindBy(id = "com.booking:id/textinput_error")
	private RemoteWebElement errorMessage;

//	@AndroidFindBy( accessibility = "" )
//	private RemoteWebElement dateViewText;

	public void clickCloseButton( ) {
		closeButton.click( );
		logger.info( "Click on the 'CLOSE' button" );
	}

	public void clickIconDestinationViewText( ) {
		iconDestinationViewText.click();
	}
	public void fillDestinationViewText(String destinationName) {
		destinationViewText.click();
		destinationViewText.clear();
		destinationViewText.sendKeys(destinationName);
		logger.info("Filled destination with: " + destinationName);
	}

	public void clickDestinationSuggestion(String destination) {
		String uiSelector = "new UiSelector().className(\"android.view.ViewGroup\").instance(1)";
		RemoteWebElement suggestionElement = UiAutomator2Extension.getElement(AppiumBy.androidUIAutomator(uiSelector));
		suggestionElement.click();
		logger.info("Clicked on destination suggestion: " + destination);
	}

	/*public void clickDestinationSuggestion() {
		destinationSuggestion.click();
		logger.info("Clicked on destination suggestion");
	}*/

	public void clickSearchButton() {
		searchButton.click();
		logger.info("Click on the 'SEARCH' button");
	}

	public void clickInitialDate(String initialDate) {
		String uiSelector = "new UiSelector().text(\"Select dates\")";
		RemoteWebElement selectDatesButton = UiAutomator2Extension.getElement(AppiumBy.androidUIAutomator(uiSelector));
		selectDatesButton.click();
		logger.info("Clicked on 'SELECT DATES' button");
	}

	public boolean verifyDestinationInResults(String destination) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			String uiSelector = "new UiSelector().textMatches(\"(?i)" + destination + "\")";
			wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.androidUIAutomator(uiSelector)));
			logger.info("Destination '" + destination + "' found in results");
			return true;
		} catch (Exception e) {
			logger.error("Destination '" + destination + "' not found in results", e);
			return false;
		}
	}

	public void fillEmailField(String email) {
		emailField.click();
		emailField.clear();
		emailField.sendKeys(email);
		logger.info("Filled email field with: " + email);
	}

	public void clickContinueButton() {
		String uiSelector = "new UiSelector().className(\"android.widget.Button\")";
		RemoteWebElement continueButton = UiAutomator2Extension.getElement(AppiumBy.androidUIAutomator(uiSelector));
		continueButton.click();
		logger.info("Clicked on 'CONTINUE' button");
	}

	public void fillPasswordField(String password) {
		passwordField.click();
		passwordField.clear();
		passwordField.sendKeys(password);
		logger.info("Filled password field with: " + password);
	}

	public void clickLoginButton() {
		loginButton.click();
		logger.info("Clicked on login button");
	}

	public boolean isErrorMessageDisplayed() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		try {
			wait.until(ExpectedConditions.visibilityOf(errorMessage));
			logger.info("Error message is displayed");
			return true;
		} catch (Exception e) {
			logger.error("Error message not found");
			return false;
		}
	}

	public String getErrorMessageText() {
		return errorMessage.getText();
	}

	public boolean isPasswordFieldEmpty() {
		String passwordValue = passwordField.getText();
		logger.info("Password field value: '" + passwordValue + "'");
		return passwordValue == null || passwordValue.isEmpty();
	}

	public void clickSignInWithEmailButton() {
		String uiSelector = "new UiSelector().resourceId(\"com.booking:id/identity_landing_social_button\").instance(0)";
		RemoteWebElement signInEmailButton = UiAutomator2Extension.getElement(AppiumBy.androidUIAutomator(uiSelector));
		signInEmailButton.click();
		logger.info("Clicked on 'Sign in with email' button");
	}

	public void clickSignInButton() {
		String uiSelector = "new UiSelector().resourceId(\"com.booking:id/identity_landing_social_button\").instance(0)";
		RemoteWebElement signInButton = UiAutomator2Extension.getElement(AppiumBy.androidUIAutomator(uiSelector));
		signInButton.click();
		logger.info("Clicked on 'Sign in' button");
	}

//	public void fillDateViewText( ) {
//
//	}


}
