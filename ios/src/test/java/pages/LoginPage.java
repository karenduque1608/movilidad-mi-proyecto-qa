package pages;

import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebElement;
import drivers.IOSAppDriver;
import io.appium.java_client.ios.IOSDriver;

public class LoginPage extends BasePage {

	private final Logger logger = LogManager.getLogger();

	protected final IOSDriver driver = IOSAppDriver.iosDriver;

	@iOSXCUITFindBy(accessibility = "Search")
	private RemoteWebElement searchButton;

	public void clickSearchButton() {
		searchButton.click();
		logger.info("Click on the 'SEARCH' button");
	}
}
