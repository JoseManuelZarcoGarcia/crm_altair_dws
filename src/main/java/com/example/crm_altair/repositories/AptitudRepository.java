package com.example.crm_altair.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm_altair.entities.AptitudDto;

/**
 *
 */

@Repository
public interface AptitudRepository extends JpaRepository<AptitudDto, Long> 
{
    /**
     * Obtiene todas las aptitudes asociadas a un alumno.
     *
     * @param idAlumno identificador del alumno.
     * @return lista de aptitudes asociadas al alumno.
     */
	List<AptitudDto> findByAlumno_IdAlumno(Long idAlumno);
	
	/**
     * Obtiene todas las aptitudes asociadas a un profesor.
     *
     * @param idProfesor identificador del profesor.
     * @return lista de aptitudes asociadas al profesor.
     */
	List<AptitudDto> findByProfesor_IdProfesor(Long idProfesor);
}