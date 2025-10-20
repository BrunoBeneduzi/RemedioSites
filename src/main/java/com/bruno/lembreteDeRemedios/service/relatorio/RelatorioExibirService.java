package com.bruno.lembreteDeRemedios.service.relatorio;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.bruno.lembreteDeRemedios.dto.datas.DatasExibirDTO;
import com.bruno.lembreteDeRemedios.dto.relatorio.RelatorioGeradorDTO;
import com.bruno.lembreteDeRemedios.dto.remedios.RemedioExibirDTO;
import com.bruno.lembreteDeRemedios.model.RelatorioModel;
import com.bruno.lembreteDeRemedios.model.UsuarioModel;
import com.bruno.lembreteDeRemedios.repository.RelatorioRepository;

@Service
public class RelatorioExibirService {

	@Autowired
	private RelatorioRepository relatorioRepository;
	
	
	public List<RelatorioGeradorDTO> exibirRelatorio() {
		
		UsuarioModel usuario = (UsuarioModel) SecurityContextHolder.getContext().getAuthentication().getPrincipal();//traz o usuario logado
		
		RelatorioModel lista = relatorioRepository.findById(usuario.getId()).get();
		
		return this.ordenaRelatorio(lista);
	}
	
	public List<RelatorioGeradorDTO> ordenaRelatorio(RelatorioModel lista){
		
		List<RelatorioGeradorDTO> geradorRelatorio = new ArrayList<>();
		
		for(int i = 0; i < lista.getDatas().size(); i++) {
			DatasExibirDTO data= new DatasExibirDTO(lista.getDatas().get(i).getDataHora());
			RemedioExibirDTO remedio = new RemedioExibirDTO(lista.getRemedios().get(i).getNomeRemedio());
			
			geradorRelatorio.add(new RelatorioGeradorDTO(data, remedio));
		}
		
		
		return geradorRelatorio;
	}
	
	
	
	

	
}