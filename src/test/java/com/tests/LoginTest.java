package com.tests;

import org.testng.annotations.Test;
import com.microsoft.playwright.*;

public class LoginTest {

    @Test
    public void verifyGoogleTitle() {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(true)
            );

            Page page = browser.newPage();

            page.navigate("https://www.google.com");

            System.out.println("Page Title: " + page.title());

            assert page.title().contains("Google");

            browser.close();
        }
    }
}