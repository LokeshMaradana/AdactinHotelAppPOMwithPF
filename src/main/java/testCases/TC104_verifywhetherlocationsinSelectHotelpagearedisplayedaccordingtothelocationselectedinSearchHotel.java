package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;

import constants.AppConstants;
import pageobjects.LoginPage;
import pageobjects.SearchHotelPage;
import pageobjects.welcomepage;
import testBases.Baseclass;

public class TC104_verifywhetherlocationsinSelectHotelpagearedisplayedaccordingtothelocationselectedinSearchHotel extends Baseclass{

    @Test
	public void searchHotelDetails() 
    
    {
    	ChainTestListener.log("Test TC101_Toverifyvalidlogindetails  has started");
		LoginPage lp = new LoginPage(driver);
		lp.usernameInputBox(prop.getProperty("username"));
		lp.passwordInputBox(prop.getProperty("password"));
		lp.loginButton();
		Assert.assertEquals(lp.getTitle(),AppConstants.SEARCH_HOTEL_PAGE_TITLE);
		
		
		ChainTestListener.log("Test TC104_Search Hotel page has started");
		SearchHotelPage sh = new SearchHotelPage(driver);
		sh.Location(prop.getProperty("locationInputBox"));
		sh.Hotels(prop.getProperty("hotelsInputBox"));
		sh.Roomtype(prop.getProperty("room_typeInputbox"));
		sh.NumberofRooms(prop.getProperty("NumberofRooms"));
		sh.CheckInDate(prop.getProperty("datepickinInpBox"));
		sh.CheckOutDate(prop.getProperty("datepickoutInpBox"));
		sh.AdultsperRoom(prop.getProperty("adultroomInpbox"));
		sh.ChildrenperRoom(prop.getProperty("childroom"));
		sh.SubmitButton();
		Assert.assertEquals(sh.getTitle(),AppConstants.Welcome_page);
		welcomepage welcomepage = new welcomepage(driver) ;
		Assert.assertEquals(welcomepage.location(),prop.getProperty("locationInputBox"));
    
    
	
	
	
	
    }	
	
}
