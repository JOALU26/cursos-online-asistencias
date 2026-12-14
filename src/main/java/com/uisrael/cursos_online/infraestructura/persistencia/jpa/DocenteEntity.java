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
@Table(name = "docente")
public class DocenteEntity implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idDocente;
	@Column(length = 100)
	private String nombreDocente;
	@Column(length = 100)
	private String apellidoDocente;
	@Column(length = 10)
	private String cedulaDocente;
	@Column(length = 100)
	private String emailDocente;
}
