package com.automatizacion.steps;

import com.automatizacion.config.RegistroHooks;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.cucumber.java.en.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class EstadoCausaSteps {

    // Selectores del login (modal)
    private static final String LOGIN_LINK_ID = "#consultarClima"; // botón “Inicio Sesión”
    private static final String USER_INPUT    = "#username";
    private static final String PASS_INPUT    = "#password";
    private static final String LOGIN_BTN_TXT = "Iniciar Sesión";

    // Enlace para ir a VistaCliente
    private static final String LINK_VISTA_CLIENTE_BY_HREF = "a[href*='VistaCliente']";

    /* ===================== GIVEN: abrir home ===================== */

    // Acepta tu wording alternativo
    @Given("I open the cause home {string}")
    public void i_open_the_cause_home(String homeUrl) {
        openHome(homeUrl);
    }

    private void openHome(String homeUrl) {
        RegistroHooks.page.navigate(homeUrl);
        RegistroHooks.page.waitForLoadState();
        System.out.println("[ESTADO] Home opened: " + homeUrl);
    }

    /* ===================== GIVEN: login ===================== */



    // Acepta “I login …”
    @Given("I login with {string} and {string}")
    public void i_login_with_and(String email, String password) {
        doLogin(email, password);
    }

    private void doLogin(String email, String password) {
        Page page = RegistroHooks.page;

        // Abrir modal
        page.click(LOGIN_LINK_ID);
        page.locator(USER_INPUT).waitFor(); // asegura que el modal está visible

        // Rellenar
        page.fill(USER_INPUT, email);
        page.fill(PASS_INPUT, password);

        // CLIC **al botón** por rol/nombre (evita strict mode)
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(LOGIN_BTN_TXT)).click();

        // Espera a que termine la navegación/render
        page.waitForLoadState();
        System.out.println("[ESTADO] Login submitted for user: " + email);
    }

    /* ===================== WHEN: ir a vista cliente ===================== */


    // Acepta tu wording alternativo
    @When("I go to clients view")
    public void i_go_to_clients_view() {
        goToClientView();
    }

    private void goToClientView() {
        Page page = RegistroHooks.page;

        try {
            page.click(LINK_VISTA_CLIENTE_BY_HREF);
        } catch (Throwable ignore) {
            // Fallback directo si el link no está clicable por cualquier razón
            page.navigate("http://127.0.0.1:8000/abogados/VistaCliente");
        }

        page.waitForLoadState();
        System.out.println("[ESTADO] Entered client view: " + page.url());
    }

    /* ===================== WHEN: pulsar “Estado de la Causa” ===================== */

    @When("I click on the case status button")
    public void i_click_on_the_case_status_button() throws InterruptedException {
        Page page = RegistroHooks.page;
        page.locator("a.nav-link",
                new Page.LocatorOptions().setHasText("Estado de la Causa")).click();
        page.waitForLoadState();
        Thread.sleep(500); // breve estabilización visual
        System.out.println("[ESTADO] Clicked 'Estado de la Causa' tab");
    }

    /* ===================== THEN: validación de la sección ===================== */

    @Then("I should see the case status section loaded")
    public void i_should_see_the_case_status_section_loaded() throws InterruptedException {
        Page page = RegistroHooks.page;
        Thread.sleep(500);

        boolean headingVisible   = page.isVisible("text=Estado de la Causa");
        boolean emptyMsgVisible  = page.isVisible("text=No hay solicitudes");
        boolean tableVisible     = page.isVisible("table");

        assertTrue(headingVisible && (emptyMsgVisible || tableVisible),
                "Expected 'Estado de la Causa' heading and either empty message or a table.");
        System.out.println("[ESTADO] Section visible and page loaded correctly");
    }
}
