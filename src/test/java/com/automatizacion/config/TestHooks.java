package com.automatizacion.config;

import com.microsoft.playwright.*;
import io.cucumber.java.*;

public class TestHooks {
    public static Browser browser;
    public static BrowserContext context;
    public static Page page;
    public static String BASE_URL;

    @Before("@Step")
    public void setUp() {
        System.out.println("[HOOKS] setUp() called");
        Playwright playwright = Playwright.create();
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(50);
        browser = playwright.chromium().launch(options);
        context = browser.newContext();
        page = context.newPage();

        BASE_URL = System.getProperty("baseUrl", "http://127.0.0.1:8000");
        System.out.println("[HOOKS] BASE_URL = " + BASE_URL);

        try {
            page.navigate(BASE_URL);
            page.waitForLoadState();
            System.out.println("[HOOKS] Page loaded for URL: " + BASE_URL);
        } catch (Exception e) {
            System.err.println("[HOOKS] ERROR loading page: " + e.getMessage());
        }
    }

    @After("@Step")
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            scenario.attach(screenshot, "image/png", "failure");
        }
        if (browser != null) browser.close();
        System.out.println("[HOOKS] browser closed");
    }
}
