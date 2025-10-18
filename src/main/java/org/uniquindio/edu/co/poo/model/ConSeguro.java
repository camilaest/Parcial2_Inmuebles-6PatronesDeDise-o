package org.uniquindio.edu.co.poo.model;

public class ConSeguro extends ApartamentoDecorador{


    public ConSeguro(IApartamento apartamento) {
        super(apartamento);
    }

    public void ejecutarProceso (String  mensaje) {
        super.ejecutarProceso(mensaje);
        System.out.println("El proceso del apartamento con seguro se inicia  "+ mensaje);
    }
}
