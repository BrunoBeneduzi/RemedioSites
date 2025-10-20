package com.bruno.lembreteDeRemedios.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bruno.lembreteDeRemedios.model.RelatorioModel;

public interface RelatorioRepository extends JpaRepository<RelatorioModel, Long>{

	Optional<RelatorioModel> findByUsuarioId(Long idUsuario);
	
}