package com.example.crm_altair.dtos.request;

public record IdiomaRequestDto(
		
		String nombre, String nivel, String institucionExpide, Long alumno,
		Long profesor
		
		) {}