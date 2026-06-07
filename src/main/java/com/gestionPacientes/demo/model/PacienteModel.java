package com.gestionPacientes.demo.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="pacientes")
public class PacienteModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_paciente")
	private Long id;	
	

	@NotBlank(message = "El nombre es obligatorio")
	@Column(name ="nombre", nullable = false, length = 50)
	private String nombre;

	@Min(value = 0, message = "La edad no puede ser negativa") 
	@Max(value = 120, message = "Edad fuera del rango permitido")
	@Column(name= "edad", nullable = false)
	private Integer edad;

	@NotBlank(message = "La EPS es obligatoria")
	@Column(name = "eps", nullable = false, length = 100)
	private String eps;

	@NotBlank(message = "El teléfono es obligatorio")
	@Column(name="telefono", nullable = false, length = 50)
	private String telefono;

	@NotBlank(message = "El correo es obligatorio")
	@Email(message = "El correo debe tener un formato válido")
	@Column(name ="correo", nullable = false, length = 150)
	private String correo;

	public PacienteModel() {
		
	}
	
	
    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }
	
	public String getNombre() {return nombre;}
	
	public void setNombre(String nombre) { this.nombre = nombre;}
	
	public Integer getEdad() {
	    return edad;
	}

	public void setEdad(Integer edad) {
	    this.edad = edad;
	}

	public String getEps() {
		return eps;
	}

	public void setEps(String eps) {
		this.eps = eps;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}
}