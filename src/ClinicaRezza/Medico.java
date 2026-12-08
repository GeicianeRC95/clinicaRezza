package ClinicaRezza;

public class Medico extends Profissional {
    private String crm;
    private String especialidade;

    public Medico(int id, String nome, String cpf,
    		String telefone, String matricula, String turno,
    		String crm, String especialidade) {
        super(id, nome, cpf, telefone, matricula, turno);
        this.crm = crm;
        this.especialidade = especialidade;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public void exibirDados() {
        System.out.println("=== Dados do Médico ===");
        System.out.println("ID: " + getId());
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("Matrícula: " + getMatricula());
        System.out.println("Turno: " + getTurno());
        System.out.println("CRM: " + crm);
        System.out.println("Especialidade: " + especialidade);
        System.out.println("=======================");
    }
}