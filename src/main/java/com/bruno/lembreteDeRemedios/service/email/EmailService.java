package com.bruno.lembreteDeRemedios.service.email;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	@Value("${spring.mail.username}")
	private String remetente;
	
		
	public String enviarEmail(String destinatario, String assunto, String mensagem) {
		
		try {
			
			SimpleMailMessage emailMensagem = new SimpleMailMessage();
			
			emailMensagem.setFrom(this.remetente);//aqui coloco o email que vai enviar o email
			
			emailMensagem.setTo(destinatario);//aqui quem vai receber o email
			
			emailMensagem.setSubject(assunto);//aqui o assunto do email
			
			emailMensagem.setText(mensagem);//aqui a mensagem do email
			
			javaMailSender.send(emailMensagem);//aqui envia o email
		
		return "Email enviado";
		
		}catch(Exception e) {
			return "Erro ao tentar enviar email " + e.getMessage();
		}
	}
	

	
}
