package com.amazon.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.amazon.base.BasePage;

public class SigninPage extends BasePage {

    // WebElements on Sign In Page
    @FindBy(xpath = "//h1[contains(text(),'Sign in')]")
    private WebElement signInText;

    @FindBy(xpath = "//*[contains(text(),'Email or mobile phone number')]")
    private WebElement emailOrMobilePhoneNumberText;

    @FindBy(id = "ap_email")
    private WebElement emailInputBox;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "legalTextRow")
    private WebElement conditionsAndPrivacyMessage;

    @FindBy(className = "a-expander-prompt")
    private WebElement needHelp;

    @FindBy(id = "createAccountSubmit")
    private WebElement createAccountButton;

    @FindBy(id = "ap_password")
    private WebElement passwordInputBox;

    @FindBy(id = "signInSubmit")
    private WebElement signInButton;

    @FindBy(id = "auth-fpp-link-bottom")
    private WebElement forgotPasswordLink;

    @FindBy(xpath = "//span[@class='a-list-item' and contains(text(),'We cannot find an account with that email address')]")
    private WebElement unregisteredEmail;

    @FindBy(xpath = "//div[@class='a-alert-content' and contains(text(),'Wrong or invalid email address or mobile phone number. Please try again.')]")
    private WebElement invalidEmail;

    // Missing elements for Registration setup
    @FindBy(xpath = "//h1[contains(text(),'Sign-In or Create Account')]")
    private WebElement signInOrCreateAccount;

    @FindBy(id = "createAccountSubmit")
    private WebElement proceedToCreateAccountButton;

    public SigninPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ✅ Get page title
    public String getTitleOfThePage() {
        return driver.getTitle();
    }

    // GETTER Methods with ExpectedConditions
    public WebElement getSignInText() {
        wait.until(ExpectedConditions.visibilityOf(signInText));
        return signInText;
    }

    public WebElement getEmailOrMobilePhoneNumberText() {
        wait.until(ExpectedConditions.visibilityOf(emailOrMobilePhoneNumberText));
        return emailOrMobilePhoneNumberText;
    }

    public WebElement getEmailInputBox() {
        wait.until(ExpectedConditions.visibilityOf(emailInputBox));
        return emailInputBox;
    }

    public WebElement getContinueButton() {
        wait.until(ExpectedConditions.visibilityOf(continueButton));
        return continueButton;
    }

    public WebElement getConditionsAndPrivacyMessage() {
        wait.until(ExpectedConditions.visibilityOf(conditionsAndPrivacyMessage));
        return conditionsAndPrivacyMessage;
    }

    public WebElement getNeedHelp() {
        wait.until(ExpectedConditions.visibilityOf(needHelp));
        return needHelp;
    }

    public WebElement getCreateAccountButton() {
        wait.until(ExpectedConditions.visibilityOf(createAccountButton));
        return createAccountButton;
    }

    public WebElement getPasswordInputBox() {
        wait.until(ExpectedConditions.visibilityOf(passwordInputBox));
        return passwordInputBox;
    }

    public WebElement getSignInButton() {
        wait.until(ExpectedConditions.visibilityOf(signInButton));
        return signInButton;
    }

    public WebElement getForgotPasswordLink() {
        wait.until(ExpectedConditions.visibilityOf(forgotPasswordLink));
        return forgotPasswordLink;
    }

    public WebElement getUnregisteredEmailError() {
        wait.until(ExpectedConditions.visibilityOf(unregisteredEmail));
        return unregisteredEmail;
    }

    public WebElement getInvalidEmailError() {
        wait.until(ExpectedConditions.visibilityOf(invalidEmail));
        return invalidEmail;
    }

    public WebElement getSignInOrCreateAccountHeader() {
        wait.until(ExpectedConditions.visibilityOf(signInOrCreateAccount));
        return signInOrCreateAccount;
    }

    public WebElement getProceedToCreateAccountButton() {
        wait.until(ExpectedConditions.visibilityOf(proceedToCreateAccountButton));
        return proceedToCreateAccountButton;
    }

    // PAGE ACTIONS
    public void enterEmailId(String email) {
        getEmailInputBox().sendKeys(email);
    }

    public void clickOnContinueButton() {
        getContinueButton().click();
    }

    public String readUnregisteredEmailError() {
        return getUnregisteredEmailError().getText();
    }

    public String readInvalidEmailError() {
        return getInvalidEmailError().getText();
    }

    public void enterPassword(String pwd) {
        getPasswordInputBox().sendKeys(pwd);
    }

    public void clickOnSignInButton() {
        getSignInButton().click();
    }

    public void signInWithValidCredentials(String validEmail, String validPwd) {
        enterEmailId(validEmail);
        clickOnContinueButton();
        enterPassword(validPwd);
        clickOnSignInButton();
    }

    // Verify presence of important elements
    public boolean verifyPresenceOfElementsOnPage() {
        boolean result = true;
        if (!getSignInText().isDisplayed()) {
            System.out.println("Sign In header missing");
            result = false;
        }
        if (!getEmailOrMobilePhoneNumberText().isDisplayed()) {
            System.out.println("Email/Mobile text missing");
            result = false;
        }
        if (!getEmailInputBox().isDisplayed()) {
            System.out.println("Email input box missing");
            result = false;
        }
        if (!getContinueButton().isDisplayed()) {
            System.out.println("Continue button missing");
            result = false;
        }
        if (!getCreateAccountButton().isDisplayed()) {
            System.out.println("Create Account button missing");
            result = false;
        }
        return result;
    }
    
    @FindBy(xpath = "//a[@class='a-link-nav-icon']//i[@class='a-icon a-icon-logo']")
    private WebElement amazonLogo;



    public boolean verifyLogo() {
        try {
            wait.until(ExpectedConditions.visibilityOf(amazonLogo));
            return amazonLogo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }





    // Setup Registration Page from SignIn
    public void setupCorrectRegistrationPage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(signInOrCreateAccount));
            if (getSignInOrCreateAccountHeader().isDisplayed()) {
                getEmailInputBox().sendKeys("testemail@example.com");
                clickOnContinueButton();
                getProceedToCreateAccountButton().click();
            } else {
                System.out.println("Facing issue in setting up Registration page");
            }
        } catch (Exception e) {
            System.out.println("Error while setting up Registration page: " + e.getMessage());
        }
    }
}
