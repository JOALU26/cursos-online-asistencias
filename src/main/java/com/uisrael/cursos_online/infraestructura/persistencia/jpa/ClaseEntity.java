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
@Table(name = "clase")
public class ClaseEntity  implements Serializable {
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idClase;
	private String fechaClase;
	private String HoraInicioClase;
	@Column(length = 200)
	private String temaClase;

}
