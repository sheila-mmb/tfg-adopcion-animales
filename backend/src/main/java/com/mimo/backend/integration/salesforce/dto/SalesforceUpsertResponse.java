package com.mimo.backend.integration.salesforce.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Aqui recojo la respuesta de Salesforce y me quedo solo con dos campos

@JsonIgnoreProperties(ignoreUnknown = true)         // Ignoro los campos que no he declarado
public record SalesforceUpsertResponse(
        String id,                                  // Es el id de Salesforce del objeto
        Boolean created                             // Nos dice si se ha creado o actualizado
) {
}