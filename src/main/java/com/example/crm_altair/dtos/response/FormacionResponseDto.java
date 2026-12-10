package com.example.crm_altair.dtos.response;

import java.time.LocalDate;


public record FormacionResponseDto(
		
		Long idFormacion, String nombreCentro, String ciudad, String titulacion, LocalDate fechaInicio,
		LocalDate fechaFin, boolean estaEnCurso, Long alumno, Long profesor
		
		) {}