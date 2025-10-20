package com.bruno.lembreteDeRemedios.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity(name = "remedio")
@Table(name = "remedio")
public class RemedioModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	
	private String nomeRemedio;
	
	@ManyToMany(mappedBy = "remedios")
	private List<RelatorioModel> relatorio  = new ArrayList<>();
	
	@OneToMany(mappedBy = "remedio")
	private List<DatasModel> datas = new ArrayList<>();
	
	@OneToMany(mappedBy = "remedio")
	private List<DatasEnvioEmail> datasEnvioEmail = new ArrayList<>();
	
	
	
	public RemedioModel() {
		
	}

	public RemedioModel(String nomeRemedio) {
		this.nomeRemedio = nomeRemedio.toLowerCase();
	}

	public String getNomeRemedio() {return nomeRemedio;}
	
	public void setNomeRemedio(String nomeRemedio) {this.nomeRemedio = nomeRemedio.toLowerCase();}

	@Override
	public String toString() {
		return "RemedioModel [id=" + id + ", nomeRemedio=" + nomeRemedio + "]";
	}

	
}