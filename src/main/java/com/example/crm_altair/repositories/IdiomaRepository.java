package com.example.crm_altair.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm_altair.entities.IdiomaDto;

/**
 * 
 */

@Repository
public interface IdiomaRepository extends JpaRepository<IdiomaDto, Long> 
{
	  /**
     * Metodo derivado para consultar los idiomas asociados a un alumno
     *
     * @param idAlumno es el identificador del alumno
     * @return lista de idiomas asociados al alumno
     */
	List<IdiomaDto> findByAlumno_IdAlumno(Long idAlumno);
	
	   /**
     * Metodo derivado para consultar los idiomas asociados a un profesor
     *
     * @param idProfesor es el identificador del profesor
     * @return lista de idiomas asociados al profesor
     */
	List<IdiomaDto> findByProfesor_IdProfesor(Long idProfesor);
}