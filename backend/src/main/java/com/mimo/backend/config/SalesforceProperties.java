package com.mimo.backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

// Esta clase guarda la informacion para conectarme a Salesforce
// La rellena Spring Boot solo al arrancar, copiándola del archivo de propiedades


// Indica que esta clase se rellena con los datos del archivo de propiedades, los que empiecen por salesforce.
@ConfigurationProperties(prefix = "salesforce")
public record SalesforceProperties(
        String instanceUrl,
        String clientId,
        String clientSecret
) { }

// record es una forma corta de crear una clase que solo guarda datos y no cambia.
// Los tres campos se llaman igual que las líneas del archivo, pero escritos de otra forma.
// Son final asi que una vez asignados no pueden cambiar