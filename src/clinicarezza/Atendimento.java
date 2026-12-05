package clinicarezza;

import java.time.LocalDateTime;

public class Atendimento {
	private int id;
	private Consulta consulta;
	private LocalDateTime dataHoraRealizacao;
	private String observacao;
	
	public Atendimento(int id, Consulta consulta, LocalDateTime dataHoraRealizacao, String observacao) {
		this.id=id;
		this.consulta=consulta;
		this.dataHoraRealizacao=dataHoraRealizacao;
		this.observacao=observacao;
	}
	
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
		this.consulta.setStatus(StatusConsulta.REALIZADA);
	}
	
	
	
}

