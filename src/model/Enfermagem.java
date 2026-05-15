package model;

import service.MediadorClinica;

public class Enfermagem extends Participante {

    public Enfermagem(MediadorClinica mediador, String nome) {
        super(mediador, nome);
    }

    @Override
    public void receber(String mensagem) {
        System.out.println("Enfermagem recebeu: " + mensagem);
    }
}