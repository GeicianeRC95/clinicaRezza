package clinicarezza;

import java.time.LocalDateTime;

public class Consulta {
	private int id;
	private Paciente paciente;
	private Profissional profissional;
	private LocalDateTime dataHora;
	private StatusConsulta status;
	
	public Consulta(int id, Paciente paciente, Profissional profissional, LocalDateTime dataHora, StatusConsulta status) {
		this.paciente=paciente;
		this.profissional=profissional;
		this.dataHora=dataHora;
		this.status=status;
	}
	
	public int getId() {
		return id;
	}
	
	public Paciente getPaciente() {
		return paciente;
	}
	
	public Profissional getProfissional() {
		return profissional;
	}
	
	public LocalDateTime getDataHora() {
		return dataHora;
	}
	
	public StatusConsulta getStatus() {
		return status;
	}
	
	public void cancelar() {
		
	}
	
	public void remarcar(LocalDateTime novaDataHora) {
		
	}
	
	public void exibirDetalhes() {
		
	}
	
	

}
