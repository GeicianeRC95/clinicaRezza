package clinicarezza;

import java.time.LocalDateTime;

public class Atendimento {
	private int id;
	private Consulta consulta;
	private LocalDateTime dataHoraRealizacao;
	private String observacao;
	
	
	public int getId() {
		return id;
	}
	
	public Consulta getConsulta() {
		return consulta;
	}
	
	public LocalDateTime getDataHoraRealizacao() {
		return dataHoraRealizacao;
	}
	
	public String getObservacao() {
		return observacao;
	}
	
	public void setObservacao(String observacao) {
		this.observacao=observacao;
	}
	
	public void finalizarAtendimento() {
		
	}
	
	
	
	

}

