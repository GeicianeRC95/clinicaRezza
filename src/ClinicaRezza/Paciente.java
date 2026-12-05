package ClinicaRezza;

import java.util.ArrayList;
import java.util.List;

public class Paciente extends Pessoa {

    private List<Prontuario> historico;

    public Paciente(int id, String nome, String cpf, String telefone,
                    String dataNascimento) {

        super(id, nome, cpf, telefone, dataNascimento);
        this.historico = new ArrayList<>();
    }

    public void adicionarProntuario(Prontuario prontuario) {
        historico.add(prontuario);
    }

    public void consultarHistorico() {
        if (historico.isEmpty()) {
            System.out.println("Paciente não possui histórico em prontuário.");
            return;
        }
        for (Prontuario prontuario : historico) {
            prontuario.exibirProntuario();
        }
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Data de nascimento: " + dataNascimento);
    }
}