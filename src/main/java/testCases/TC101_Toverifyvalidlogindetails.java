package testCases;




import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;

import constants.AppConstants;
import pageobjects.LoginPage;
import testBases.Baseclass;

public class TC101_Toverifyvalidlogindetails extends Baseclass{
	
    @Test
	public void validLoginDetails() 
    
    {
    	ChainTestListener.log("Test TC101_Toverifyvalidlogindetails  has started");
		LoginPage lp = new LoginPage(driver);
		lp.usernameInputBox(prop.getProperty("username"));
		lp.passwordInputBox(prop.getProperty("password"));
		lp.loginButton();
		Assert.assertEquals(lp.getTitle(),AppConstants.SEARCH_HOTEL_PAGE_TITLE);
		
		
		
		
	}
}
