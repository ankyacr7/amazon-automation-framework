package com.amazon.tests;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.amazon.basetest.Basetest;

public class RegistrationPageTest extends Basetest {

    @BeforeMethod(alwaysRun = true)
    public void setupPage() {
        // Open the Registration page from Home page of Amazon
        homePage.openRegistrationPage();
    }

    @Test(groups = {"sanity"})
    public void isLogoPresentTest() {
        Assert.assertTrue(
            registrationPage.verifyLogo(),
            "ERROR - Amazon logo is not present on the Registration page"
        );
    }

    @Test(groups = {"sanity"})
    public void pageTitleTest() {
        Assert.assertEquals(
            registrationPage.getTitleOfThePage(),
            "Amazon Registration",
            "ERROR - Page title does not match expected value"
        );
    }

    @Test(groups = {"regression"})
    public void verifyMobileNumberTest() {
        registrationPage.verifyMobileNumberFunctionality(
            "Testing yourname", "0000000000", "abcd1234"
        );
        Assert.assertEquals(
            registrationPage.getTitleOfThePage(),
            "Authentication required",
            "ERROR - User not redirected to Authentication page after mobile verification"
        );
    }

    @Test
    public void signInLinkTest() {
        registrationPage.clickOnSignInLink();
        Assert.assertEquals(
            signInPage.getTitleOfThePage(),
            "Amazon Sign In",
            "ERROR - SignIn page not opened after clicking on SignIn link"
        );
        Assert.assertTrue(
            signInPage.getSignInText().isDisplayed(),
            "ERROR - SignIn text not displayed on SignIn page"
        );
    }

    @Test 
    public void createBusinessaccountTest() {
        registrationPage.clickOnCreateBusinessAccountLink();
        Assert.assertEquals(
            businessPage.getTitleOfThePage(),
            "Amazon Business",
            "ERROR - Amazon Business page not opened after clicking on Business account link"
        );
    }

    @Test(groups = {"sanity"})
    public void fieldsOnThePageTest() throws IOException {
        List<String> fieldNames = excelReader.getFieldNamesFromExcel("RegistrationPage");
        Assert.assertTrue(
            registrationPage.verifyPresenceOfElementsOnPage(fieldNames),
            "ERROR - Some elements are not present on the Registration page"
        );
    }
}
