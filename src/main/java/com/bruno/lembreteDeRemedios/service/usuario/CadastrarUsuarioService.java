package com.bruno.lembreteDeRemedios.service.usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.bruno.lembreteDeRemedios.Exception.EmailJaExisteException;
import com.bruno.lembreteDeRemedios.dto.usuario.UsuarioCadastroDTO;
import com.bruno.lembreteDeRemedios.model.UsuarioModel;
import com.bruno.lembreteDeRemedios.repository.UsuarioRepository;

@Service
public class CadastrarUsuarioService {
	
	@Autowired
	private UsuarioRepository usuarioRepository;

	public String cadastrarNovoUsuario(UsuarioCadastroDTO dto) {
		
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		 
		if(!usuarioRepository.existsByEmail(dto.email().toLowerCase())) {
			
			String senha = encoder.encode(dto.senha());
			
			UsuarioModel usuario = new UsuarioModel(dto.email(), senha);
			
			this.usuarioRepository.save(usuario);
			
			return "usuario Cadastrado";
		}else {
			throw new EmailJaExisteException("Email já existe");
		}	
	}
	
	
	
	
}