package app;

import service.CentralAtendimentoClinica;
import model.*;

public class Main {

    public static void main(String[] args) {

        CentralAtendimentoClinica central = new CentralAtendimentoClinica();

        Recepcao recepcao = new Recepcao(central, "Recepção");
        Medico medico = new Medico(central, "Dr. João");
        Enfermagem enfermagem = new Enfermagem(central, "Enfermagem");
        Laboratorio laboratorio = new Laboratorio(central, "Laboratório");
        Paciente paciente = new Paciente(central, "Carlos");

        central.setRecepcao(recepcao);
        central.setMedico(medico);
        central.setEnfermagem(enfermagem);
        central.setLaboratorio(laboratorio);
        central.setPaciente(paciente);

        paciente.enviar("Cheguei para consulta.");

        recepcao.enviar("Iniciando atendimento.");

        medico.enviar("Solicitando exame.");

        laboratorio.enviar("Exame concluído.");

        enfermagem.enviar("Paciente pronto.");
    }
}