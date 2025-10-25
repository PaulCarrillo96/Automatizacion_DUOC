package com.automatizacion.config;

import com.microsoft.playwright.*;
import io.cucumber.java.*;

public class LoginHooks {
    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext context;
    public static Page page;

    @Before("@Login")
    public void setUp() {
        playwright = Playwright.create();
        BrowserType.LaunchOptions opts = new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(50);

        browser = playwright.chromium().launch(opts);
        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1366, 768));
        page = context.newPage();
        System.out.println("[LOGIN HOOK] Browser started");
    }

    @After("@Login")
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && page != null) {
            byte[] shot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            scenario.attach(shot, "image/png", "failure");
        }
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        System.out.println("[LOGIN HOOK] Browser closed");
    }
}
