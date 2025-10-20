package com.bruno.lembreteDeRemedios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // ativa o agendador
public class LembreteDeRemediosApplication {

	public static void main(String[] args) {
		SpringApplication.run(LembreteDeRemediosApplication.class, args);
	}

}