package com.gestionPacientes.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gestionPacientes.demo.model.PacienteModel;
import com.gestionPacientes.demo.service.PacienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService; 

   
    @GetMapping
    public List<PacienteModel> listarPacientes() {
        return pacienteService.obtenerTodos();
    }

  
    @PostMapping
    public ResponseEntity<?> crearPaciente(@Valid @RequestBody PacienteModel paciente) {
        PacienteModel nuevo = pacienteService.guardar(paciente);
        return ResponseEntity.ok(nuevo);
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<PacienteModel> obtenerPorId(@PathVariable Long id) {
        return pacienteService.obtenerPorId(id)
                .map(paciente -> ResponseEntity.ok(paciente))
                .orElse(ResponseEntity.notFound().build()); //
    }

  
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody PacienteModel datosNuevos) {
        return pacienteService.actualizar(id, datosNuevos)
                .map(pacienteActualizado -> ResponseEntity.ok(pacienteActualizado))
                .orElse(ResponseEntity.notFound().build());
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (pacienteService.eliminar(id)) {
            return ResponseEntity.noContent().build(); 
        }
        return ResponseEntity.notFound().build();
    }
}
