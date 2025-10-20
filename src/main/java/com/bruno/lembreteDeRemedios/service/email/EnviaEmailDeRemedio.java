package com.bruno.lembreteDeRemedios.service.email;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import com.bruno.lembreteDeRemedios.model.DatasEnvioEmail;
import com.bruno.lembreteDeRemedios.repository.DatasEmailRepository;


@Service
public class EnviaEmailDeRemedio {

	@Autowired
	private EmailService emailService;
	
	@Autowired
	private DatasEmailRepository datasEmailRepository;
	
	@Scheduled(fixedRate = 60000)
	public void enviaLembreteDeRemedio() {
		
		List<DatasEnvioEmail> datas = this.datasEmailRepository.findAll();
		
		for(DatasEnvioEmail dataUnica : datas){		
			
			if(verificaData(dataUnica)) {
				
				String assunto = this.assuntoMensagem(dataUnica.getRemedio().getNomeRemedio());
				String mensagem = this.mensagem(dataUnica.getRemedio().getNomeRemedio());
				String email = dataUnica.getUsuario().getEmail();
			
				
				emailService.enviarEmail(email, assunto, mensagem);
			}	
		}
	}
	
	private Boolean verificaData(DatasEnvioEmail data) {
		
		if(LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES).equals(data.getDatas())) {//verifica a data atual, se for a data atual, ele envia um email para o usuario
			return true;
		}else {
			return false;
		}
	}
	
	public String assuntoMensagem(String NomeRemedio) {//vai pegar o remedio e concatenar com o assunto, "Hora de tomar o remedio -> " + remedio 
		return "Hora de tomar o remedio -> "+ NomeRemedio;
	}
	
	public String mensagem(String mensagem) {
		return "Esté é um lembrete automatico para você tomar o seu remedio -> " + mensagem;
	}
}