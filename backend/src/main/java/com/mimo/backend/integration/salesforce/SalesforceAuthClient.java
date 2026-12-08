package com.mimo.backend.integration.salesforce;

import com.mimo.backend.config.SalesforceProperties;
import com.mimo.backend.integration.salesforce.dto.SalesforceTokenResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

// Esta clase se encarga de hablar con Salesforce para conseguir el token

@Component
public class SalesforceAuthClient {

    // La herramienta que sabe la dirección de mi org
    private final RestClient restClient;
    // La ficha con los datos de Salesforce
    private final SalesforceProperties properties;

    // Coincide con el nombre del metodo @Bean de SalesforceConfig. Hoy solo hay un RestClient, pero el día que haya más de uno, Spring sabrá cuál darle gracias al nombre.
    public SalesforceAuthClient(RestClient salesforceRestClient, SalesforceProperties properties) {
        this.restClient = salesforceRestClient;
        this.properties = properties;
    }

    public String obtenerToken() {

        // Es una lista de pares. Se llama "multi" porque un mismo nombre podría tener varios valores, aunque aquí no pasa
        MultiValueMap<String, String> cuerpo = new LinkedMultiValueMap<>();
        //Aqui le decimos que tipo de pase queremos
        cuerpo.add("grant_type", "client_credentials");
        cuerpo.add("client_id", properties.clientId());
        cuerpo.add("client_secret", properties.clientSecret());

        // Es nuestro metodo POST
        SalesforceTokenResponse respuesta = restClient.post()          // Con la herramienta, le indicamos que vamos a enviar datos
                .uri("/services/oauth2/token")                     // Solo ponemos la parte final porque se une sola con la de SalesforceCofig
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)    // Le indicamos el formato de los datos (un formulario)
                .body(cuerpo)                                          // Metemos los datos en "el sobre"
                .retrieve()                                            // Enviamos y esperamos la respuesta
                .body(SalesforceTokenResponse.class);                  // Le decimos de que forma queremos recibir la respuesta, asi que lo convierte en un objeto SalesforceTokenResponse

        if (respuesta == null || respuesta.accessToken() == null) {
            throw new IllegalStateException("Salesforce no ha devuelto un token de acceso");
        }
        return respuesta.accessToken();
    }

}
