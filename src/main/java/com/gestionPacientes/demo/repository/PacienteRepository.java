package com.gestionPacientes.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestionPacientes.demo.model.PacienteModel;

@Repository
public interface PacienteRepository extends JpaRepository<PacienteModel,Long> {

}
