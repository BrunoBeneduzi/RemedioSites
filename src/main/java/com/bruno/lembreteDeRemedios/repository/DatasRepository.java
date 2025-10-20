package com.bruno.lembreteDeRemedios.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bruno.lembreteDeRemedios.model.DatasModel;

public interface DatasRepository extends JpaRepository<DatasModel, Long>{

}