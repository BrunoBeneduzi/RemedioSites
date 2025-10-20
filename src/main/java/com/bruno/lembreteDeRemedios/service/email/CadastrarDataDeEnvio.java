package com.bruno.lembreteDeRemedios.service.email;

import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bruno.lembreteDeRemedios.dto.email.CadastrarDataDeEnvioDTO;
import com.bruno.lembreteDeRemedios.model.DatasEnvioEmail;
import com.bruno.lembreteDeRemedios.model.RemedioModel;
import com.bruno.lembreteDeRemedios.repository.DatasEmailRepository;
import com.bruno.lembreteDeRemedios.repository.RemedioRepository;
import com.bruno.lembreteDeRemedios.service.RetornaUsuarioLogadoService;

@Service
public class CadastrarDataDeEnvio {
	@Autowired
	private DatasEmailRepository datasEmailRepository;
	
	@Autowired
	private RemedioRepository remedioRepository;
	
	@Autowired
	private RetornaUsuarioLogadoService logadoService;
	
	
	public void cadastrarDataDeEnvio(CadastrarDataDeEnvioDTO datasDto) {
		
		RemedioModel remedio = this.remedioRepository.findByNomeRemedio(datasDto.nomeRemedio().toLowerCase());
		
		for(LocalDateTime datas : datasDto.datas()) {
			
			DatasEnvioEmail email = new DatasEnvioEmail(datas, logadoService.trazUsuarioLogado(), remedio);
			
			this.datasEmailRepository.save(email);
		}		
	}
}