package org.uniquindio.edu.co.poo.model;

public class PropiedadFactory {

    public static Propiedad crearPropiedad(String tipo){
        switch (tipo.toLowerCase()) {
            case "apartamento":
                return new Apartamento.Builder()
                        .ciudad("Armenia")
                        .nHabitaciones(2)
                        .nPisos(8)
                        .piscina(true)
                        .build();

            case "local":
                return new Local.Builder()
                        .ciudad("Cartagena")
                        .nHabitaciones(4)
                        .nPisos(7)
                        .build();

            case "finca":
                return new Finca.Builder()
                        .ciudad("Medellin")
                        .nHabitaciones(4)
                        .nPisos(7)

                        .build();


            default:
                throw new IllegalArgumentException("Tipo de propiedad no válido: " + tipo);
        }
    }

}
