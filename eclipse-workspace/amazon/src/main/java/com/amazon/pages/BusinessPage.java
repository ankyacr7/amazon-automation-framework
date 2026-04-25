package com.amazon.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.amazon.base.BasePage;

public class BusinessPage extends BasePage {

    // Page heading element
    @FindBy(xpath = "//h1[contains(text(),'Amazon Business')]")
    private WebElement businessHeading;

    public BusinessPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ✅ Get page title
    public String getTitleOfThePage() {
        return driver.getTitle();
    }

    // ✅ Verify heading text
    public String getBusinessHeadingText() {
        wait.until(ExpectedConditions.visibilityOf(businessHeading));
        return businessHeading.getText();
    }
}
