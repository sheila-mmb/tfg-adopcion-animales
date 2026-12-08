package com.mimo.backend.integration.salesforce.mapper;

import java.util.Map;

public class ProvinciasEspana {

    // Hago una lista de pares. Esta lista es una sola para toda la app
    private static final Map<String, String> INTEGRATION_VALUES = Map.ofEntries(
            Map.entry("Álava", "Álava"),
            Map.entry("Albacete", "Albacete"),
            Map.entry("Alicante", "Alicante"),
            Map.entry("Almería", "Almería"),
            Map.entry("Asturias", "Asturias"),
            Map.entry("Ávila", "Ávila"),
            Map.entry("Badajoz", "Badajoz"),
            Map.entry("Baleares", "Baleares"),
            Map.entry("Barcelona", "Barcelona"),
            Map.entry("Burgos", "Burgos"),
            Map.entry("Cáceres", "Cáceres"),
            Map.entry("Cádiz", "Cádiz"),
            Map.entry("Cantabria", "Cantabria"),
            Map.entry("Castellón", "Castellón"),
            Map.entry("Ceuta", "Ceuta"),
            Map.entry("Ciudad Real", "Ciudad Real"),
            Map.entry("Córdoba", "Córdoba"),
            Map.entry("A Coruña", "A Coruña"),
            Map.entry("Cuenca", "Cuenca"),
            Map.entry("Girona", "Girona"),
            Map.entry("Granada", "Granada"),
            Map.entry("Guadalajara", "Guadalajara"),
            Map.entry("Guipúzcoa", "Guipúzcoa"),
            Map.entry("Huelva", "Huelva"),
            Map.entry("Huesca", "Huesca"),
            Map.entry("Jaén", "Jaén"),
            Map.entry("La Rioja", "La Rioja"),
            Map.entry("Las Palmas", "Las Palmas"),
            Map.entry("León", "León"),
            Map.entry("Lleida", "Lleida"),
            Map.entry("Lugo", "Lugo"),
            Map.entry("Madrid", "Madrid"),
            Map.entry("Málaga", "Málaga"),
            Map.entry("Melilla", "Melilla"),
            Map.entry("Murcia", "Murcia"),
            Map.entry("Navarra", "Navarra"),
            Map.entry("Ourense", "Ourense"),
            Map.entry("Palencia", "Palencia"),
            Map.entry("Pontevedra", "Pontevedra"),
            Map.entry("Salamanca", "Salamanca"),
            Map.entry("Santa Cruz de Tenerife", "Santa Cruz de Tenerife"),
            Map.entry("Segovia", "Segovia"),
            Map.entry("Sevilla", "Sevilla"),
            Map.entry("Soria", "Soria"),
            Map.entry("Tarragona", "Tarragona"),
            Map.entry("Teruel", "Teruel"),
            Map.entry("Toledo", "Toledo"),
            Map.entry("Valencia", "Valencia"),
            Map.entry("Valladolid", "Valladolid"),
            Map.entry("Vizcaya", "Vizcaya"),
            Map.entry("Zamora", "Zamora"),
            Map.entry("Zaragoza", "Zaragoza")
    );


    // La creamos nosotros en privado para que no se cree publica
    private ProvinciasEspana() {
    }

    public static String integrationValue(String provincia) {

        String valor = INTEGRATION_VALUES.get(provincia);

        if (valor == null) {
            throw new IllegalArgumentException("Provincia sin Integration Value conocido: " + provincia);
        }

        return valor;
    }

}
