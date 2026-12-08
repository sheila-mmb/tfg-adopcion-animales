package com.mimo.backend.integration.salesforce;

import com.mimo.backend.config.SalesforceConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

// Arranca una versión mini de mi aplicación, con solo las dos clases que le indico
@SpringBootTest(classes = {SalesforceConfig.class, SalesforceAuthClient.class})
class SalesforceAuthClientTest {

    // Spring rellena la variable el solo, sin tener que pasarla
    @Autowired
    private SalesforceAuthClient salesforceAuthClient;

    // Marca el metodo como una prueba
    @Test
    void obtenerToken_devuelveUnTokenNoVacio() {
        String token = salesforceAuthClient.obtenerToken();

        // Afirma que este token, no esta vacio
        assertThat(token).isNotBlank();
    }

}
