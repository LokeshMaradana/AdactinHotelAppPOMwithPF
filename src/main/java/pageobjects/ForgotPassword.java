package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ForgotPassword extends BasePage{

	public ForgotPassword(WebDriver driver) {
		super(driver);

	}
	@FindBy(xpath ="//input[@name='emailadd_recovery']")
	WebElement enterEmailInputBox;

	public void enterEmailInputBox(String email) {

		enterEmailInputBox.sendKeys(email);

	}

	@FindBy(xpath ="//input[@name='Submit']")
	WebElement submitEmail;
	
	public void submitEmail() {

		submitEmail.click();
	}		
	public String getTitle() {
		String title=driver.getTitle();
		return title;
	}
}