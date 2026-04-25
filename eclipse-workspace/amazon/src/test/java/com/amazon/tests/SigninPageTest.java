package com.amazon.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.amazon.basetest.Basetest;

public class SigninPageTest extends Basetest {

	private static final Logger logger = LogManager.getLogger(SigninPageTest.class);

	@BeforeMethod(alwaysRun = true)
	public void setupPage() {
		// ✅ homePage initialized in Basetest.baseSetup() after driver init
		if (homePage != null) {
			homePage.openSignInPage();
		} else {
			logger.error("HomePage is not initialized. Check driver setup.");
			throw new IllegalStateException("HomePage not initialized");
		}
	}

	@Test(groups = { "sanity" })
	public void isLogoPresentTest() {
		try {
			Assert.assertTrue(signInPage.verifyLogo(), "ERROR - Amazon logo not present on SignIn page");

		} catch (AssertionError ae) {
			logger.error(ae.getMessage());
			throw ae;
		}
	}

	@Test(groups = { "sanity" })
	public void pageTitleTest() {
		Assert.assertEquals(signInPage.getTitleOfThePage(), "Amazon Sign In",
				"ERROR - Page title does not match expected value");
	}

	@Test(groups = { "regression" })
	public void backAndForthScenariosTest() {
		basePage.navigateBack();
		Assert.assertEquals(homePage.getTitleOfThePage(),
				"Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in",
				"ERROR - Home page title mismatch after navigating back");

		basePage.navigateForward();
		Assert.assertEquals(signInPage.getTitleOfThePage(), "Amazon Sign In",
				"ERROR - SignIn page title mismatch after navigating forward");

		basePage.refreshPage();
		Assert.assertEquals(signInPage.getTitleOfThePage(), "Amazon Sign In",
				"ERROR - SignIn page title mismatch after refresh");
	}

	@Test(groups = { "regression" })
	public void signInWithUnregisteredEmailIdTest() {
		signInPage.enterEmailId("abcd@test.com");
		signInPage.clickOnContinueButton();
		Assert.assertEquals(signInPage.readUnregisteredEmailError(),
				"We cannot find an account with that email address",
				"ERROR - Unregistered email error message mismatch");
	}

	@Test(groups = { "regression" })
	public void signInWithInvalidEmailIdTest() {
		signInPage.enterEmailId("abcdinvalidemail@testingcmp.com");
		signInPage.clickOnContinueButton();
		Assert.assertEquals(signInPage.readInvalidEmailError(),
				"Wrong or Invalid email address or mobile phone number. Please enter valid details.",
				"ERROR - Invalid email error message mismatch");
	}

	@Test(groups = { "regression" })
	public void signInWithValidCredentialsTest() {
		signInPage.signInWithValidCredentials("validEmail@test.com", "validPassword123");
		// Uncomment once account page verification method is implemented
		// Assert.assertTrue(signInPage.isAccountPageDisplayed(),
		// "ERROR - Account page not displayed after valid login");
	}
}
