package com.mimo.backend.integration.salesforce.service;

import com.mimo.backend.integration.salesforce.SalesforceContactClient;
import com.mimo.backend.integration.salesforce.mapper.SalesforceContactMapper;
import com.mimo.backend.repository.SolicitanteRepository;
import com.mimo.backend.integration.salesforce.dto.SalesforceContactRequest;
import com.mimo.backend.model.Solicitante;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class SalesforceContactService {

    private final SolicitanteRepository solicitanteRepository;      // Leer y guardar Postgres
    private final SalesforceContactMapper mapper;                   // Traducir Postgres a Salesforce
    private final SalesforceContactClient client;                   // Enviar ficha a Salesforce

    public SalesforceContactService(SolicitanteRepository solicitanteRepository, SalesforceContactMapper mapper, SalesforceContactClient client) {
        this.solicitanteRepository = solicitanteRepository;
        this.mapper = mapper;
        this.client = client;
    }

    // Significa que abra una conexión con Postgre y la mantenga abierta durante todo el metodo
    @Transactional
    public void enviarSolicitante(Long idSolicitante) {

        // Buscamos el solicitante en Postgres
        Solicitante solicitante = solicitanteRepository.findById(idSolicitante)
                .orElseThrow(() -> new IllegalArgumentException("No existe el solicitante " + idSolicitante));

        // Le damos el solicitante al mapper y nos devuelve la ficha traducida
        SalesforceContactRequest ficha = mapper.toContactRequest(solicitante);

        // Se lo envio a Salesforce y nos devuelve su id de Salesforce
        String idSalesforce = client.upsertContact(idSolicitante, ficha);

        // Apunto el id de Salesforce en el solicitante
        solicitante.setIdReferenciaSalesforce(idSalesforce);
    }

    // Al salir del metodo, Spring compara el solicitante con cómo estaba al leerlo, ve que
    // el id de Salesforce cambió y lo guarda solo.
    //Si algo falla antes no se guarda nada.
}
