package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='username']")
	WebElement usernameInputBox;

	@FindBy(xpath = "//input[@id='password']")
	WebElement passwordInputBox;

	@FindBy(xpath = "//input[@id='login']")
	WebElement loginButton;

	@FindBy(xpath = "//a[text()='Forgot Password?']")
	WebElement forgotPassword;

//Action Methods
	public void usernameInputBox(String username) {

		usernameInputBox.sendKeys(username);

	}

	public void passwordInputBox(String password) {

		passwordInputBox.sendKeys(password);

	}

	public void loginButton() {

		loginButton.click();
	}

	public void forgotPassword() {
		forgotPassword.click();
	}

	public String getTitle() {
		String title=driver.getTitle();
		return title;
	}
}
