package com.bruno.lembreteDeRemedios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.bruno.lembreteDeRemedios.dto.usuario.DadosAutenticacaoDTO;
import com.bruno.lembreteDeRemedios.dto.usuario.DadosTokenJwtDTO;
import com.bruno.lembreteDeRemedios.dto.usuario.UsuarioCadastroDTO;
import com.bruno.lembreteDeRemedios.model.UsuarioModel;
import com.bruno.lembreteDeRemedios.service.TokenService;
import com.bruno.lembreteDeRemedios.service.usuario.CadastrarUsuarioService;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/login")
public class AutenticacaoController {
	
	@Autowired
	private TokenService tokenService;
	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private CadastrarUsuarioService cadastrarUsuarioService;
	
	@PostMapping
	public ResponseEntity<DadosTokenJwtDTO> realizarLogin(@RequestBody @Valid DadosAutenticacaoDTO dto) {
		
		var usernamePassoword = new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());//transforma o DTO em dto para o username
		
		var auth = this.authenticationManager.authenticate(usernamePassoword);
		
		var tokenJWT = tokenService.gerarToken((UsuarioModel) auth.getPrincipal());
	
		return ResponseEntity.ok(new DadosTokenJwtDTO(tokenJWT));
		
	}
	
	@PostMapping("/cadastro")
	public ResponseEntity<String> cadastrarUsuario(@RequestBody @Valid UsuarioCadastroDTO dto) {
	
			return ResponseEntity.ok(this.cadastrarUsuarioService.cadastrarNovoUsuario(dto));
	}
		

}