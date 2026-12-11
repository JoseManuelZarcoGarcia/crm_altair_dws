package com.example.crm_altair.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm_altair.entities.FormacionDto;

/**
 * 
 */

@Repository
public interface FormacionRepository extends JpaRepository<FormacionDto, Long> {

	 /**
     * Metodo derivado para consultar las formaciones asociadas a un alumno
     *
     * @param idAlumno es el identificador del alumno
     * @return lista de formaciones asociadas al alumno
     */
	List<FormacionDto> findByAlumno_IdAlumno(Long idAlumno);
	
	/**
     * Metodo derivado para consultar las formaciones asociadas a un profesor
     *
     * @param idProfesor es el identificador del profesor
     * @return lista de formaciones asociadas al profesor
     */
	List<FormacionDto> findByProfesor_IdProfesor(Long idProfesor);
}