
package com.securebank.controller;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class HomeControllerTest {

    private final HomeController controller =
            new HomeController();

    @Test
    void shouldReturnApplicationName() {
        Map<String, String> response = controller.home();

        assertEquals("SecureBank", response.get("application"));
    }

    @Test
    void shouldReturnRunningStatus() {
        Map<String, String> response = controller.home();

        assertEquals("running", response.get("status"));
    }

    @Test
    void shouldReturnApplicationVersion() {
        Map<String, String> response = controller.home();

        assertEquals("0.1.0", response.get("version"));
    }

    @Test
    void shouldReturnSimulationEnvironment() {
        Map<String, String> response = controller.home();

        assertEquals("Banking Simulation",
                response.get("environment"));
    }

    @Test
    void shouldReturnWelcomeMessage() {
        Map<String, String> response = controller.home();

        assertNotNull(response.get("message"));
        assertEquals("Welcome to SecureBank API",
                response.get("message"));
    }
}
