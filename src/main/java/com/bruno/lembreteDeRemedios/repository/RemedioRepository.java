package com.bruno.lembreteDeRemedios.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.bruno.lembreteDeRemedios.model.RemedioModel;

public interface RemedioRepository extends JpaRepository<RemedioModel, Long>{

	RemedioModel findByNomeRemedio(String nomeRemedio);
}