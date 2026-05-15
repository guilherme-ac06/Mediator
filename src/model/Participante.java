package model;

import service.MediadorClinica;

public abstract class Participante {

    protected MediadorClinica mediador;
    protected String nome;

    public Participante(MediadorClinica mediador, String nome) {
        this.mediador = mediador;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void enviar(String mensagem) {
        System.out.println(nome + " envia: " + mensagem);

        mediador.enviarMensagem(mensagem, this);
    }

    public abstract void receber(String mensagem);
}