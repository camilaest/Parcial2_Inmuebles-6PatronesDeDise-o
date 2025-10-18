package org.uniquindio.edu.co.poo.app;

import org.uniquindio.edu.co.poo.model.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //APLICANDO SINGUELTON
        DataBase db = DataBase.getInstance();


        //APLICANDO FACTORY Y BUILDER
        Propiedad propiedad1 = PropiedadFactory.crearPropiedad("Apartamento");
        Propiedad propiedad2 = PropiedadFactory.crearPropiedad("Local");
        Propiedad propiedad3 = PropiedadFactory.crearPropiedad("Finca");


        System.out.println(propiedad1);
        System.out.println(propiedad2);
        System.out.println(propiedad3);


        //APLICANDO DECORATOR Y BUILDER
        IApartamento apartamento = new Apartamento.Builder()
                .ciudad("Bogota")
                .nHabitaciones(3)
                .nPisos(4)
                .precio(5000)
                .piscina(true)
                .build();

        apartamento = new ConColor(apartamento);
        apartamento = new ConSeguro(apartamento);



        apartamento.ejecutarProceso("Se inicia el proceso");


        //APLICANDO ADAPTER
        ApartamentoAntiguoIncompatible apartamentoIncompatible = new ApartamentoAntiguoIncompatible();
        IApartamento apartamentoAdaptada = new ApartamentoAdapter(apartamentoIncompatible);
        apartamentoAdaptada.ejecutarProceso("El proceso se incio exitosamente ");


        //APLICANDO FACADE
        ApartaEstudio apartaEstudio = new ApartaEstudio();
        apartaEstudio.iniciarProcesoPropiedad();




    }
}