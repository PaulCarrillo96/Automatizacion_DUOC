package com.automatizacion.config;

import com.microsoft.playwright.*;
import io.cucumber.java.*;

public class RegistroHooks {
    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext context;
    public static Page page;

    @Before
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(50)
        );
        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1366, 768));
        page = context.newPage();
        page.setDefaultTimeout(10_000);
        page.setDefaultNavigationTimeout(15_000);
        System.out.println("[REGISTRO HOOK] Browser started");
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed() && page != null) {
                byte[] shot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
                scenario.attach(shot, "image/png", "failure");
            }
        } finally {
            if (context != null) context.close();
            if (browser != null) browser.close();
            if (playwright != null) playwright.close();
            System.out.println("[REGISTRO HOOK] Browser closed");
        }
    }
}
