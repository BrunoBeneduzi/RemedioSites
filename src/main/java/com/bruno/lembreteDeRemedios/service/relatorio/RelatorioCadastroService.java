package com.bruno.lembreteDeRemedios.service.relatorio;


import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bruno.lembreteDeRemedios.dto.relatorio.RelatorioCadastroDTO;
import com.bruno.lembreteDeRemedios.model.DatasModel;
import com.bruno.lembreteDeRemedios.model.RelatorioModel;
import com.bruno.lembreteDeRemedios.model.RemedioModel;
import com.bruno.lembreteDeRemedios.repository.DatasRepository;
import com.bruno.lembreteDeRemedios.repository.RelatorioRepository;
import com.bruno.lembreteDeRemedios.repository.RemedioRepository;
import com.bruno.lembreteDeRemedios.service.RetornaUsuarioLogadoService;

@Service
public class RelatorioCadastroService {

	@Autowired
	private RelatorioRepository relatorioRepository;
	@Autowired
	private RemedioRepository remedioRepository;
	@Autowired
	private DatasRepository datasRepository;	
	@Autowired
	private RetornaUsuarioLogadoService retornaUsuarioLogado;
		
	public void cadastrarRelatorio(RelatorioCadastroDTO dto) {
		 
		RemedioModel remedio = this.remedioRepository.findByNomeRemedio(dto.nomeRemedio());
		
		LocalDateTime data = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
		
		
		if(this.verificaSeRelatorioExiste().isEmpty()) {
		
			
			this.relatorioRepository.save(new RelatorioModel(this.retornaUsuarioLogado.trazUsuarioLogado(),  remedio));//cadastra o relatorio
			
			RelatorioModel relatorioData = (RelatorioModel) this.verificaSeRelatorioExiste().get();//traz de volta o relatorio cadastrado
			
			datasRepository.save(new DatasModel(data,relatorioData, remedio));//vincula a data ao relatorio gerado
			
		}else{
			
			RelatorioModel relatorio = (RelatorioModel) this.verificaSeRelatorioExiste().get();
			
			relatorio.setRemedios(remedio);
			
			this.relatorioRepository.save(relatorio);
			
			datasRepository.save(new DatasModel(data,relatorio,remedio));
		}
		
	}

	public Optional<?> verificaSeRelatorioExiste() {//etapa 1
		
		Optional<?> relatorio = this.relatorioRepository.findByUsuarioId(this.retornaUsuarioLogado.trazUsuarioLogado().getId());
		
		
		return relatorio;
	}
	
	
	
}