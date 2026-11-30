package clinicarezza;

public class Prontuario {
	private int id;
	private Atendimento atendimento;
	private String sintomas;
	private String diagnostico;
	private String prescricao;
	
	
	public int getId() {
		return id;
	}
	
	public Atendimento getAtendimento() {
		return atendimento;
	}
	
	public String sintomas() {
		return sintomas;
	}
	
	public void setSintomas(String sintomas) {
		this.sintomas = sintomas;
	}
	
	public String getDiagnostico() {
		return diagnostico;
	}
	
	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}
	
	public String getPrescricao() {
		return prescricao;
	}
	
	public void setPrescricao(String prescricao){
		this.prescricao=prescricao;
	}
	
	public void exibirProntuario() {
		
	}
	
}
