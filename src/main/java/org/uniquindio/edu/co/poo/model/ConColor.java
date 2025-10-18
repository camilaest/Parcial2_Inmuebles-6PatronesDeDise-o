package org.uniquindio.edu.co.poo.model;

public class ConColor extends ApartamentoDecorador{

    public ConColor(IApartamento apartamento) {
        super(apartamento);
    }

    public void ejecutarProceso (String  mensaje) {
        super.ejecutarProceso(mensaje);
        System.out.println("El proceso del apartamento con color se inicia  "+ mensaje);
    }
}
