package com.example.crm_altair.dtos.response;

import java.time.LocalDate;

public record ExperienciaResponseDto(
		
		Long idExperiencia,
	    String puesto,
	    String empresa,
	    String ciudad,
		LocalDate fechaInicio,
		LocalDate fechaFin,
	    boolean esActual,
	    String descripcion,
	    Long alumno,
	    Long profesor
		
		) {}