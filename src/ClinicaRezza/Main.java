package ClinicaRezza;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Clinica clinica = new Clinica();

        System.out.println("=========================================");
        System.out.println("1. CADASTRO DE PACIENTES E PROFISSIONAIS");
        System.out.println("=========================================");

        Paciente p1 = new Paciente(1, "Carlos Eduardo", "111.222.333-44", "(62) 99111-2222", "15/03/1992");
        Paciente p2 = new Paciente(2, "Mariana Silva", "555.666.777-88", "(62) 99333-4444", "22/08/1988");

        Enfermeiro enf1 = new Enfermeiro(1, "Fernanda Costa", "999.888.777-66", "(62) 99555-6666", "ENF-101", "Matutino", "COREN-GO 12345");
        Medico med1 = new Medico(2, "Dr. Roberto Alves", "444.333.222-11", "(62) 99777-8888", "MED-202", "Vespertino", "CRM-GO 9876", "Clínica Geral");

        clinica.cadastrarPaciente(p1);
        clinica.cadastrarPaciente(p2);
        clinica.cadastrarProfissional(enf1);
        clinica.cadastrarProfissional(med1);

        // Demonstra o polimorfismo (cada subclasse executa seu próprio exibirDados)
        clinica.listarPacientes();
        clinica.listarProfissionais();

        System.out.println("\n=========================================");
        System.out.println("2. AGENDAMENTO E TESTE DE CONFLITO");
        System.out.println("=========================================");

        LocalDateTime horario1 = LocalDateTime.of(2026, 12, 10, 14, 0);
        LocalDateTime horario2 = LocalDateTime.of(2026, 12, 10, 15, 30);

        Consulta c1 = new Consulta(1, p1, med1, horario1);
        Consulta c2 = new Consulta(2, p2, enf1, horario2);
        // Tentativa de conflito: mesmo médico (med1) no mesmo horário da c1
        Consulta c3Conflito = new Consulta(3, p2, med1, horario1);

        clinica.agendarConsulta(c1);
        clinica.agendarConsulta(c2);
        clinica.agendarConsulta(c3Conflito); // Deve bloquear!

        System.out.println("\n=========================================");
        System.out.println("3. REMARCAÇÃO, CANCELAMENTO E INVARIANTES");
        System.out.println("=========================================");

        // Remarca a consulta 2 para as 16:00
        clinica.remarcarConsulta(2, LocalDateTime.of(2026, 12, 10, 16, 0));

        // Cancela a consulta 2
        clinica.cancelarConsulta(2);

        // Tenta remarcar a consulta 2 já cancelada (prova a invariante de domínio!)
        clinica.remarcarConsulta(2, LocalDateTime.of(2026, 12, 11, 10, 0));

        System.out.println("\n=========================================");
        System.out.println("4. ATENDIMENTO E GERAÇÃO DE PRONTUÁRIO");
        System.out.println("=========================================");

        // Realiza o atendimento da consulta 1
        clinica.registrarAtendimento(
            1, 
            101, 
            "Paciente chegou no horário, pressão arterial 12x8.", 
            501, 
            "Dor de cabeça leve e cansaço", 
            "Estresse e desidratação leve", 
            "Dipirona 500mg se dor e ingestão de 2L de água/dia"
        );

        // Tenta cancelar a consulta 1 depois de já realizada (prova a invariante de domínio!)
        clinica.cancelarConsulta(1);

        System.out.println("\n=========================================");
        System.out.println("5. RELATÓRIO FINAL E HISTÓRICO DO PACIENTE");
        System.out.println("=========================================");

        clinica.listarConsultas();

        System.out.println("\n--- Prontuários de " + p1.getNome() + " ---");
        p1.consultarHistorico();
    }
}