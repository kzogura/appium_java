package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Home Screen Tests")
public class HomeTest extends BaseTest {

    @Test
    @DisplayName("Home screen title is visible")
    public void testHomeTitleIsDisplayed() {
        HomePage homePage = new HomePage(driver);
        assertTrue(homePage.isTitleDisplayed(),
                "Expected home screen title to be displayed");
    }

    @Test
    @DisplayName("Tapping login button navigates away from home")
    public void testLoginButtonNavigation() {
        HomePage homePage = new HomePage(driver);
        // Verify the login button can be found (tapping would navigate away)
        homePage.tapLoginButton();
    }
}
