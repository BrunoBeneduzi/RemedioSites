package com.bruno.lembreteDeRemedios.model;


import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.Table;

@Entity(name = "datas")
@Table(name = "datas")
public class DatasModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	
	private LocalDateTime dataHora;
	
	@ManyToOne
	@JoinColumn(name = "relatorio_id")
	private RelatorioModel relatorio;
	
	@ManyToOne
	private RemedioModel remedio;
	
	public DatasModel() {}
	
	
	public DatasModel(LocalDateTime dataHora, RelatorioModel relatorio, RemedioModel remedio) {
		
		this.dataHora = dataHora;
		this.relatorio = relatorio;
		this.remedio = remedio;
	}


	public DatasModel(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}
	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}
	@Override
	public String toString() {
		return "DatasModel [id=" + id + ", dataHora=" + dataHora + "]";
	}	
}