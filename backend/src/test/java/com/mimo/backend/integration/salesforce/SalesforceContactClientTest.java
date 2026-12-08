package com.mimo.backend.integration.salesforce;

import com.mimo.backend.config.SalesforceConfig;
import com.mimo.backend.integration.salesforce.dto.SalesforceContactRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

// Arranca una versión mini de mi aplicación, con solo las dos clases que le indico
@SpringBootTest(classes = {SalesforceConfig.class, SalesforceAuthClient.class, SalesforceContactClient.class})
public class SalesforceContactClientTest {

    // Spring rellena la variable el solo, sin tener que pasarla
    @Autowired
    private SalesforceContactClient salesforceContactClient;

    // Creamos una nueva ficha
    @Test
    void upsertContact_creaOActualizaElContacto() {
        SalesforceContactRequest contacto = new SalesforceContactRequest(
                "Prueba",                    // FirstName
                "Test Mimo",                 // LastName
                "prueba.mimo@example.com",   // Email
                LocalDate.of(1995, 4, 23),   // Birthdate
                "00000000T",                 // DNI__c
                "600000000",                 // Phone
                null,                        // OtherPhone
                "Calle Falsa 123",           // MailingStreet
                "28001",                     // MailingPostalCode
                "Madrid",                    // MailingCity
                "Madrid",                         // MailingState
                "Spain",                         // MailingCountry
                "Estudiante",                              // Situacion_laboral__c
                "Piso_con_exterior",                       // Tipo_de_vivienda__c
                "De 4 a 8 horas",                          // Horas_solo_al_dia__c
                "A menos de 10 min andando",               // Zonas_verdes_cerca__c
                "Ninguno",                                 // Otros_animales__c
                "Solo si es leve",                         // Acepta_enfermedad__c
                "Régimen de vivienda: alquiler\nPermiten animales: si\nMotivo de adopción: Prueba del test"  // Respuestas_completas_del_cuestionario__c
        );

        // Le enviamos el contacto de verdad a Salesforce y guardamos lo que devuelve
        String idSalesforce = salesforceContactClient.upsertContact(999999L, contacto);

        // Comprobamos que ha llegado y que no esta vacio
        assertThat(idSalesforce).isNotBlank();
    }

}
