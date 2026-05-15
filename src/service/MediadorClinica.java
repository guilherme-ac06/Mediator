package service;

import model.Participante;

public interface MediadorClinica {

    void enviarMensagem(String mensagem, Participante remetente);

}