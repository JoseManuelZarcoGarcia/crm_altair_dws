package com.example.crm_altair.repositories;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.crm_altair.entities.AlumnoDto;

@Repository
public interface AlumnoRepository extends JpaRepository<AlumnoDto, Long> 
{
	/**
	 * Metodo derivado para consultar si ya existe un dni registrado para cada alumno
	 * @param dni es el dni del alumno
	 * @return boolean si el el alumno existe o no
	 */
	boolean existsByDni(String dni);
}