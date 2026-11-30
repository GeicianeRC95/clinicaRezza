package clinicarezza;

import java.time.LocalDateTime;

public class Consulta {
	private int id;
	private Paciente paciente;
	private Profissional profissional;
	private LocalDateTime dataHora;
	private StatusConsulta status;
	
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
	
	public void remarcar(LocalDateTime novaDtaHora) {
		
	}
	
	public void exibirDetalhes() {
		
	}
	
	

}
