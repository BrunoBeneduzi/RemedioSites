package com.bruno.lembreteDeRemedios.dto.datas;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;


public record DatasExibirDTO(String data) {

	public DatasExibirDTO(LocalDateTime dataHora){
		this(dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss").withLocale(new Locale("pt", "BR"))));
	}
	
	
}