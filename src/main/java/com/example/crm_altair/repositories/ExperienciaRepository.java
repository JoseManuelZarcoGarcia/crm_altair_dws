package com.example.crm_altair.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm_altair.entities.ExperienciaDto;

/**
 * 
 */

@Repository
public interface ExperienciaRepository extends JpaRepository<ExperienciaDto, Long> 
{
	 /**
     * Metodo derivado para consultar las experiencias asociadas a un alumno
     *
     * @param idAlumno es el identificador del alumno
     * @return lista de experiencias asociadas al alumno
     */
	List<ExperienciaDto> findByAlumno_IdAlumno(Long idAlumno);
	
	 /**
     * Metodo derivado para consultar las experiencias asociadas a un profesor
     *
     * @param idProfesor es el identificador del profesor
     * @return lista de experiencias asociadas al profesor
     */
	List<ExperienciaDto> findByProfesor_IdProfesor(Long idProfesor);
}