package com.automatizacion.steps;

import com.automatizacion.config.LoginHooks;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    // ==== SELECTORES (ajusta según tu HTML) ====
    private static final String LOGIN_LINK_ID = "#consultarClima";  // botón "Inicio Sesión"
    private static final String USER_INPUT    = "#username";         // input id="username"
    private static final String PASS_INPUT    = "#password";         // input id="password"
    private static final String SUBMIT_TEXT   = "Iniciar Sesión";    // texto visible del botón
    // ===========================================

    @Given("I open the home page {string}")
    public void i_open_the_home_page(String homeUrl) throws InterruptedException {
        LoginHooks.page.navigate(homeUrl);
        LoginHooks.page.waitForLoadState();
        Thread.sleep(1500); // ⏱ Espera 1.5 seg para visibilidad en video
        System.out.println("[LOGIN] Opened home: " + homeUrl);
    }

    @When("I open the login modal")
    public void i_open_the_login_modal() throws InterruptedException {
        Page page = LoginHooks.page;
        page.click(LOGIN_LINK_ID);
        page.locator(USER_INPUT).waitFor();
        Thread.sleep(1000); // Espera antes de escribir
        System.out.println("[LOGIN] Modal opened");
    }

    @When("I type username {string} and password {string}")
    public void i_type_username_and_password(String user, String pass) throws InterruptedException {
        Page page = LoginHooks.page;
        page.fill(USER_INPUT, user);
        Thread.sleep(500);
        page.fill(PASS_INPUT, pass);
        Thread.sleep(1000); // Espera después de escribir
        System.out.println("[LOGIN] Filled credentials");
    }

    @When("I submit the login form")
    public void i_submit_the_login_form() throws InterruptedException {
        Page page = LoginHooks.page;
        page.locator("button.btn.btn-primary", new Page.LocatorOptions().setHasText("Iniciar Sesión")).click();
        page.waitForLoadState();
        Thread.sleep(2000); // Espera para ver la transición de página
        System.out.println("[LOGIN] Submitted form");
    }

    @Then("I should be redirected to {string}")
    public void i_should_be_redirected_to(String expectedUrl) throws InterruptedException {
        String current = LoginHooks.page.url();
        Thread.sleep(1500);
        System.out.println("[LOGIN] Current URL after login: " + current);

        assertTrue(current.equals(expectedUrl),
                "Expected URL to be '" + expectedUrl + "', but was: " + current);
    }

    @Then("I should remain on the same page")
    public void i_should_remain_on_the_same_page() throws InterruptedException {
        String current = LoginHooks.page.url();
        Thread.sleep(1500);
        System.out.println("[LOGIN] Current URL after invalid attempt: " + current);

        assertTrue(current.contains("/abogados/login"),
                "Expected to be redirected or remain on /abogados/login but was: " + current);
    }
}
