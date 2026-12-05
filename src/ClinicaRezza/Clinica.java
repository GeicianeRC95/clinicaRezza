package ClinicaRezza;

import java.util.ArrayList;
import java.util.List;

public class Clinica {
    private List<Paciente> pacientes;
    private List<Profissional> profissionais;
    private List<Consulta> consultas; // Lista que o Maicon vai manipular

    public Clinica() {
        this.pacientes = new ArrayList<>();
        this.profissionais = new ArrayList<>();
        this.consultas = new ArrayList<>();
    }

    // =========================================================================
    // MÉTODOS DE GESTÃO DE PESSOAS (PARTE DA GEICIANE)
    // =========================================================================

    public void cadastrarPaciente(Paciente paciente) {
        if (paciente == null) {
            System.out.println("Erro: Paciente inválido.");
            return;
        }
        if (buscarPacientePorCpf(paciente.getCpf()) != null) {
            System.out.println("Erro: Já existe um paciente cadastrado com o CPF " + paciente.getCpf() + ".");
            return;
        }
        pacientes.add(paciente);
        System.out.println("Paciente " + paciente.getNome() + " cadastrado com sucesso!");
    }

    public void cadastrarProfissional(Profissional profissional) {
        if (profissional == null) {
            System.out.println("Erro: Profissional inválido.");
            return;
        }
        if (buscarProfissionalPorMatricula(profissional.getMatricula()) != null) {
            System.out.println("Erro: Já existe um profissional cadastrado com a matrícula " + profissional.getMatricula() + ".");
            return;
        }
        profissionais.add(profissional);
        System.out.println("Profissional " + profissional.getNome() + " cadastrado com sucesso!");
    }

    public Paciente buscarPacientePorCpf(String cpf) {
        for (Paciente p : pacientes) {
            if (p.getCpf().equals(cpf)) {
                return p;
            }
        }
        return null;
    }

    public Profissional buscarProfissionalPorMatricula(String matricula) {
        for (Profissional prof : profissionais) {
            if (prof.getMatricula().equals(matricula)) {
                return prof;
            }
        }
        return null;
    }

    public void listarPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println("Nenhum paciente cadastrado no sistema.");
            return;
        }
        System.out.println("\n--- LISTA DE PACIENTES ---");
        for (Paciente p : pacientes) {
            p.exibirDados(); // Chamada polimórfica
        }
    }

    public void listarProfissionais() {
        if (profissionais.isEmpty()) {
            System.out.println("Nenhum profissional cadastrado no sistema.");
            return;
        }
        System.out.println("\n--- LISTA DE PROFISSIONAIS ---");
        for (Profissional prof : profissionais) {
            prof.exibirDados(); // Chamada polimórfica (executa o de Medico ou Enfermeiro)
        }
    }

    // Getters úteis caso precisem acessar as listas na Main ou em validações
    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public List<Profissional> getProfissionais() {
        return profissionais;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }

    // =========================================================================
    // MÉTODOS DE FLUXO CLÍNICO (PARTE DO MAICON)
    // =========================================================================
    // O Maicon deve colar aqui os métodos:
    // - agendarConsulta(Consulta consulta): boolean
    // - cancelarConsulta(int idConsulta): boolean
    // - remarcarConsulta(int idConsulta, LocalDateTime novaDataHora): boolean
    // - registrarAtendimento(int idConsulta, String obs, int idPront, String sint, String diag, String presc): void
    // - listarConsultas(): void
}