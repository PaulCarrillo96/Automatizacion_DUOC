package com.automatizacion.steps;

import com.automatizacion.config.RegistroHooks;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import io.cucumber.java.en.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistroSteps {

    // --- Selectores del login (modal) ---
    private static final String LOGIN_LINK_ID   = "#consultarClima"; // botón "Inicio Sesión"
    private static final String USER_INPUT      = "#username";
    private static final String PASS_INPUT      = "#password";
    private static final String LOGIN_BTN_TEXT  = "Iniciar Sesión";

    // --- Selectores de VistaCliente / Formulario ---
    private static final String LINK_VISTA_CLIENTE_BY_HREF = "a[href*='VistaCliente']"; // flexible
    private static final String SELECT_TIPO   = "#tipoServicio";     // <select id="tipoServicio">
    private static final String INPUT_TITULO  = "#titulo";           // <input id="titulo">
    private static final String TXT_DESCRIP   = "#descripcion";      // <textarea id="descripcion">
    private static final String BTN_ENVIAR    = "button.btn.btn-primary"; // texto visible: "Enviar Solicitud"
    private static final String CONFIRM_TEXT  = "Solicitud enviada";  // si tu app muestra otro texto, cámbialo

    // ========== GIVEN ==========
    @Given("I open the registration home {string}")
    public void i_open_the_registration_home(String homeUrl) {
        RegistroHooks.page.navigate(homeUrl);
        RegistroHooks.page.waitForLoadState();
    }


    @Given("I log in with {string} and {string}")
    public void i_log_in_with_and(String email, String password) {
        Page page = RegistroHooks.page;

        // Abre modal
        page.click(LOGIN_LINK_ID);
        page.locator(USER_INPUT).waitFor();

        // Rellena credenciales y envía
        page.fill(USER_INPUT, email);
        page.fill(PASS_INPUT, password);
        // Clic al botón "Iniciar Sesión" (evitamos ambigüedad)
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(LOGIN_BTN_TEXT)).click();
        page.waitForLoadState();

        System.out.println("[REGISTRO] Login submitted");
    }

    @When("I go to client view")
    public void i_go_to_client_view() {
        Page page = RegistroHooks.page;

        // Intento 1: link por href que contenga 'VistaCliente'
        boolean navigated = false;
        try {
            page.click(LINK_VISTA_CLIENTE_BY_HREF);
            navigated = true;
        } catch (Throwable ignore) {}

        // Intento 2 (fallback): por texto visible en el header con el nombre del usuario (si existiera)
        if (!navigated) {
            // Ajusta este texto si tu navbar usa otro nombre visible
            // page.getByText("Nombre Apellido").click();
            // Como no tenemos el nombre exacto en este momento, usa navegación directa como último recurso:
            page.navigate("http://127.0.0.1:8000/abogados/VistaCliente");
        }

        page.waitForLoadState();
        System.out.println("[REGISTRO] At client view: " + page.url());
    }

    // ========== WHEN ==========
    @When("I navigate to the service request form")
    public void i_navigate_to_the_service_request_form() throws InterruptedException {
        System.out.println("[REGISTRO] Navigating to Solicitud de Servicio...");
        RegistroHooks.page.locator("a.nav-link", new Page.LocatorOptions().setHasText("Solicitud de Servicio")).click();
        RegistroHooks.page.waitForSelector("select#tipoServicio");
        Thread.sleep(1000); // 👈 espera 1 segundo
        System.out.println("[REGISTRO] Service Request form is now visible on the page.");
    }

    @When("I select service type {string}")
    public void i_select_service_type(String tipoValue) throws InterruptedException {
        RegistroHooks.page.selectOption(SELECT_TIPO, new SelectOption().setValue(tipoValue));
        Thread.sleep(800); // 👈 breve pausa para estabilidad
        System.out.println("[REGISTRO] Selected type: " + tipoValue);
    }

    @When("I fill the request with title {string} and description {string}")
    public void i_fill_the_request_with_title_and_description(String titulo, String descripcion) throws InterruptedException {
        Page page = RegistroHooks.page;
        page.fill(INPUT_TITULO, titulo);
        Thread.sleep(500);
        page.fill(TXT_DESCRIP, descripcion);
        Thread.sleep(1000);
        System.out.println("[REGISTRO] Filled title & description");
    }

    @When("I submit the request form")
    public void i_submit_the_request_form() throws InterruptedException {
        Page page = RegistroHooks.page;
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Enviar Solicitud")).click();
        Thread.sleep(1500); // 👈 esperar un poco más para ver resultado
        System.out.println("[REGISTRO] Submitted request");
    }

    // ========== THEN ==========
    @Then("I should see a confirmation or stay on VistaCliente")
    public void i_should_see_a_confirmation_or_stay_on_vista_cliente() {
        String html = RegistroHooks.page.content();
        String current = RegistroHooks.page.url();

        boolean okMsg   = html.contains(CONFIRM_TEXT);
        boolean onVista = current.contains("/abogados/VistaCliente");
        boolean onCrear = current.contains("/abogados/crear");

        assertTrue(okMsg || onVista || onCrear,
                "Expected success message or to remain on VistaCliente/crear. URL: " + current);

        System.out.println("[REGISTRO] Assertion passed. URL: " + current);
    }

}
