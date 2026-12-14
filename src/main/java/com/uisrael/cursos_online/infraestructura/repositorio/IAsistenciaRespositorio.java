package com.uisrael.cursos_online.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.cursos_online.infraestructura.persistencia.jpa.AsistenciaEntity;

public interface IAsistenciaRespositorio extends JpaRepository<AsistenciaEntity, Integer>{

}
