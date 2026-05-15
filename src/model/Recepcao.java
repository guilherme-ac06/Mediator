package model;

import service.MediadorClinica;

public class Recepcao extends Participante {

    public Recepcao(MediadorClinica mediador, String nome) {
        super(mediador, nome);
    }

    @Override
    public void receber(String mensagem) {
        System.out.println("Recepção recebeu: " + mensagem);
    }
}