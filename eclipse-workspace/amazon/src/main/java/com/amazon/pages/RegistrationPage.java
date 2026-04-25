package com.amazon.pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.amazon.base.BasePage;

public class RegistrationPage extends BasePage {

    @FindBy(id = "ap_customer_name")
    private WebElement yourName;

    @FindBy(id = "ap_phone_number")
    private WebElement mobileNumber;

    @FindBy(id = "ap_password")
    private WebElement password;

    @FindBy(xpath = "//h1[contains(text(),'Create Account')]")
    private WebElement createAccountHeading;

    @FindBy(xpath = "//div[contains(text(),'Passwords must be at least 6 characters.')]")
    private WebElement passwordInfoMessage;

    @FindBy(xpath = "//span[contains(text(),'Verify mobile number')]")
    private WebElement verifyMobileNumberButton;

    @FindBy(id = "mobileClaimDisclosureMessageRelaxed")
    private WebElement verifyMobileNumberMessage;

    @FindBy(xpath = "//h1[contains(text(),'Already have an account?')]")
    private WebElement alreadyHaveAccountText;

    @FindBy(xpath = "//a[@class='a-link-emphasis' and contains(text(),'Sign in')]")
    private WebElement signInLink;

    @FindBy(xpath = "//a[contains(text(),'Create a free business account')]")
    private WebElement createBusinessAccountLink;

    // ✅ Amazon Logo element
    @FindBy(id = "nav-logo-sprites")
    private WebElement amazonLogo;

    public RegistrationPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ✅ Verify logo presence
    public boolean verifyLogo() {
        try {
            wait.until(ExpectedConditions.visibilityOf(amazonLogo));
            return amazonLogo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ✅ Get page title
    public String getTitleOfThePage() {
        return driver.getTitle();
    }

    // Verify presence of elements dynamically
    public boolean verifyPresenceOfElementsOnPage(List<String> fieldNames) {
        boolean result = true;
        int count = 0;
        for (String fieldName : fieldNames) {
            WebElement element = getElementByFieldName(fieldName);

            if (element == null) {
                System.out.println("Element is null, please add WebElement for field: " + fieldName + " in excel");
                result = false;
                continue;
            }

            try {
                wait.until(ExpectedConditions.visibilityOf(element));
                if (element.isDisplayed()) {
                    System.out.println(fieldName + " is present on the page.");
                }
            } catch (Exception e) {
                System.out.println(fieldName + " is not present on the page.");
                count++;
            }
        }
        return count == 0 && result;
    }

    // Cleaned method for mapping field names to WebElements
    private WebElement getElementByFieldName(String fieldName) {
        switch (fieldName.toLowerCase()) {
            case "your name": return getYourName();
            case "mobile number": return getMobileNumber();
            case "password": return getPassword();
            case "verify mobile number button": return getVerifyMobileNumberButton();
            case "create business account": return getCreateBusinessAccountLink();
            case "sign in link": return getSignInLink();
            case "already have an account": return getAlreadyHaveAccountText();
            case "create account heading": return getCreateAccountHeading();
            case "password info message": return getPasswordInfoMessage();
            case "verify mobile number message": return getVerifyMobileNumberMessage();
            default:
                System.out.println("Invalid field name: " + fieldName);
                return null;
        }
    }

    // GETTER Methods with ExpectedConditions
    public WebElement getYourName() {
        wait.until(ExpectedConditions.visibilityOf(yourName));
        return yourName;
    }

    public WebElement getMobileNumber() {
        wait.until(ExpectedConditions.visibilityOf(mobileNumber));
        return mobileNumber;
    }

    public WebElement getPassword() {
        wait.until(ExpectedConditions.visibilityOf(password));
        return password;
    }

    public WebElement getCreateAccountHeading() {
        wait.until(ExpectedConditions.visibilityOf(createAccountHeading));
        return createAccountHeading;
    }

    public WebElement getPasswordInfoMessage() {
        wait.until(ExpectedConditions.visibilityOf(passwordInfoMessage));
        return passwordInfoMessage;
    }

    public WebElement getVerifyMobileNumberButton() {
        wait.until(ExpectedConditions.visibilityOf(verifyMobileNumberButton));
        return verifyMobileNumberButton;
    }

    public WebElement getVerifyMobileNumberMessage() {
        wait.until(ExpectedConditions.visibilityOf(verifyMobileNumberMessage));
        return verifyMobileNumberMessage;
    }

    public WebElement getAlreadyHaveAccountText() {
        wait.until(ExpectedConditions.visibilityOf(alreadyHaveAccountText));
        return alreadyHaveAccountText;
    }

    public WebElement getSignInLink() {
        wait.until(ExpectedConditions.visibilityOf(signInLink));
        return signInLink;
    }

    public WebElement getCreateBusinessAccountLink() {
        wait.until(ExpectedConditions.visibilityOf(createBusinessAccountLink));
        return createBusinessAccountLink;
    }

    // PAGE ACTIONS
    public void enterYourName(String name) {
        getYourName().sendKeys(name);
    }

    public void enterMobileNumber(String mobile) {
        getMobileNumber().sendKeys(mobile);
    }

    public void enterPassword(String pwd) {
        getPassword().sendKeys(pwd);
    }

    public void clickOnVerifyMobileNumberButton() {
        getVerifyMobileNumberButton().click();
    }

    public void verifyMobileNumberFunctionality(String name, String mobile, String pwd) {
        enterYourName(name);
        enterMobileNumber(mobile);
        enterPassword(pwd);
        clickOnVerifyMobileNumberButton();
    }

    public void clickOnSignInLink() {
        getSignInLink().click();
    }

    public void clickOnCreateBusinessAccountLink() {
        getCreateBusinessAccountLink().click();
    }

    public String getCreateAccountHeadingText() {
        return getCreateAccountHeading().getText();
    }

    public String getAlreadyHaveAccountTextValue() {
        return getAlreadyHaveAccountText().getText();
    }
}
