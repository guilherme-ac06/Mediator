package service;

import model.*;

public class CentralAtendimentoClinica implements MediadorClinica {

    private Recepcao recepcao;
    private Medico medico;
    private Enfermagem enfermagem;
    private Laboratorio laboratorio;
    private Paciente paciente;

    public void setRecepcao(Recepcao recepcao) {
        this.recepcao = recepcao;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public void setEnfermagem(Enfermagem enfermagem) {
        this.enfermagem = enfermagem;
    }

    public void setLaboratorio(Laboratorio laboratorio) {
        this.laboratorio = laboratorio;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    @Override
    public void enviarMensagem(String mensagem, Participante remetente) {

        System.out.println("Central processando mensagem...");

        if (remetente instanceof Paciente) {

            recepcao.receber("Paciente chegou para atendimento.\n");

        } else if (remetente instanceof Recepcao) {

            medico.receber("Paciente encaminhado ao médico.\n");

        } else if (remetente instanceof Medico) {

            laboratorio.receber("Solicitação de exame do paciente.\n");

        } else if (remetente instanceof Laboratorio) {

            enfermagem.receber("Resultado do exame disponível.\n");

        } else if (remetente instanceof Enfermagem) {

            recepcao.receber("Paciente preparado para finalizar atendimento.\n");
        }
    }
}