package com.bruno.lembreteDeRemedios.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.bruno.lembreteDeRemedios.repository.UsuarioRepository;

//essa classe tem a logica de autenticação do projeto.
//essa classe é chamada por baixo dos panos por outra classe do spring chamada AuthenticationManager, fica na classe controler AutenticacaoController
@Service
public class AuthorizationService implements UserDetailsService{
	
	@Autowired
	private UsuarioRepository repository;
	
	//sempre que o usuario fizer login, esse vai ser o metodo que vai ser chamado
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		return repository.findByEmail(username);
	}

}