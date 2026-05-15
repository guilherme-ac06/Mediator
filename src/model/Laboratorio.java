package model;

import service.MediadorClinica;

public class Laboratorio extends Participante {

    public Laboratorio(MediadorClinica mediador, String nome) {
        super(mediador, nome);
    }

    @Override
    public void receber(String mensagem) {
        System.out.println("Laboratório recebeu: " + mensagem);
    }
}