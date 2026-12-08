package com.mimo.backend.integration.salesforce.service;

import com.mimo.backend.model.Solicitante;
import com.mimo.backend.repository.SolicitanteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest     // Arranca la aplicacion entera
@Transactional      // Al terminar Spring deshace todo lo que el test haya cambiado en Postgres, pero no salesforce
public class SalesforceContactServiceTest {

    @Autowired
    private SalesforceContactService service;

    @Autowired
    private SolicitanteRepository solicitanteRepository;

    @Test
    void enviarSolicitante_guardaElIdDeSalesforce() {
        Solicitante solicitante = solicitanteRepository.findById(1L).orElseThrow();
        solicitante.setIdReferenciaSalesforce(null);                                                 // Simula este solicitante aún no se ha enviado

        service.enviarSolicitante(1L);

        // obliga a Hibernate a escribir ya el cambio en Postgres, asi salta el problema dentro de la transaccion
        solicitanteRepository.flush();

        Solicitante despues = solicitanteRepository.findById(1L).orElseThrow();
        assertThat(despues.getIdReferenciaSalesforce()).isNotBlank();
    }

}
