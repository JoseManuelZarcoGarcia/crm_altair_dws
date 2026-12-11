package com.example.crm_altair.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm_altair.entities.ProfesorDto;

/**
 * Repositorio para la entidad Profesor, con sus metodos heredados para la entidad
 *
 * @author csi26-denis
 * @version 2026
 */

@Repository
public interface ProfesorRepository extends JpaRepository<ProfesorDto, Long>
{
	   /**
     * Metodo derivado para consultar si ya existe un dni registrado para un profesor
     *
     * @param dni es el dni del profesor
     * @return boolean si el profesor existe o no
     */
	boolean existsByDni(String dni);
}