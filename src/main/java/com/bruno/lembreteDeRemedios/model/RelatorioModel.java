package com.bruno.lembreteDeRemedios.model;


import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity(name = "relatorio")
@Table(name = "relatorio")
public class RelatorioModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
		
	@OneToOne
	@JoinColumn(name = "id_usuario")
	private UsuarioModel usuario;
	@ManyToMany
	private List<RemedioModel> remedios = new ArrayList<>();
	@OneToMany(mappedBy = "relatorio")
	private List<DatasModel> datas = new ArrayList<>();
	
	public RelatorioModel() {}
	
	
	public RelatorioModel(UsuarioModel usuario, RemedioModel remedios, DatasModel datas) {
		this.usuario = usuario;
		this.remedios.add(remedios);
		this.datas.add(datas);
	}


	public RelatorioModel(UsuarioModel usuario, RemedioModel remedios) {
		this.usuario = usuario;
		this.remedios.add(remedios);
	}
	
	public RelatorioModel(RemedioModel remedios, DatasModel datas) {
		this.remedios.add(remedios);
		this.datas.add(datas);
	}

	public List<RemedioModel> getRemedios() {
		return remedios;
	}

	public void setRemedios(RemedioModel remedios) {
		this.remedios.add(remedios);
	}

	public UsuarioModel getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioModel usuario) {
		this.usuario = usuario;
	}

	public List<DatasModel> getDatas() {
		return datas;
	}

	public void setDatas(List<DatasModel> datas) {
		this.datas = datas;
	}

	public Long getId() {
		return id;
	}

	public void setRemedios(List<RemedioModel> remedios) {
		this.remedios = remedios;
	}

	@Override
	public String toString() {
		
		
		return "RelatorioModel [remedios=" + remedios + ", datas=" + datas + "]";
	}
}