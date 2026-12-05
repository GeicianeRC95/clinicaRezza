package clinicarezza;

public class Prontuario {
	private int id;
	private Atendimento atendimento;
	private String sintomas;
	private String diagnostico;
	private String prescricao;
	
	public Prontuario(int id, Atendimento atendimento, String sintomas, String diagnostico, String prescricao) {
		this.id=id;
		this.atendimento=atendimento;
		this.sintomas=sintomas;
		this.diagnostico=diagnostico;
		this.prescricao=prescricao;
	
	}
	
	public int getId() {
		return id;
	}
	
	public Atendimento getAtendimento() {
		return atendimento;
	}
	
	public String getSintomas() {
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
		System.out.println("----------PRONTUARIO --------");
		System.out.println("ID: " + this.id);
		System.out.println("DATA/HORA ATENDIMENTO: " + atendimento.getDataHoraRealizacao());
		System.out.println("SINTOMAS: " + sintomas);
		System.out.println("DIAGNOSTICO: " + diagnostico);
		System.out.println("PRESCRICAO: " + prescricao);
		
		
	}
	
}
