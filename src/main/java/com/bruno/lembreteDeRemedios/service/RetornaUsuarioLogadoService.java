package com.bruno.lembreteDeRemedios.service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.bruno.lembreteDeRemedios.model.UsuarioModel;

@Service
public class RetornaUsuarioLogadoService {

	public UsuarioModel trazUsuarioLogado() {
		
		UsuarioModel usuario = (UsuarioModel) SecurityContextHolder.getContext().getAuthentication().getPrincipal();//traz o usuario logado
		
		return usuario;
	}
}