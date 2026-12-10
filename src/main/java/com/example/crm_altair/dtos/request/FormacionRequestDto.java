package com.example.crm_altair.dtos.request;

import java.time.LocalDate;

public record FormacionRequestDto(
		
		String nombreCentro, String ciudad, String titulacion, LocalDate fechaInicio,
		LocalDate fechaFin, boolean estaEnCurso, Long alumno, Long profesor
		
		) {}