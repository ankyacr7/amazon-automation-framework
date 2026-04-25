package com.amazon.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.amazon.base.BasePage;

public class HomePage extends BasePage {
    private Actions action;

    @FindBy(id = "nav-link-accountList")
    private WebElement accountlists;

    @FindBy(xpath = "//div[@id='nav-flyout-ya-signin']//span[text()='Sign in']")
    private WebElement signInButton;

    @FindBy(xpath = "//div[@id='nav-flyout-ya-signin']//a[text()='Start here.']")
    private WebElement newCustomerStartsHere;

    public HomePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
        action = new Actions(driver);
    }

    public void openRegistrationPage() {
        action.moveToElement(getAccountAndListsElement()).perform();
        getStartsHereElement().click();
    }

    private WebElement getStartsHereElement() {
        wait.until(ExpectedConditions.visibilityOf(newCustomerStartsHere));
        return newCustomerStartsHere;
    }

    private WebElement getAccountAndListsElement() {
        wait.until(ExpectedConditions.visibilityOf(accountlists));
        return accountlists;
    }

    public void openSignInPage() {
        action.moveToElement(getAccountAndListsElement()).perform();
        getSignInButtonElement().click();
    }

    private WebElement getSignInButtonElement() {
        wait.until(ExpectedConditions.visibilityOf(signInButton));
        return signInButton;
    }

    public String getTitleOfThePage() {
        return driver.getTitle();
    }
}
