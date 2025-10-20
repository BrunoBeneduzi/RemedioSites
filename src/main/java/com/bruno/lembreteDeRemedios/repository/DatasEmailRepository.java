package com.bruno.lembreteDeRemedios.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bruno.lembreteDeRemedios.model.DatasEnvioEmail;

public interface DatasEmailRepository extends JpaRepository<DatasEnvioEmail, Long> {

}