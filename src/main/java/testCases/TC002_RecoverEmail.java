package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;

import constants.AppConstants;
import io.qameta.allure.Allure;
import pageobjects.ForgotPassword;
import pageobjects.LoginPage;
import testBases.Baseclass;

public class TC002_RecoverEmail extends Baseclass {

	@Test
	public void RecoverEmail() {

		ChainTestListener.log("Test TC002_RecoverEmail  has started");
		Allure.step("Test TC002_RecoverEmail  has started");
		LoginPage lp = new LoginPage(driver);

		ChainTestListener.log("redirected to forgot password page");
		Allure.step("redirected to forgot password page");
		lp.forgotPassword();
		ForgotPassword fp = new ForgotPassword(driver);
		Assert.assertEquals(lp.getTitle(),AppConstants.FORGOT_PASSWORD_PAGE);
		
		ChainTestListener.log("entering in to email input box");
		Allure.step("entering in to email input box");
		fp.enterEmailInputBox("abc@.com");

		ChainTestListener.log("submit button clicked");
		Allure.step("submit button clicked");
		fp.submitEmail();

	}
}