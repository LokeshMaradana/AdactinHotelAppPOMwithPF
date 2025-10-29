package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;

import constants.AppConstants;
import pageobjects.LoginPage;
import pageobjects.SearchHotelPage;
import testBases.Baseclass;

public class TC102_ToVerifyWhetherTheCheckOutdateFieldLaterDateThanCheckInDate extends Baseclass{

    @Test
	public void searchHotelDetails() 
    
    {
    	ChainTestListener.log("Test TC101_Toverifyvalidlogindetails  has started");
		LoginPage lp = new LoginPage(driver);
		lp.usernameInputBox(prop.getProperty("username"));
		lp.passwordInputBox(prop.getProperty("password"));
		lp.loginButton();
		Assert.assertEquals(lp.getTitle(),AppConstants.SEARCH_HOTEL_PAGE_TITLE);
		
		
		ChainTestListener.log("Test TC102_Search Hotel page has started");
		SearchHotelPage sh = new SearchHotelPage(driver);
		sh.Location(prop.getProperty("locationInputBox"));
		sh.Hotels(prop.getProperty("hotelsInputBox"));
		sh.Roomtype(prop.getProperty("room_typeInputbox"));
		sh.NumberofRooms(prop.getProperty("NumberofRooms"));
		sh.CheckInDate(prop.getProperty("datepick_inInputBox"));
		sh.CheckOutDate(prop.getProperty("datepick_outInputBox"));
		sh.AdultsperRoom(prop.getProperty("adult_roomInputbox"));
		sh.ChildrenperRoom(prop.getProperty("child_room"));
		sh.SubmitButton();
		Assert.assertEquals(sh.getTitle(),AppConstants.SEARCH_HOTEL_PAGE_TITLE);
		Assert.assertEquals(sh.ErrorMsg(),AppConstants.Error_MSG);
    
    
	
	
	
	
    }	
	
}
