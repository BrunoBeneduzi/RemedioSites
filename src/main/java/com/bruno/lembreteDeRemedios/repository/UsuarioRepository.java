package com.bruno.lembreteDeRemedios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import com.bruno.lembreteDeRemedios.model.UsuarioModel;

public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long>{
	
	UserDetails findByEmail(String email);
	
	Boolean existsByEmail(String email);
}
