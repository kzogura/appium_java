package com.example.pages;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {

    @iOSXCUITFindBy(accessibility = "home_screen_title")
    private WebElement titleLabel;

    @iOSXCUITFindBy(accessibility = "login_button")
    private WebElement loginButton;

    public HomePage(IOSDriver driver) {
        super(driver);
    }

    public boolean isTitleDisplayed() {
        return titleLabel.isDisplayed();
    }

    public String getTitleText() {
        return titleLabel.getText();
    }

    public void tapLoginButton() {
        loginButton.click();
    }
}
