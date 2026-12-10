package com.example.crm_altair.dtos.request;

import java.time.LocalDate;

public record ExperienciaRequestDto(
		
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