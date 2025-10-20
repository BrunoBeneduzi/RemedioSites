package com.bruno.lembreteDeRemedios.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Table(name = "usuario")
@Entity(name = "usuario")
public class UsuarioModel implements UserDetails{


	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	private String email;
	private String senha;
	
	@OneToOne(mappedBy = "usuario")
	private RelatorioModel relatorio;
	
	@OneToMany(mappedBy = "usuario")
	private List<DatasEnvioEmail> datasEnvioEmail = new ArrayList<>();

	
	public UsuarioModel() {}
	
	
	public UsuarioModel(Long id) {this.id = id;}


	public UsuarioModel(String email, String senha) {
		this.email = email.toLowerCase();
		this.senha = senha;
	}
	
	public void setDatasEnvioEmail(List<DatasEnvioEmail> datasEnvioEmail) {
		this.datasEnvioEmail = datasEnvioEmail;
	}


	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email.toLowerCase();
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	
	public Long getId() {
		return id;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		return Collections.emptyList();
	}
	@Override
	public String getPassword() {
		
		return this.senha;
	}
	@Override
	public String getUsername() {
		
		return this.email;
	}
	@Override
	public String toString() {
		return "UsuarioModel [id=" + id + ", email=" + email + ", senha=" + senha + "]";
	}
}