package com.mimo.backend.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

// Esta clase prepara la herramienta para comunicarnos con Salesforce

// Al arrancar, Spring la lee y la ejecuta, como un manual
@Configuration
// Le decimos a Spring que hay una ficha con ese nombre y que tiene que rellenarla, si no no lo haría.
// Además le digo con .class que me refiero a la clase
@EnableConfigurationProperties(SalesforceProperties.class)
public class SalesforceConfig {

    // No tiene campos ni constructor, solo tiene una instrucción

    // Indica que esta instrucción fabrica algo que hay que guardar
    @Bean
    // Este metodo recibe las propiedades automaticamente gracias a SpringBoot
    public RestClient salesforceRestClient(SalesforceProperties properties) {

        // Fabrica la herramienta en tres pasos
        return RestClient.builder()                   // Empieza a montarlo
                .baseUrl(properties.instanceUrl())    // Lee la direccion de mi org
                .build();                             // Termina el montaje
    }

}