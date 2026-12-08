package com.mimo.backend.integration.salesforce;

import com.mimo.backend.integration.salesforce.dto.SalesforceContactRequest;
import com.mimo.backend.integration.salesforce.dto.SalesforceUpsertResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

// Esta es la clase que hace el envío de los datos Contact a Salesforce

@Component
public class SalesforceContactClient {

    private static final String API_VERSION = "v62.0";

    private final RestClient restClient;              // La herramienta para llamar
    private final SalesforceAuthClient authClient;    // La clase que consigue el token

    public SalesforceContactClient(RestClient salesforceRestClient, SalesforceAuthClient authClient) {
        this.restClient = salesforceRestClient;
        this.authClient = authClient;
    }

    public String upsertContact(Long idPersona, SalesforceContactRequest contacto) {

        String token = authClient.obtenerToken();       // Pido el pase de acceso

        SalesforceUpsertResponse respuesta = restClient.patch()                                                                  // Peticion para modificar o completar algo que ya existe, usando el idPostgre
                .uri("/services/data/{version}/sobjects/Contact/Id_Externo_Postgres__c/{id}", API_VERSION, idPersona)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)                                               // En esta línea enseñamos el token
                .contentType(MediaType.APPLICATION_JSON)                                                                         // Le digo el formato en el que lo envio
                .body(contacto)                                                                                                  // Meto los datos en el "sobre". Spring la convierte sola a JSON con los nombres que puse en SalesforceContactRequest
                .retrieve()                                                                                                      // Envio y espero la respuesta
                .body(SalesforceUpsertResponse.class);                                                                           // Le digo que convierta la respuesta en esta ficha

        if (respuesta == null || respuesta.id() == null) {
            throw new IllegalStateException("Salesforce no ha devuelto el Id del Contact");
        }

        // Devuelve el id que le da Salesforce
        return respuesta.id();
    }

}
