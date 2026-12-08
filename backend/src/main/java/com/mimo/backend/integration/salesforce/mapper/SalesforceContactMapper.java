package com.mimo.backend.integration.salesforce.mapper;

import com.mimo.backend.integration.salesforce.dto.SalesforceContactRequest;
import com.mimo.backend.model.Cuestionario;
import com.mimo.backend.model.Direccion;
import com.mimo.backend.model.Persona;
import com.mimo.backend.model.Solicitante;
import com.mimo.backend.model.enums.*;
import org.springframework.stereotype.Component;


// Creamos la clase al arrancar
@Component
public class SalesforceContactMapper {

    // Recibimos el solicitante entero y devolvemos la ficha rellena.
    public SalesforceContactRequest toContactRequest(Solicitante solicitante) {

        // Los datos de Contact están divididos en tres sitios
        Persona persona = solicitante.getPersona();
        Direccion direccion = solicitante.getDireccion();

        Cuestionario cuestionario = solicitante.getCuestionario();

        // IMPORTANTE. Los argumentos van en el mismo orden que los campos de la ficha.
        return new SalesforceContactRequest(
                persona.getNombre(),
                unirApellidos(persona.getApellido1(), persona.getApellido2()),
                persona.getEmail(),
                persona.getFechaNacimiento(),
                solicitante.getDni(),
                solicitante.getTelefono1(),
                solicitante.getTelefono2(),
                direccion.getCalle() + " " + direccion.getNumero(),
                direccion.getCodigoPostal(),
                direccion.getPoblacion(),
                ProvinciasEspana.integrationValue(direccion.getProvincia()),
                "Spain",
                traducirSituacionLaboral(solicitante.getSituacionLaboral()),
                traducirTipoVivienda(cuestionario.getTipoVivienda()),
                traducirHorasSolo(cuestionario.getHorasSolo()),
                traducirZonasVerdes(cuestionario.getCercaZonasVerdes()),
                traducirOtrosAnimales(cuestionario.getTieneOtrosAnimales()),
                traducirAceptaEnfermedad(cuestionario.getAceptaAnimalEnfermedad()),
                construirRespuestasCompletas(cuestionario)
        );

    }

    private String unirApellidos(String apellido1, String apellido2) {
        if (apellido2 == null || apellido2.isBlank()) {
            return apellido1;
        }
        return apellido1 + " " + apellido2;
    }


    private String traducirSituacionLaboral(SituacionLaboral valor) {
        return switch (valor) {
            case ESTUDIANTE -> "Estudiante";
            case FUNCIONARIO_PUBLICO -> "Funcionario público";
            case ASALARIADO -> "Asalariado";
            case AUTONOMO -> "Autónomo";
            case EMPRESARIO -> "Empresario";
            case DESEMPLEADO -> "Desempleado";
        };
    }

    private String traducirTipoVivienda(TipoVivienda valor){
        return switch (valor) {
            case PISO_SIN_EXTERIOR -> "Piso_sin_exterior";
            case PISO_CON_EXTERIOR -> "Piso_con_exterior";
            case CHALET_SIN_JARDIN -> "Chalet_sin_jardin";
            case CHALET_CON_JARDIN -> "Chalet_con_jardin";
            case FINCA_PARCELA -> "Finca_o_parcela";
        };
    }

    private String traducirHorasSolo(HorasSolo valor) {
        return switch (valor) {
            case MENOS_DE_4 -> "Menos de 4 horas";
            case DE_4_A_8 -> "De 4 a 8 horas";
            case DE_8_A_12 -> "De 8 a 12 horas";
            case MAS_DE_12 -> "Más de 12 horas";
        };
    }

    private String traducirZonasVerdes(CercaZonasVerdes valor) {
        return switch (valor) {
            case MENOS_DE_10_MIN_ANDANDO -> "A menos de 10 min andando";
            case MAS_DE_10_MIN_ANDANDO -> "A más de 10 min andando";
            case NO_HAY_ZONAS_VERDES -> "No hay zonas verdes";
        };
    }

    private String traducirOtrosAnimales(TieneOtrosAnimales valor) {
        return switch (valor) {
            case NINGUNO -> "Ninguno";
            case UNO_O_DOS -> "Uno o dos";
            case TRES_O_MAS -> "Tres o más";
        };
    }

    private String traducirAceptaEnfermedad(AceptaAnimalEnfermedad valor) {
        return switch (valor) {
            case SI_CUALQUIERA -> "Sí, cualquiera";
            case SOLO_LEVE -> "Solo si es leve";
            case NO -> "No";
        };
    }

    private String linea(String pregunta, Enum<?> respuesta) {
        return pregunta + ": " + respuesta.name().replace('_', ' ').toLowerCase();
    }

    private String construirRespuestasCompletas(Cuestionario c) {
        return String.join("\n",
                linea("Régimen de vivienda", c.getRegimenVivienda()),
                linea("Permiten animales", c.getPermitenAnimales()),
                linea("Vallado del jardín", c.getValladoJardin()),
                linea("Cambio de vivienda", c.getCambioVivienda()),
                linea("Destino si hay mudanza", c.getDestinoMudanza()),
                linea("Convivencia", c.getConvivencia()),
                linea("Convivientes de acuerdo", c.getConvivientesDeAcuerdo()),
                linea("Niños con animales", c.getNinosConAnimales()),
                linea("Alergias en casa", c.getAlergiasEnCasa()),
                linea("Estilo de vida", c.getEstiloVida()),
                linea("Plan de viajes", c.getPlanViajes()),
                linea("Ausencia larga", c.getAusenciaLarga()),
                linea("Primer animal", c.getPrimerAnimal()),
                linea("Perro con gatos", c.getPerroConGatos()),
                linea("Gato con perros", c.getGatoConPerros()),
                linea("Puede mantenerlo", c.getPuedeMantenerlo()),
                linea("Gasto imprevisto", c.getGastoImprevisto()),
                linea("Acepta seguimiento", c.getAceptaSeguimiento()),
                linea("Castración", c.getCastracion()),
                linea("Finalidad", c.getFinalidad()),
                linea("Conciencia de cachorro", c.getConcienciaCachorro()),
                linea("Arañazos del gato", c.getAranazosGato()),
                linea("Protección de ventanas", c.getProteccionVentanas()),
                "Motivo de adopción: " + c.getMotivoAdopcion()
        );
    }

}
