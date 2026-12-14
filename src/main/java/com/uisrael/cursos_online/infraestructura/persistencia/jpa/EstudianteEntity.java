package com.uisrael.cursos_online.infraestructura.persistencia.jpa;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "estudiante")
public class EstudianteEntity implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private int idEstudiante;
	@Column(length = 100)
	private String nombreEstudiante;
	@Column(length = 100)
	private String apellidoEstudiante;
	@Column(length = 10)
	private String cedulaEstudiante;
	@Column(length = 100)
	private String emailEstudiante;
}
