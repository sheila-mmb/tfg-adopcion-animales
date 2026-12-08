package com.mimo.backend.integration.salesforce.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

// Esta ficha lleva los datos que enviamos

@JsonInclude(JsonInclude.Include.NON_NULL)                              // Afecta a todos, dice que si una casilla esta vacía, no se envia
public record SalesforceContactRequest(
        @JsonProperty("FirstName") String firstName,                    // Traducimos de java a Salesforce
        @JsonProperty("LastName") String lastName,
        @JsonProperty("Email") String email,
        @JsonProperty("Birthdate") LocalDate birthdate,                 // AAAA-MM-DD
        @JsonProperty("DNI__c") String dni,
        @JsonProperty("Phone") String phone,
        @JsonProperty("OtherPhone") String otherPhone,
        @JsonProperty("MailingStreet") String mailingStreet,
        @JsonProperty("MailingPostalCode") String mailingPostalCode,
        @JsonProperty("MailingCity") String mailingCity,
        @JsonProperty("MailingState") String mailingState,
        @JsonProperty("MailingCountry") String mailingCountry,
        @JsonProperty("Situacion_laboral__c") String situacionLaboral,
        @JsonProperty("Tipo_de_vivienda__c") String tipoVivienda,
        @JsonProperty("Horas_solo_al_dia__c") String horasSolo,
        @JsonProperty("Zonas_verdes_cerca__c") String zonasVerdesCerca,
        @JsonProperty("Otros_animales__c") String otrosAnimales,
        @JsonProperty("Acepta_enfermedad__c") String aceptaEnfermedad,
        @JsonProperty("Respuestas_completas_del_cuestionario__c") String respuestasCompletas
) {
}