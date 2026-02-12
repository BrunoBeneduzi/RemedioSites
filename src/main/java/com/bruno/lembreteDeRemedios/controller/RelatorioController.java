package com.bruno.lembreteDeRemedios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bruno.lembreteDeRemedios.dto.relatorio.RelatorioCadastroDTO;
import com.bruno.lembreteDeRemedios.service.relatorio.RelatorioCadastroService;
import com.bruno.lembreteDeRemedios.service.relatorio.RelatorioExibirService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/relatorio")
public class RelatorioController {
	
	
	@Autowired
	private RelatorioCadastroService cadastro;
	@Autowired
	private RelatorioExibirService exibir;
	
	@PostMapping
	private ResponseEntity remedioTomado(@RequestBody @Valid RelatorioCadastroDTO relatorioADD){//quando o usuario marcar que tomou o remedio, essa requisição que gera o relatorio
		
		try {
			this.cadastro.cadastrarRelatorio(relatorioADD);
			
		}catch(NullPointerException e ) {
			System.out.println("testando o compare do gitHub");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("O remedio não foi encontrado");
		}
		
		
		return ResponseEntity.ok(null);
	}
	
	@GetMapping
	public ResponseEntity exibirRelatorio() {
		return ResponseEntity.ok(this.exibir.exibirRelatorio());
	}
	
}