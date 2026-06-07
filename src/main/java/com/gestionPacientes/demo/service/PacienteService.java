package com.gestionPacientes.demo.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gestionPacientes.demo.model.PacienteModel;
import com.gestionPacientes.demo.repository.PacienteRepository;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

  
    public List<PacienteModel> obtenerTodos() {
        return pacienteRepository.findAll();
    }


    public PacienteModel guardar(PacienteModel paciente) {
        return pacienteRepository.save(paciente);
    }


    public Optional<PacienteModel> obtenerPorId(Long id) {
        return pacienteRepository.findById(id);
    }

   
    public Optional<PacienteModel> actualizar(Long id, PacienteModel datosNuevos) {
        return pacienteRepository.findById(id).map(pacienteExistente -> {
            pacienteExistente.setNombre(datosNuevos.getNombre());
            pacienteExistente.setEdad(datosNuevos.getEdad());
            pacienteExistente.setEps(datosNuevos.getEps());
            pacienteExistente.setTelefono(datosNuevos.getTelefono());
            pacienteExistente.setCorreo(datosNuevos.getCorreo());
            return pacienteRepository.save(pacienteExistente);
        });
    }

  
    public boolean eliminar(Long id) {
        if (pacienteRepository.existsById(id)) {
            pacienteRepository.deleteById(id);
            return true;
        }
        return false;
    }

}