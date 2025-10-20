package com.bruno.lembreteDeRemedios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.bruno.lembreteDeRemedios.dto.email.CadastrarDataDeEnvioDTO;
import com.bruno.lembreteDeRemedios.service.email.CadastrarDataDeEnvio;


@Controller
@RequestMapping("/email")
public class EmailsController {
	
	@Autowired
	private CadastrarDataDeEnvio cadastrar;
	
	@PostMapping("/cadastrar")
	public ResponseEntity<HttpStatus> enviarEmail(@RequestBody CadastrarDataDeEnvioDTO cadastrarDatasDeEnvio) {
		
		cadastrar.cadastrarDataDeEnvio(cadastrarDatasDeEnvio);
		
		return ResponseEntity.ok(HttpStatus.CREATED);
	}
	
	
	
}