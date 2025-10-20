package com.bruno.lembreteDeRemedios.dto.email;

import java.time.LocalDateTime;
import java.util.List;

public record CadastrarDataDeEnvioDTO(String nomeRemedio, List<LocalDateTime> datas) {

}