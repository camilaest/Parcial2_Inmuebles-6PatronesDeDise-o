package org.uniquindio.edu.co.poo.model;

public class ApartamentoDecorador implements IApartamento{


    public IApartamento apartamento;

    public ApartamentoDecorador(IApartamento apartamento) {
        this.apartamento = apartamento;
    }

    @Override
    public void ejecutarProceso(String mensaje) {
        apartamento.ejecutarProceso(mensaje);
    }
}
