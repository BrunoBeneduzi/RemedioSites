package com.bruno.lembreteDeRemedios.dto.relatorio;

import com.bruno.lembreteDeRemedios.dto.datas.DatasExibirDTO;
import com.bruno.lembreteDeRemedios.dto.remedios.RemedioExibirDTO;


public record RelatorioGeradorDTO(DatasExibirDTO datas, RemedioExibirDTO remedio) {

}