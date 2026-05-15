package model;

import service.MediadorClinica;

public class Paciente extends Participante {

    public Paciente(MediadorClinica mediador, String nome) {
        super(mediador, nome);
    }

    @Override
    public void receber(String mensagem) {
        System.out.println("Paciente recebeu: " + mensagem);
    }
}