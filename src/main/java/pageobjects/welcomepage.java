package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class welcomepage extends BasePage {

	public welcomepage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath= "//input[@id='location_0']")
	WebElement location;

public String location() {
	return  location.getAttribute("value");
}
}
