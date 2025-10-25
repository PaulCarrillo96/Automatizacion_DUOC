package com.automatizacion.steps;

import com.automatizacion.config.TestHooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class StepDefinitions {

    @Given("the environment is set up")
    public void the_environment_is_set_up() {
        // En esta versión ya no necesitamos esperar el servidor manualmente.
        // Playwright se inicializa y navega en TestHooks.setUp().
        System.out.println("[STEP] Environment setup completed.");
    }

    @When("I run the project")
    public void i_run_the_project() {
        // Abrimos la página principal explícitamente (por seguridad)
        TestHooks.page.navigate(TestHooks.BASE_URL);
        System.out.println("[STEP] Navigated to base URL → " + TestHooks.BASE_URL);
    }

    @Then("I should see a success state")
    public void i_should_see_a_success_state() {
        // Verificamos que el título de la página se haya cargado correctamente
        String title = TestHooks.page.title();
        System.out.println("[STEP] Page title = " + title);
        assertTrue(title != null && !title.isEmpty(), "The page loaded successfully.");
    }
}
