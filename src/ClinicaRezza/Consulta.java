package ClinicaRezza;

import java.time.LocalDateTime;

public class Consulta {
	private int id;
	private Paciente paciente;
	private Profissional profissional;
	private LocalDateTime dataHora;
	private StatusConsulta status;
	
	public Consulta(int id, Paciente paciente,
			Profissional profissional,
			LocalDateTime dataHora) {
		this.id=id;
		this.paciente=paciente;
		this.profissional=profissional;
		this.dataHora=dataHora;
		this.status=StatusConsulta.AGENDADA;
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
	
	public void setStatus(StatusConsulta status) {
		this.status=status;
	}
	
	public boolean cancelar() {
		if(this.status==StatusConsulta.AGENDADA) {
		this.status=StatusConsulta.CANCELADA;
		return true;
		}else {
			return false;
		}
	}
	
	//devemos proteger essa classe para que ela nunca entre  
	//em estado inválido esse ato é chamado de invariante de domínio
	
	public boolean remarcar(LocalDateTime novaDataHora) {
		if(this.status!=StatusConsulta.AGENDADA) {
			return false;
		}else {
			this.dataHora=novaDataHora;	
			return true;
		}
		
		
		
	}
	
	public void exibirDetalhes() {
		System.out.println("ID: " + this.id);
		System.out.println("PACIENTE: " + paciente.getNome());
		System.out.println("PROFISSIONAL: " + profissional.getNome());
		System.out.println("DATA/HORA: " + this.dataHora);
		System.out.println("STATUS: " + this.status);
	}
	
	

}
