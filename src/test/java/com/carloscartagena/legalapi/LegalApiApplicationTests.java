package com.carloscartagena.legalapi;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Tests de integración para verificar que el contexto de Spring Boot se carga correctamente.
 *
 * @author Carlos Cartagena Álvarez
 */
@SpringBootTest
@ActiveProfiles("test")
class LegalApiApplicationTests {

    @Test
    void contextLoads() {
        // Verifica que el contexto de la aplicación se carga sin errores
    }

}
