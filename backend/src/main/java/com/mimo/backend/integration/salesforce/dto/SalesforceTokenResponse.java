package com.mimo.backend.integration.salesforce.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// Aqui recojo la respuesta de Salesforce y me quedo solo con el token

@JsonIgnoreProperties(ignoreUnknown = true)               // Ignoro los campos que no he declarado
public record SalesforceTokenResponse(
        @JsonProperty("access_token") String accessToken  // Traduzco lo que me devuelve Salesforce a Java
) {
}