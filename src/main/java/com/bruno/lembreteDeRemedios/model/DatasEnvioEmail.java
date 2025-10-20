package com.bruno.lembreteDeRemedios.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table(name = "datasEnvioEmail")
@Entity(name = "datasEnvioEmail")
public class DatasEnvioEmail {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	
	private LocalDateTime datas;
	
	@ManyToOne
	@JoinColumn(name = "usuario_id")
	private UsuarioModel usuario;
	
	@ManyToOne
	@JoinColumn(name = "remedio_id")
	private RemedioModel remedio;
	
	public DatasEnvioEmail() {}
	
	public DatasEnvioEmail(LocalDateTime datas, UsuarioModel usuario, RemedioModel remedio) {
		this.datas = datas;
		this.usuario = usuario;
		this.remedio = remedio;
	}

	public LocalDateTime getDatas() {
		return datas;
	}

	public void setDatas(LocalDateTime datas) {
		this.datas = datas;
	}

	public UsuarioModel getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioModel usuario) {
		this.usuario = usuario;
	}

	public RemedioModel getRemedio() {
		return remedio;
	}

	public void setRemedio(RemedioModel remedio) {
		this.remedio = remedio;
	}
		
}