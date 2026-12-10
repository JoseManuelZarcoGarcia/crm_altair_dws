package com.example.crm_altair.dtos.response;

public record AptitudResponseDto(
		
		Long idAptitud,
		String descripcion,
		Long alumno,
		Long profesor
		
		) {}