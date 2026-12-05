package ClinicaRezza;

public class Enfermeiro extends Profissional {
    private String coren;

    public Enfermeiro(int id, String nome, String cpf, String telefone, String matricula, String turno, String coren) {
        super(id, nome, cpf, telefone, matricula, turno);
        this.coren = coren;
    }

    public String getCoren() {
        return coren;
    }

    public void setCoren(String coren) {
        this.coren = coren;
    }

    @Override
    public void exibirDados() {
        System.out.println("=== Dados do Enfermeiro ===");
        System.out.println("ID: " + getId());
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("Matrícula: " + getMatricula());
        System.out.println("Turno: " + getTurno());
        System.out.println("COREN: " + coren);
        System.out.println("===========================");
    }
}