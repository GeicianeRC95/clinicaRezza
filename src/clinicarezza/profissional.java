package clinicarezza;

public abstract class profissional extends pessoa {

    private String matricula;
    private String turno;

    public profissional(int id, String nome, String cpf, String telefone,
                        String matricula, String turno) {

        super(id, nome, cpf, telefone);
        this.matricula = matricula;
        this.turno = turno;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Matrícula: " + matricula);
        System.out.println("Turno: " + turno);
    }
}
