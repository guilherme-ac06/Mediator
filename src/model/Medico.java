package model;

import service.MediadorClinica;

public class Medico extends Participante {

    public Medico(MediadorClinica mediador, String nome) {
        super(mediador, nome);
    }

    @Override
    public void receber(String mensagem) {
        System.out.println("Médico recebeu: " + mensagem);
    }
}