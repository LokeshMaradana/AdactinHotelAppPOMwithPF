package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class SearchHotelPage extends BasePage{

	public SearchHotelPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath = "//select[@id='location']")
	WebElement locationInputBox;

	@FindBy(xpath = "//select[@id='hotels']")
	WebElement hotelsInputBox;

	@FindBy(xpath = "//select[@id='room_type']")
	WebElement room_typeInputbox;;

	@FindBy(xpath = "//select[@id='room_nos']")
	WebElement NumberofRooms;
	
	@FindBy(xpath = "//input[@id='datepick_in']")
	WebElement datepick_inInputBox;

	@FindBy(xpath = "//input[@id='datepick_out']")
	WebElement datepick_outInputBox;

	@FindBy(xpath = "//select[@id='adult_room']")
	WebElement adult_roomInputbox;
	
	@FindBy(xpath = "//select[@id='child_room']")
	WebElement child_room;
	
	@FindBy(xpath = "//input[@id='Submit']")
	WebElement submitbutton;
	
	@FindBy(xpath="//span[@id='checkin_span']")
	WebElement ErrorMsg;
	
 Select select;
	
	
	
		public void Location(String Location) {

			select = new Select(locationInputBox);
			select.selectByValue(Location);

		}

		public void Hotels(String Hotels) {
			select = new Select(hotelsInputBox);
			select.selectByValue(Hotels);
			

		}

		public void Roomtype(String Roomtype) {
			select = new Select(room_typeInputbox);
			select.selectByValue(Roomtype);
			
		}

		public void NumberofRooms(String NumberofRoom) {
			select = new Select(NumberofRooms);
			select.selectByVisibleText(NumberofRoom);
			
			
		}

		public void CheckInDate(String InDate) {
			datepick_inInputBox.clear();
			datepick_inInputBox.sendKeys(InDate);

		}

		public void CheckOutDate(String OutDate) {
			datepick_outInputBox.clear();
			datepick_outInputBox.sendKeys(OutDate);

		}

		public void AdultsperRoom(String NoofAdults) {
			select = new Select(adult_roomInputbox);
			select.selectByVisibleText(NoofAdults);
			
			
		}

		public void ChildrenperRoom(String Noofchildren) {
			select = new Select(child_room);
			select.selectByVisibleText(Noofchildren);
			
		}

		
		public void SubmitButton() {

			submitbutton.click();
		}

		
		
		
		public String getTitle() {
			String title=driver.getTitle();
			return title;
		}
	
	public String ErrorMsg() {
		return ErrorMsg.getText();
		
	}
}
